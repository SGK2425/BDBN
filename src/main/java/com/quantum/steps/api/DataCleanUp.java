package com.quantum.steps.api;

import com.google.common.base.Joiner;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import com.quantum.steps.api.chs.osfi.customerProcedure.CustomerProcedure_API;
import com.quantum.steps.api.chs.osfi.party.ConfirmParty_API;
import com.quantum.steps.api.mcadmin.MCAdminApi;
import com.quantum.steps.api.olbadmin.OLBAdminApi;
import com.quantum.steps.api.rsa.RSAApi;
import com.quantum.steps.ui.login.LoginSteps;
import com.quantum.utils.DataProvider;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import io.restassured.response.Response;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.util.*;

import static com.quantum.steps.BaseTest.getDriver;
import static com.quantum.steps.api.bos.BOS_Base.HdrRs;
import static com.quantum.steps.api.bos.BOS_Base.getResponseNode;
import static com.quantum.steps.api.bos.manageProfile.BOS_ManageProfile.resetPasswordToDefault;
import static com.quantum.steps.api.bos.signIn.BOS_Authentication.bosVerifyCredential;
import static com.quantum.steps.api.chs.ChannelServices_Base.getECIF;
import static com.quantum.steps.api.chs.ChannelServices_Base.getOCIF;
import static com.quantum.steps.api.chs.osfi.profileV1.BankingProfileV1.setEcifOcifFromBankingProfileV1;

public class DataCleanUp {
    public static ThreadLocal<HashMap<String, String>> cards = ThreadLocal.withInitial(HashMap::new);
    private static final String MODULE_PATH = System.getProperty("user.dir");
    private static final String FOLDER_NAME = "loginImage";
    static DataProvider dataProvider = new DataProvider();
    /**
     * Method to check each card and reset password/ unSuspend based on error code
     *
     * @throws Exception
     */
    public static void checkAndResetCards() throws Exception {

        cards.set(dataProvider.getAllLoginCardsFromSheet(4));
        Logger.logComment("Total cards size : " + cards.get().size());
        Logger.logComment("Total cards : " + cards.get());
        boolean hasError = false;
        String errorMessage = "";
        if (cards.get().size() > 0) {
            for (Map.Entry card : cards.get().entrySet()) {
                try {
                    resetCardFromCardNumber(card.getKey().toString(), card.getValue().toString());
                    BaseTest.sendWakeUpCommandToRemoteDriver();
                } catch (Throwable e) {
                    hasError = true;
                    errorMessage += String.format("Reset Password failed with card %s and error message is: \n%s \n\n", card.getKey().toString(), e);
                }
            }
            if (hasError) {

                throw new Exception(String.format("Reset Password Failed for the following cards %s", errorMessage));
            }

        } else {
            throw new Exception("Cards list is empty");
        }
    }

    /**
     * Method to check each card and reset password/ unSuspend based on error code
     *
     * @throws Exception
     */
    public static Response resetCardFromCardNumber(String cardNumber, String password) throws Exception {
        HashMap<String, Object> cardStatus = checkCardLoginStatus(cardNumber, password);
        Response response = (Response) cardStatus.get((CARDINFO.RESPONSEBODY.toString()));
        if ((Boolean) cardStatus.get(CARDINFO.ISLOCKED.toString())) {
            // when environment is in production, will skip the reset password, only logged the failed reason
            if (AutomationData.Environments.isProd()) {
                Logger.logWarning(String.format("Skipping reset password in production"));
                throw new Exception(String.format("Skipping reset password in production for this card %s and response is %s", cardNumber, response.asString()));
            }
            return resetCards(cardNumber, (String) cardStatus.get(CARDINFO.ERRORCODE.toString()));
        }
        return response;
    }

    /**
     * Enum to define Account category
     */
    public enum CARDINFO {
        ISLOCKED,
        ERRORCODE,
        RESPONSEBODY,
    }

    /**
     * Method to check the card status, including error code, isLocked and response from auth
     *
     * @throws Exception
     */
    public static HashMap<String, Object> checkCardLoginStatus(String cardNumber, String password) throws Exception {
        HashMap currentCard = new HashMap();
        currentCard.put(AutomationData.Key.card, cardNumber);
        currentCard.put(AutomationData.Key.password, password);
        currentCard.put(AutomationData.Key.mfaAnswer, null);
        AutomationData.setLoginCardDetails(currentCard);

        HashMap<String, Object> cardStatus = new HashMap();
        Response response = BOS_Authentication.bosVerifyCredential(cardNumber, password);
        cardStatus.put(CARDINFO.RESPONSEBODY.toString(), response);
        String callStatus = null;
        try {
            // Adding a try catch block, if response is timeout or not able to find related node. This try catch can skip current iteration and continue further.
            callStatus = response.jsonPath().getString(String.format("%s.%s.callStatus", getResponseNode(BOS_Base.Node.verifyCredential), HdrRs));
        } catch (Exception Ex) {
            Logger.logComment(String.format("VerifyCredentialRs.HdrRs.callStatus not found.Most likely VerifyCredential timeout for '%s'", cardNumber));
        }
        if (callStatus.contains("Error")) {
            Logger.logWarning(String.format("login failed with card %s", cardNumber));
            String errorCode = response.jsonPath().getString("VerifyCredentialRs.BodyRs.errorList[0].code");
            cardStatus.put(CARDINFO.ERRORCODE.toString(), errorCode);
            if (isValidError(errorCode)) {
                cardStatus.put(CARDINFO.ISLOCKED.toString(), true);
            } else {
                String errorMessage = String.format("Error code %s is not found from the list. Please update this code for card %s", errorCode, cardNumber);
                Logger.logComment(errorMessage);
                cardStatus.put(CARDINFO.ISLOCKED.toString(), false);
                throw new Exception(errorMessage);
            }
        } else {
            Logger.logComment(String.format("******  Card '%s' verification passed. No further action required ******", cardNumber));
            cardStatus.put(CARDINFO.ISLOCKED.toString(), false);
        }
        return cardStatus;
    }

    /**
     * Check if error code is valid
     *
     * @param code
     * @return
     * @throws Exception
     */
    private static boolean isValidError(String code) throws Exception {
        String[] errorCodes = {"SI/G/999", "SI/H/332", "SI/H/331", "SI/AA/03", "SI/D/612", "SI/D/611", "SI/D/617", "SI/H/334", "SI/HUB/01"};
        Boolean isError = Arrays.asList(errorCodes).stream().anyMatch(code::equals);
        return isError;
    }

    /**
     * Perform action on card based on error code
     *
     * @param card
     * @param errorCode
     * @throws Exception
     */
    public static Response resetCards(String card, String errorCode) throws Exception {
        Response response;
        switch (errorCode) {
            case "SI/G/999":
                Logger.logComment("Password locked for card " + card);
                if (AutomationData.isDebitCard())
                    response = resetDebitCard(card);
                else
                    response = resetCreditCard(card);
                return response;
            case "SI/H/332":
            case "SI/H/331":
            case "SI/H/334":
            case "SI/HUB/01":
            case "SI/D/612":
            case "SI/D/611":
            case "SI/D/617":
                Logger.logComment("UnSuspend card " + card);
                if (AutomationData.isDebitCard())
                    response = resetDebitCard(card);
                else
                    response = resetCreditCard(card);
                return response;
            case "SI/AA/03":
                Logger.logComment("RSA locked for card " + card);
                if (AutomationData.isDebitCard())
                    response = unlockRSACard("DebitCard");
                else
                    response = unlockRSACard("CreditCard");
                return response;
            default:
                Logger.logWarning("Error code is not available " + errorCode);
                return null;
        }
    }

    /**
     * Reset Debit card password
     *
     * @param card
     * @throws Exception
     */
    private static Response resetDebitCard(String card) throws Exception {
        Logger.logAction(String.format("Reset Debit card %s password", card));
        OLBAdminApi.adminSignIn();
        OLBAdminApi.searchCard();
        OLBAdminApi.generateTemporaryPasswordForDebitCard();
        return resetPasswordToDefault();
    }

    /**
     * Reset Credit card password
     *
     * @param card
     * @throws Exception
     */
    private static Response resetCreditCard(String card) throws Exception {
        Logger.logAction(String.format("Reset Credit card %s password", card));
        MCAdminApi.generateTemporaryPasswordMasterCard();
        return resetPasswordToDefault();
    }

    /**
     * Unsuspend debit card
     *
     * @param card
     * @throws Exception
     */
    private static void unSuspendDebitCard(String card) throws Exception {
        Logger.logAction(String.format("UnSuspend Debit card %s", card));
        OLBAdminApi.adminSignIn();
        OLBAdminApi.searchCard();
        if (OLBAdminApi.statusFlag.get().equals("1"))
            OLBAdminApi.unSuspendCard();
        else
            Logger.logComment(String.format("Card %s is not suspended", card));
    }

    /**
     * Unlock RSA locked card
     *
     * @param cardType
     * @throws Exception
     */
    private static Response unlockRSACard(String cardType) throws Exception {
        Logger.logAction(String.format("RSA Unlock card"));
        if (cardType == "DebitCard") {
            RSAApi.setCardStatus(RSAApi.BodyType.DEBITVERIFY);
        } else {
            RSAApi.setCardStatus(RSAApi.BodyType.CREDITVERIFY);
        }
        Response response = bosVerifyCredential(AutomationData.getCardNumber(), AutomationData.getCardPassword());
        BOS_Base.assertBOSCallSuccess(getResponseNode(BOS_Base.Node.verifyCredential), response);

        return response;
    }

    /**
     * Method to verify prompt exist for given card. If exist automatically confirm.Below is the detailed process
     * Step 1: Get all cards from excel sheet , "Ignore Auto Confirm" column is used to ignore any given card from this process
     * Step 2: Loop through each card and call "Customer Procedure" api:
     * Step 3: If "Customer Procedure" return with Prompt we call "Confirm API" to confirm[which clears] the prompt
     * Note: At the end, we ability to check status of given cards.
     *
     * @throws Exception
     */
    public static void skipOSFIPrompts() throws Exception {
        DataProvider dataProvider = new DataProvider();
        cards.set(dataProvider.getAllLoginCardsFromSheet(5)); //column 5 is IgnorePromptConfirm
        Logger.logComment("Total cards : " + cards.get().size());
        if (cards.get().size() > 0) {
            for (Map.Entry card : cards.get().entrySet()) {
                //Running a browser/Device based on command to activate UI driver, so it doesn't time out
                BaseTest.sendWakeUpCommandToRemoteDriver();
                HashMap currentCard = new HashMap();
                currentCard.put(AutomationData.Key.card, card.getKey());
                AutomationData.setLoginCardDetails(currentCard);
                Response response = CustomerProcedure_API.customerProcedureResponse();
                if (response.getStatusCode() == 200) {
                    ConfirmParty_API.confirmProcess((String) card.getKey(), response);
                } else {
                    Logger.logComment(String.format("Customer Procedure API Failed.. Ignoring Confirm Prompt process.. '%s'", card.getKey()));
                    CustomerProcedure_API.cardsPromptStatus.put(AutomationData.getCurrentCard(), "CustomerProcedureFailed");
                }
            }
        } else {
            throw new Exception("Cards list is empty");
        }
        Logger.logComment(String.format("Final Status: " + Arrays.toString(CustomerProcedure_API.cardsPromptStatus.entrySet().toArray())));
    }

    /**
     * Method to check each card and take screenshot
     *
     * @throws Exception
     */
    public static void checkAllCardsAndTakeScreenShot() throws Exception {
        DataProvider dataProvider = new DataProvider();
        cards.set(dataProvider.getAllLoginCardsFromSheet(4));
        Logger.logComment("Total cards size : " + cards.get().size());
        Logger.logComment("Total cards : " + cards.get());
        boolean hasError = false;
        String errorMessage = "";
        LoginSteps loginSteps = new LoginSteps();
        String cardNumber = null, cardPassword;
        List<List<String>> data =  new ArrayList<List<String>>();
        List<String> columns = new ArrayList<>();
        columns.add("Card Number");
        columns.add("Login Success");
        columns.add("Error Message");
        columns.add("ECIF ID");
        columns.add("OCIF ID");
        data.add(columns);
        FileUtils.deleteDirectory(new File(Joiner.on(File.separator).join(MODULE_PATH, FOLDER_NAME)));

        if (cards.get().size() > 0) {
            for (Map.Entry card : cards.get().entrySet()) {
                List<String> rows = new ArrayList<>();

                try {
                    hasError = false;
                    errorMessage ="";
                    cardNumber = card.getKey().toString();
                    cardPassword = card.getValue().toString();
                    HashMap currentCard = new HashMap();
                    currentCard.put(AutomationData.Key.card, cardNumber);
                    currentCard.put(AutomationData.Key.password, cardPassword);
                    currentCard.put(AutomationData.Key.mfaAnswer, null);
                    AutomationData.setLoginCardDetails(currentCard);
                    rows.add(cardNumber);
                    loginSteps.launchAppAndVerifyHomeScreen();
                    loginSteps.loginCustomerWithCardFromDataSheet();
                } catch (Throwable e) {
                    hasError = true;
                    errorMessage = String.format("error message is: %s", e);
                } finally {
                    File scrFile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
                    // save card image to bad card and good card folders
                    String fileLocation = Joiner.on(File.separator).join(MODULE_PATH, FOLDER_NAME, !hasError ? "goodCard" : "badCard", String.format("%s.png", cardNumber));
                    FileUtils.copyFile(scrFile, new File(fileLocation));
                    setEcifOcifFromBankingProfileV1();
                    rows.add(String.valueOf(!hasError));
                    rows.add(errorMessage);
                    rows.add(getECIF());
                    rows.add(getOCIF());
                    data.add(rows);
                }
            }
            dataProvider.export2DArrayListToExcel(data,"card status",Joiner.on(File.separator).join(MODULE_PATH, FOLDER_NAME,"Card_Status.xlsx"));

        } else {
            throw new Exception("Cards list is empty");
        }
    }

    @QAFTestStep
    @Given("Data cleanup all cards")
    public void cleanUpAllCards() throws Exception {
        Logger.logStep("Check all data and reset password");
        checkAndResetCards();
    }

    @QAFTestStep
    @Then("Reset Password and Unlock Card \"(.+)\"")
    public void resetPasswordAndUnlockCard(String cardNumber) throws Exception {
        Logger.logStep(String.format("Check card number for %s and reset password", cardNumber));
        String password = (String) AutomationData.getLoginCardDetails().get(AutomationData.Key.password);
        resetCardFromCardNumber(String.valueOf(cardNumber), password);
    }

    @QAFTestStep
    @Given("Skip OSFI Prompts")
    public void osfiPromptSkipping() throws Exception {
        Logger.logStep("osfiPromptSkipping Started....");
        skipOSFIPrompts();
    }

    @QAFTestStep
    @Given("Check card and take screenshot")
    public void checkAllCards() throws Exception {
        Logger.logStep("Check all data and take screenshot");
        checkAllCardsAndTakeScreenShot();
    }
}

