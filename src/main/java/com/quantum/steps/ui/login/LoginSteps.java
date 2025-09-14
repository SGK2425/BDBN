/**
 * Login steps to use in feature files. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.login;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.locale.LocaleBase;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.olbadmin.OLBAdminApi;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.testng.Assert;

import static com.quantum.steps.api.DataCleanUp.resetCardFromCardNumber;

@QAFTestStepProvider
public class LoginSteps extends PageObject_Base {
    private static ThreadLocal<String> nickName = new ThreadLocal<String>();

    /**
     * Launch aop, Login with card and Navigate to eTransfer via More Menu
     *
     * @param cardType type of card . refer enum 'cardTypes' in Login class
     * @throws Exception
     */
    @QAFTestStep
    @Given("Launch app and Login with card type \"(.+)\" and Navigate to INTERAC eTransfer via More Menu")
    public void loginAndNavigateToInteracMenu(String cardType) throws Exception {
        Logger.logStep(String.format("Login with Card Type: %s", cardType));
        loginScreen.launchAndLoginWithCardType(cardType);
        eTransfer.navigateToETransfer();
        eTransfer.waitForEMTLandingScreenToLoad();
    }

    /**
     * Launch app and Verify Home screen
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("Launch app and Verify Home Screen")
    public void launchAppAndVerifyHomeScreen() throws Exception {
        Logger.logStep("Launch app and Verify Home screen prior to Login");
        launchBMOApplication();
        loginScreen.validateLoginScreenElements();
        Assert.assertTrue(loginScreen.isAppLanguageMatchesExecutionLanguage(), String.format("Application Language does not match Execution Language: '%s'", LocaleBase.getLanguage()));
    }

    /**
     * Launch application using lang parameter for English
     * @throws Exception
     */
    @QAFTestStep
    @Given("Launch app in browser with Language parameter for English")
    public void launchApplicationWithEnglishURL() throws Exception {
        Logger.logStep("Launch application with English URL");
        loginScreen.launchApplicationWithLangURL(LocaleBase.languageOptions.ENGLISH.toString());
    }

    /**
     * Launch application using lang parameter for non Eg or Fr
     * @throws Exception
     */
    @QAFTestStep
    @Given("Launch app in browser with Language parameter other than en or fr")
    public void launchApplicationWithSpanishURL() throws Exception {
        Logger.logStep("Launch application with Spanish URL");
        loginScreen.launchApplicationWithLangURL(LocaleBase.languageOptions.SPANISH.toString());
    }

    /**
     * Launch application using lang parameter for French
     * @throws Exception
     */
    @QAFTestStep
    @Given("Launch app in browser with Language parameter for French")
    public void launchApplicationWithFrenchURL() throws Exception {
        Logger.logStep("Launch application with French URL");
        loginScreen.launchApplicationWithLangURL(LocaleBase.languageOptions.FRENCH.toString());
    }

    /**
     * Launch application without lang parameter
     * @throws Exception
     */
    @QAFTestStep
    @Given("Launch app in browser without language parameter")
    public void launchApplicationWithoutLangURL() throws Exception {
        Logger.logStep("Launch application without language parameter");
        launchBMOApplication();
        waitForPageToLoad();
    }



    /**
     * Launch app and Verify Home screen
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("Enter Login details for card type \"(.+)\"")
    public void enterLoginDetailsForCardType(String cardType) throws Exception {
        Logger.logStep(String.format("Enter Login credentials for cardType: %s", cardType));
        // Get Test Card details
        String cardNumber = AutomationData.getLoginCardNumber();
        String password = AutomationData.getLoginPassword();
        loginScreen.enterLoginCredentials(cardNumber, password);
        loginScreen.clickLoginSubmitButton();
        otpModal.authenticateWithOTP();
        loginScreen.enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
    }

    /**
     * Login user with a specific type of card.
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Login customer with card number")
    public void loginCustomerWithCardFromDataSheet() throws Exception {
        Logger.logStep("Login Customer with Card provided via Data Sheet");
        loginScreen.loginCustomerWithCardFromDataSheet();
    }

    /**
     * Login user with a specific type of card.
     *
     * @param cardType - type of card
     * @throws Exception
     */
    @QAFTestStep
    @When("Login with a \"(.+)\" card")
    public void loginCardHolderType(String cardType) throws Exception {
        Logger.logStep(String.format("Login with card type - %s", cardType));
        loginScreen.loginCardHolderType(cardType);
        experienceDialog.closeExperienceDialog();
    }

    /**
     * Login with card holder that does not have Auto Deposit registrations
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Login with a card, with no AD registration")
    public void loginCardWithNoADRegistrations() throws Exception {
        Logger.logStep("Login card with No AD registration");
        String cardNumber = loginScreen.getCardNumber(LoginBase.cardTypes.DMC_RETAIL.toString(), LoginBase.autoDepositRegConditions.NO_AD.getCondition());
        loginScreen.loginCardHolder(cardNumber, AutomationData.PASSWORDNEW);
    }

    /**
     * Login with card holder that does not have EMT registration
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Login with a card, with no EMT registration")
    public void loginCardWithNoEMTRegistration() throws Exception {
        Logger.logStep("Login card with No EMT registration");
        String cardNumber = AutomationData.DMCRetailCard.DMC_RETAIL_NO_EMT_CARD;
        loginScreen.loginCardHolder(cardNumber, AutomationData.PASSWORDNEW);
    }

    /**
     * Login with card holder that does not have eligible EMT accounts
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Login with a card, with no Eligible EMT Accounts")
    public void loginCardWithNoEligibleEMTAccounts() throws Exception {
        Logger.logStep("Login card with No Eligible EMT accounts");
        String cardNumber = AutomationData.DMCRetailCard.DMC_RETAIL_NO_ELIGIBLE_EMT_ACCOUNTS;
        loginScreen.loginCardHolder(cardNumber, AutomationData.PASSWORDNEW);
    }

    /**
     * Login with card holder based on card type and does not have AD registration
     *
     * @param cardType
     * @throws Exception
     */
    @QAFTestStep
    @When("Login with a \"(.+)\" card, with no AD registration")
    public void loginCardHolderTypeWithNoADRegistrations(String cardType) throws Exception {
        Logger.logStep(String.format("Login card type '%s' with No AD registration", cardType));
        String cardNumber = loginScreen.getCardNumber(cardType, LoginBase.autoDepositRegConditions.NO_AD.getCondition());
        loginScreen.loginCardHolder(cardNumber, AutomationData.PASSWORD);
    }

    /**
     * Launch app, Login with card and Navigate to account list
     *
     * @param cardType type of card . refer enum 'cardTypes' in Login class
     * @throws Exception
     */
    @QAFTestStep
    @Given("Launch app and Login with card type \"(.+)\" and Select Account to Navigate to Transaction List")
    public void loginAndNavigateToTransactionList(String cardType) throws Exception {
        Logger.logStep(String.format("Launching App and Logging in as a '%s', then navigate to Transaction List", cardType));
        loginScreen.launchAndLoginWithCardType(cardType);
        accountSummary.selectAccountInAccountSummary(getLast4Characters(loginScreen.getLoginCardNumber()));
    }

    /**
     * Login with card type, condition and then navigate to Manage Auto Deposit
     *
     * @param cardType  card type
     * @param condition condition of auto deposit
     * @throws Exception
     */
    @QAFTestStep
    @Given("Login with card type \"(.+)\" with \"(.+)\" and select Manage Auto Deposit")
    public void loginCardTypeWithConditionAndNavigateToAutoDeposit(String cardType, String condition) throws Exception {
        Logger.logStep(String.format("Login with Card Type '%s', and navigate to AutoDeposit", cardType));
        loginScreen.loginCardTypeWithCondition(cardType, condition);
        eTransfer.navigateToManageAutoDeposit();
    }

    /**
     * Click on Debit card registration link
     */
    @QAFTestStep
    @When("Click on Debit card registration Link")
    public void debitCardRegistrationLink() throws Exception {
        Logger.logStep("Click on Debit card registration link");
        loginScreen.clickDebitCardRegistrationLink();
    }

    /**
     * Click on Credit card registration link
     */
    @QAFTestStep
    @When("Click on Credit card registration Link")
    public void creditCardRegistrationLink() throws Exception {
        Logger.logStep("Click on Credit card registration link");
        loginScreen.clickCreditCardRegistrationLink();
    }

    /**
     * Click on Forgot password link
     */
    @QAFTestStep
    @When("Click on Forgot Password Link")
    public void forgotPasswordLink() throws Exception {
        Logger.logStep("Click on Forgot password link");
        loginScreen.clickForgotPasswordLink();
    }

    /**
     * Verify Debit card registration link
     */
    @QAFTestStep
    @When("Verify Debit card registration page appears")
    public void verifyDebitCardRegistrationPage() throws Exception {
        Logger.logStep("Verify Debit card registration page");
        loginScreen.verifyDebitCardRegistrationPage();
    }

    /**
     * Verify Credit card registration Page
     */
    @QAFTestStep
    @When("Verify Credit card registration page appears")
    public void verifyCreditCardRegistrationPage() throws Exception {
        Logger.logStep("Verify Credit card registration page");
        loginScreen.verifyCreditCardRegistrationPage();
    }

    /**
     * Verify Forgot Password Page
     */
    @QAFTestStep
    @When("Verify Forgot password page appears")
    public void verifyForgotPasswordPage() throws Exception {
        Logger.logStep("Verify Forgot Password page");
        loginScreen.verifyForgotPasswordPage();
    }

    /**
     * Enter Blank Card and password
     */
    @QAFTestStep
    @When("Fill out blank card number and password")
    public void submitBlankCardAndPassword() throws Exception {
        Logger.logStep("Fill in blank card and password");
        loginScreen.enterLoginCredentials("", "");
        loginScreen.clickLoginSubmitButton();
    }

    /**
     * Verify Error Text on card number field
     */
    @QAFTestStep
    @When("Verify Error Text on card number field")
    public void verifyErrorTextOnBlankCard() throws Exception {
        Logger.logStep("Verify Error Text on card number field");
        loginScreen.verifyErrorTextOnBlankCardNumber();
    }

    /**
     * Verify Error Text on password field
     */
    @QAFTestStep
    @When("Verify Error Text on password field")
    public void verifyErrorTextOnBlankPassword() throws Exception {
        Logger.logStep("Verify Error Text on card number field");
        loginScreen.verifyErrorTextOnBlankPassword();
    }

    /**
     * Enter Invalid Login
     */
    @QAFTestStep
    @When("Enter Invalid Login details")
    public void enterInvalidLoginDetails() throws Exception {
        Logger.logStep("Enter Invalid Login details");
        loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), "123456");
        loginScreen.clickLoginSubmitButton();
    }

    /**
     * Verify Error message Invalid Login
     */
    @QAFTestStep
    @Then("Verify Error Message for Invalid Login")
    public void verifyErrorMessageForInvalidLogin() throws Exception {
        Logger.logStep("Verify Error Message for Invalid Login");
        loginScreen.verifyErrorMessageInvalidLogin();
    }

    /**
     * Verify Error message Account Locked
     */
    @QAFTestStep
    @Then("Verify Error Message for Account Locked")
    public void verifyErrorMessageAccountLocked() throws Exception {
        Logger.logStep("Verify Error Message for Account Locked");
        loginScreen.verifyErrorMessageAccountLocked();
    }

    /**
     * Click SignIn Again
     */
    @QAFTestStep
    @Then("Click SignIn Again")
    public void clickSignInAgain() throws Exception {
        Logger.logStep("Click SignIn Again Button");
        loginScreen.clickSignInAgain();
    }

    /**
     * Verify Error Message for RSA Locked
     */
    @QAFTestStep
    @Then("Verify Error Message for RSA Locked")
    public void verifyErrorMessageRSALocked() throws Exception {
        Logger.logStep("Verify Error Message for RSA Locked");
        loginScreen.verifyRSALockedCardError();
    }

    /**
     * UnTrust the device
     */
    @QAFTestStep
    @When("UnTrust the device And Continue")
    public void untrustDevice() throws Exception {
        Logger.logStep("UnTrust the device");
        loginScreen.trustTheDevice(false);
    }

    /**
     * Trust the device
     */
    @QAFTestStep
    @When("Trust the device And Continue")
    public void TrustDevice() throws Exception {
        Logger.logStep("Trust the device");
        loginScreen.trustTheDevice(true);
    }

    /**
     * signOut from application
     */
    @QAFTestStep
    @Then("Sign out from Application")
    public void signOutFromApplication() throws Exception {
        Logger.logStep("Logout from Application");
        loginScreen.signOut();
        experienceDialog.closeExperienceDialog();
    }
    /**
     * click login button
     */
    @QAFTestStep
    @When("Click SignIn button")
    public void signIn() throws Exception {
        Logger.logStep("Click SignIn button");
        loginScreen.clickLoginSubmitButton();
    }

    /**
     * login with temp password
     */
    @QAFTestStep
    @When("Login with temporary Password")
    public void loginWithTemporaryPassword() throws Exception {
        Logger.logStep("Login with Temp password");
        String cardNumber = AutomationData.getLoginCardNumber();
        String password = OLBAdminApi.temporaryPassword.get();
        loginScreen.loginWithTempPassword(cardNumber, password, true);
    }

    /**
     * Remember card and login with temp password
     * @throws Exception
     */
    @QAFTestStep
    @When("Remember card and Login with Temp Password")
    public void rememberCardAndLoginWithTempPassword() throws Exception {
        Logger.logStep("Remember card and Login with Temp Password");
        loginScreen.clickRememberMyCard();
        String cardNumber = AutomationData.getLoginCardNumber();
        String password = OLBAdminApi.temporaryPassword.get();
        loginScreen.loginWithTempPassword(cardNumber, password, false);
    }

    /**
     * Check remember card checkbox and verify Nickname field displays
     */
    @QAFTestStep
    @When("Check Remember card and Verify Nickname field")
    public void checkRememberCardAndVerifyNicknameField() throws Exception {
        Logger.logStep("Check Remember card and Verify Nickname field");
        loginScreen.clickRememberMyCard();
    }

    /**
     * Verify Pop over text
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify PopOver on Remember card")
    public void verifyPopOverRememberCard() throws Exception {
        Logger.logStep("Verify PopOver Text on Remember card");
        loginScreen.verifyPopOverRememberCard();
    }

    /**
     * Enter invalid nickname
     * @throws Exception
     */
    @QAFTestStep
    @When("Enter invalid Nickname")
    public void enterInvalidNickname() throws Exception {
        Logger.logStep("Enter invalid Nickname");
        loginScreen.enterNickName("ABC$@");
    }

    /**
     * Verify Inline error invalid nickname
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Error Text for invalid Nickname")
    public void verifyInvalidNickNameError() throws Exception {
        Logger.logStep("Verify Error Text for invalid Nickname");
        loginScreen.verifyErrorMsgInvalidNickname();
    }

    /**
     * Enter nickname > 6 chars
     * @throws Exception
     */
    @QAFTestStep
    @When("Enter Nickname greater than 6 chars")
    public void enterMaxNickname() throws Exception {
        nickName.set(generateText(1));
        Logger.logStep("Enter Nickname greater than 6 chars "+nickName.get());
        loginScreen.enterNickName(nickName.get());
    }

    /**
     * Verify Nickname max length
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Max Nickname field length")
    public void verifyNickNameFieldMaxLength() throws Exception {
        Logger.logStep("Verify Max Nickname field length");
        loginScreen.verifyNickNameLength();
    }

    /**
     * Login with Remember card without Nickname
     * @throws Exception
     */
    @QAFTestStep
    @When("Login with Remember card without Nickname")
    public void loginWithRememberCardWithoutNickname() throws Exception {
        Logger.logStep("Login with Remember card without Nickname");
        loginScreen.clickRememberMyCard();
        loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword());
        loginScreen.clickLoginSubmitButton();
        otpModal.authenticateWithOTP();
        loginScreen.enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
        biometrics.clickMaybeLater();
        experienceDialog.closeExperienceDialog();
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    @QAFTestStep
    @When("^Enter Login credentials, Remember without Nickname and select Login button$")
    public void rememberCardWithoutNickNameAndSelectLogin() throws Exception {
        Logger.logStep("Enter login credentials, Remember without Nickname and select Login button$");
        loginScreen.clickRememberMyCard();
        loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword());
        loginScreen.clickLoginSubmitButton();
    }
    @QAFTestStep
    @When("^Enter Login credentials, Do not remember card and select login button$")
    public void doNotRememberCardAndSelectLogin() throws Exception {
        Logger.logStep("Enter login credentials, Do not Remember card and select Login button$");
        loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword());
        loginScreen.clickLoginSubmitButton();
        experienceDialog.closeExperienceDialog();
    }

    /**
     * login with second card after log out within the same session
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Login with Biometrics Second Card$")
    public void switchToBiometricsSecondCard() throws Exception {
        Logger.logStep("Login with Remember card without Nickname");
        loginScreen.selectSignInWithDifferentCardFromDropdown();
        AutomationData.switchCustomer(AutomationData.getAnotherCardNumberForETransfer(), AutomationData.getAnotherCardPasswordForETransfer(), AutomationData.FEATURE.BIOMETRICS);
        loginScreen.enterLoginCredentials(AutomationData.getAnotherCardNumberForETransfer(), AutomationData.getAnotherCardPasswordForETransfer());
        loginScreen.clickRememberMyCard();
        loginScreen.clickLoginSubmitButton();
        otpModal.authenticateWithOTP();
        loginScreen.enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
        experienceDialog.closeExperienceDialog();
        accountSummary.waitForAccountsSummaryScreenToLoad();

    }
    /**
     * Login with Remember card with Nickname
     * @throws Exception
     */
    @QAFTestStep
    @When("Login with Remember card with Nickname")
    public void loginWithRememberCardWithNickname() throws Exception {
        Logger.logStep("Login with Remember card with Nickname");
        loginScreen.clickRememberMyCard();
        nickName.set(generateText(6));
        loginScreen.enterNickName(nickName.get());
        loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword());
        loginScreen.clickLoginSubmitButton();
        otpModal.authenticateWithOTP();
        loginScreen.enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
        biometrics.clickMaybeLater();
        experienceDialog.closeExperienceDialog();
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    /**
     * Login with Remember card with Nickname
     * @throws Exception
     */
    @QAFTestStep
    @When("Login with Remember card with same Nickname")
    public void loginWithRememberCardWithSameNickname() throws Exception {
        Logger.logStep("Login with Remember card with Nickname");
        loginScreen.clickRememberMyCard();
        loginScreen.enterNickName(nickName.get());
        loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword());
        loginScreen.clickLoginSubmitButton();
        loginScreen.enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
        biometrics.clickMaybeLater();
        experienceDialog.closeExperienceDialog();
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    /**
     * Verify Card is Remembered without Nickname
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Card is Remembered without Nickname")
    public void verifyCardIsRememberedWithOutNickname() throws Exception {
        Logger.logStep("Verify Card is Remembered without Nickname");
        loginScreen.verifyCardFromDropdownByCardNum(AutomationData.getLoginCardNumber());
    }

    /**
     * Verify Card is Remembered with Nickname
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Card is Remembered with Nickname")
    public void verifyCardIsRememberedWithNickname() throws Exception {
        Logger.logStep("Verify Card is Remembered with Nickname");
        loginScreen.verifyCardFromDropdownByNickname(nickName.get());
    }

    /**
     * Forget the card
     * @throws Exception
     */
    @QAFTestStep
    @When("Forget the card")
    public void forgetTheCard() throws Exception {
        Logger.logStep("Forget the card");
        loginScreen.forgetTheCard(AutomationData.getLoginCardNumber());
    }

    /**
     * Verify Forget Card text and click No
     * @throws Exception
     */
    @QAFTestStep
    @Then("Forget the card No and Verify Card is not removed")
    public void clickNoAndVerifyCardIsNotRemoved() throws Exception {
        Logger.logStep("Forget the card No and Verify Card is not removed");
        loginScreen.clickNoAndVerifyCardIsNotRemoved(AutomationData.getLoginCardNumber());
    }

    /**
     * Login with Remembered card from dropdown
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Sign in with different card")
    public void selectSignInWithDiffCard() throws Exception {
        Logger.logStep("Select Sign in with different card");
        loginScreen.selectSignInWithDifferentCardFromDropdown();
    }

    /**
     * Login with Remembered card from dropdown
     * @throws Exception
     */
    @QAFTestStep
    @Then("Login with remembered card")
    public void loginWithRememberedCardFromDropdown() throws Exception {
        Logger.logStep("Login with remembered card");
        String cardNumber = (String) AutomationData.getLoginCardDetails().get(AutomationData.Key.card);
        String password = (String) AutomationData.getLoginCardDetails().get(AutomationData.Key.password);
        loginScreen.loginWithRememberedCard(cardNumber, password);
    }

    @QAFTestStep
    @Then("Select original remembered card from dropdown")
    public void selectOriginalRememberedCardFromDropdown() throws Exception {
        Logger.logStep("Select original remembered card from dropdown");
        AutomationData.switchCustomer(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword(), AutomationData.FEATURE.BIOMETRICS);
        String cardNumber = (String) AutomationData.getLoginCardDetails().get(AutomationData.Key.card);
        Logger.logStep("-----Card Selected----"+cardNumber);
        loginScreen.selectCardFromDropdownByCardNum(cardNumber);

    }

    /**
     * Verify Count of cards in dropdown by card num
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Card is remembered once")
    public void verifyDuplicateCardsAreNotRemembered() throws Exception {
        Logger.logStep("Verify Card is remembered once");
        loginScreen.verifyDuplicateCardIsNotRemembered(AutomationData.getLoginCardNumber());
    }

    /**
     * Uncheck Remember card and verify Nickname field is hidden
     * @throws Exception
     */
    @QAFTestStep
    @When("UnCheck Remember card and Verify Nickname field is hidden")
    public void unCheckRememberCardAndVerifyNickNameFieldIsHidden() throws Exception {
        Logger.logStep("UnCheck Remember card and Verify Nickname field is hidden");
        loginScreen.UnCheckRememberMyCard();
    }

    @QAFTestStep
    @When("Login with otp card and password")
    public void loginWithOTPCardPassword() throws Exception {
        Logger.logStep("Login with OTP card and password");
        loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword());
        loginScreen.clickLoginSubmitButton();
        try {
            otpModal.waitForOTPModalToDisplay(true);
        } catch (Exception e){
            e.printStackTrace();
            resetCardFromCardNumber(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword());
            launchAppAndVerifyHomeScreen();
            loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword());
            loginScreen.clickLoginSubmitButton();
        }
    }

    @QAFTestStep
    @When("Login with otp card and password being \"(.+)\"")
    public void loginWithOTPCardPasswordGetCurrentPassword(String password) throws Exception {
        Logger.logStep("Login with OTP card and password being: "+ password);
        loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), password);
        loginScreen.clickLoginSubmitButton();
    }

    @QAFTestStep
    @When("Click Continue button on Bind Device screen")
    public void continueOnBindDevice() throws Exception {
        Logger.logStep("Click Continue button on Bind Device screen");
        loginScreen.clickBindDeviceContinue();
    }

    /**
     * Switch jSessionID cookie to info from Automation Data Sheet
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Switch jSessionID cookie")
    public void switchJSessionIdCookie() throws Exception {
        String jvmFromDataSheet = AutomationData.getJsessionId();
        Logger.logStep(String.format("Switch jSessionID cookie to: %s", jvmFromDataSheet));
        String jSessionId = setJSessionIDCookie(jvmFromDataSheet);
        Logger.logComment("jSessionID: " + jSessionId);

        //TODO: code to handle BLT cookie. As of now, this is only for Legacy Mobile on Production. May need to be updated for CDB
        if (isMWebOnComputer()) {
            String bltFromDataSheet = AutomationData.getBLTCookie();
            Logger.logComment(String.format("Get BLT cookie for jvm '%s' : %s", jvmFromDataSheet, bltFromDataSheet));
            String blt = setBLTCookie(bltFromDataSheet);
            Logger.logComment(String.format("BLT cookie that we set from datasheet: %s", blt));
        }
    }

    /**
     * Switch CDBBOSSITEID cookie to info from Automation Data Sheet
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Switch CDBBOSSITEID cookie")
    public void switchCDBBOSSITEIDCookie() throws Exception {
        String cdbBosSiteIdCookie = setCdbbossiteidCookie("blue56-BCC");
        Logger.logComment("cdbBosSiteIdCookie: " + cdbBosSiteIdCookie);
    }

    @QAFTestStep
    @When("Verify jSessionID cookie has changed for JVM")
    public void verifyJSessionIdCookie() throws Exception {
        String actualJSessionID = getJSessionWithExistingJVM();
        String expectedJSessionID = globalJSessionID.get();

        String actualJVM = actualJSessionID.split(":")[1];
        String expectedJVM = expectedJSessionID.split(":")[1];

        Logger.logComment("actualJSessionID: " + actualJSessionID);
        Logger.logComment("expectedJSessionID: " + expectedJSessionID);

        // This is required only to Publish the actual JVM info on Perfecto Dashboard Report
        sendPerfectoCommandToPublishOnReport(String.format("JSESSION JVM: %s", actualJSessionID));
        Assert.assertEquals(actualJVM, expectedJVM, String.format("Actual and Expected JVM's do NOT match: %s and %s", actualJVM, expectedJVM));

        // Verify BLT cookie is set where necessary
        verifyBLTCookie();
    }

    @QAFTestStep
    @When("Verify BLT cookie for JVM")
    public void verifyBLTCookie() throws Exception {
        //TODO: code to handle BLT cookie. As of now, this is only for Legacy Mobile on Production. May need to be updated for CDB
        if (isMWebOnComputer()) {

            String actualBLT = getBLTCookieFromBrowser();
            String expectedBLT = globalBLTCookie.get();
            Assert.assertNotNull(actualBLT, String.format("BLT cookie expected '%s', but got null", expectedBLT));

            String actualJSessionID = getJSessionWithExistingJVM();
            String actualJVM = actualJSessionID.split(":")[1];

            actualBLT = (actualBLT.split("BLT=")[1]).split(";")[0];

            Logger.logComment("actualBLT: " + actualBLT);
            Logger.logComment("expectedBLT: " + expectedBLT);

            // This is required only to Publish the actual JVM info on Perfecto Dashboard Report
            sendPerfectoCommandToPublishOnReport(String.format("BLT Cookie '%s' on JVM '%s'", actualBLT, actualJVM));
            Assert.assertEquals(actualBLT, expectedBLT, String.format("Actual BLT '%s' and Expected BLT '%s 'do NOT match on JVM: %s", actualBLT, expectedBLT, actualJVM));
        }
    }

    @QAFTestStep
    @When("Verify CdbbosSiteId cookie has changed")
    public void verifyCdbBosSiteIdCookieHasChanged() throws Exception {
        String actualCdbbossiteID = getCdbbossiteIdWithExistingJVM();
        actualCdbbossiteID = actualCdbbossiteID.split("=")[1];
        actualCdbbossiteID = actualCdbbossiteID.split(";")[0];
        String expectedCdbbossiteID = globalCdbbossiteID.get();

        Logger.logComment("actualCdbbossiteID: " + actualCdbbossiteID);
        Logger.logComment("expectedCdbbossiteID: " + expectedCdbbossiteID);

        // This is required only to Publish the actual CdbbossiteId info on Perfecto Dashboard Report
        sendPerfectoCommandToPublishOnReport(String.format("CdbbossiteId JVM: %s", actualCdbbossiteID));
        Assert.assertEquals(actualCdbbossiteID, expectedCdbbossiteID, String.format("Actual and Expected CdbbossiteId do NOT match: %s and %s", actualCdbbossiteID, expectedCdbbossiteID));
    }

    @QAFTestStep
    @When("Enter card number more than 16 chars")
    public void enterCardNumberMoreThanMaxCount() throws Exception {
        Logger.logStep("Enter card number more than 16 chars");
        loginScreen.enterLoginCredentials(AutomationData.getCardNumber()+"1234","");
    }

    @QAFTestStep
    @Then("Verify card number max char count")
    public void verifyCardNumberMaxCharCount() throws Exception {
        Logger.logStep("Verify card number max char count");
        loginScreen.verifyCardNumberFieldCharCount(19);
    }

    @QAFTestStep
    @When("Enter Login password more than 32 chars")
    public void enterLoginPasswordMaxCount() throws Exception {
        Logger.logStep("Enter Login password more than 32 chars");
        loginScreen.enterLoginCredentials("","Pass1@700012345678901234567890123");
    }

    @QAFTestStep
    @Then("Verify Login password max char count")
    public void verifyPasswordMaxCharCount() throws Exception {
        Logger.logStep("Verify Login password max char count");
        loginScreen.verifyPasswordFieldCharCount(32);
    }

    @QAFTestStep
    @When("Enter Login password with French chars")
    public void enterLoginPassFrenchChars() throws Exception {
        Logger.logStep("Enter Login password with French chars");
        loginScreen.enterLoginCredentials(AutomationData.getCardNumber(), "PÂâs");
    }

    @QAFTestStep
    @Then("Verify French chars are allowed in Login Password field")
    public void verifyFrenchCharsAreAllowedInPassword() throws Exception {
        Logger.logStep("Verify French chars are allowed in Login Password field");
        loginScreen.verifyPasswordFieldCharCount(4);
    }

    @QAFTestStep
    @Then("Click on 'Continue' on Online Banking for business tile")
    public void clickContinueOnOnlineBankingForBusiness() throws Exception {
        Logger.logStep("Click on 'Continue' on Online Banking for business tile");
        loginScreen.clickOnContinueForOnlineBankingForBusiness();
    }

    @QAFTestStep
    @Then("Verify Online Banking for business page can be opened from Cancel Deeplink")
    public void verifyCancelCanOpenOLBB() throws Exception {
        Logger.logStep("Verify Online Banking for business page can be opened from Cancel Deeplink");
        //As per BDBN-12208
        loginScreen.verifyOnlineBankingForBusinessLoginPage(AutomationData.DEEPLINK_TOKEN_PREFIX.RECEIVE.getPrefix(),AutomationData.invalidETransferToken);
    }

    @QAFTestStep
    @Then("Verify Online Banking for business page can be opened from Receive Deeplink")
    public void verifyReceiveCanOpenOLBB() throws Exception {
        Logger.logStep("Verify Online Banking for business page can be opened from Receive Deeplink");
        loginScreen.verifyOnlineBankingForBusinessLoginPage(AutomationData.DEEPLINK_TOKEN_PREFIX.RECEIVE.getPrefix(),AutomationData.invalidETransferToken);
    }

    @QAFTestStep
    @Then("Verify Online Banking for business page can be opened from Fulfill Deeplink")
    public void verifyFulfillCanOpenOLBB() throws Exception {
        Logger.logStep("Verify Online Banking for business page can be opened from Fulfill Deeplink");
        //As per BDBN-12208
        loginScreen.verifyOnlineBankingForBusinessLoginPage(AutomationData.DEEPLINK_TOKEN_PREFIX.RECEIVE.getPrefix(),AutomationData.invalidETransferToken);
    }

    @QAFTestStep
    @Then("Set the application language to french")
    public void setAppLangToFrench() throws Exception{
        Logger.logStep("Setting the application language to French by toggling the language button on SignIn screen");
        loginScreen.setAppLanguage(LocaleBase.languageOptions.FRENCH);
    }

    @QAFTestStep
    @Then("Set the application language to english")
    public void setAppLangToEnglish() throws Exception{
        Logger.logStep("Setting the application language to English by toggling the language button on SignIn screen");
        loginScreen.setAppLanguage(LocaleBase.languageOptions.ENGLISH);
    }

    @QAFTestStep
    @Then("Verify if the application language is set to english")
    public void verifyIfApplicationLangIsEnglish() throws Exception {
        Logger.logStep("Verify if the application language is set to english");
        loginScreen.verifyAppLanguageIsSetToEnglish();
    }

    @QAFTestStep
    @Then("Verify if the application language is set to french")
    public void verifyIfApplicationLangIsFrench() throws Exception {
        Logger.logStep("Verify if the application language is set to french");
        loginScreen.verifyAppLanguageIsSetToFrench();
    }

    @QAFTestStep
    @Then("Set the application lang to a language provided by user via VM/Bamboo parameter")
    public void resetApplicationLanguage() throws Exception{
        Logger.logStep("Set the app language to a lang passed by user via VM/Bamboo parameter");
        loginScreen.launchApplicationWithLangURL(LocaleBase.getLanguage());
    }

    @QAFTestStep
    @Then("Verify Success Banner and Dismiss")
    public void verifySuccessBannerOnSignOut() throws Exception {
        Logger.logStep("Verify Success Banner and Dismiss");
        loginScreen.verifySuccessBannerOnSignOut();
        loginScreen.dismissSuccessBanner();

    }

    @QAFTestStep
    @Then("Verify Your Security Message")
    public void verifyYourSecurityMessage() throws Exception {
        Logger.logStep("Verify Your Security Message");
        loginScreen.waitForLoginScreenToLoad();
        loginScreen.verifyYourSecurityMessage();
    }

    @QAFTestStep
    @When("^Verify Error Message for wrong password login$")
    public void verifyFourAttemptsPassErrorBanner() throws Exception {
        Logger.logStep("User enter wrong password four times");
        loginScreen.verifyFourAttemptsPassErrorBanner();
    }
    @QAFTestStep
    @When("^Login customer with card number without verification$")
    public void loginWithoutVerification() throws Exception {
        Logger.logStep("Login customer with card number without verification");
        loginScreen.loginWithoutVerification();
    }

    @QAFTestStep
    @When("^Verify RSA Locked Card Error$")
    public void verifyRSALockedCardError() throws Exception {
        Logger.logStep("User enter RSA Locked Card");
        loginScreen.verifyRSALockedCardError();
    }

    @QAFTestStep
    @When("^Verify OTP Locked Card Error$")
    public void verifyOTPLockedCardError() throws Exception {
        Logger.logStep("Verify OTP Locked Card Error");
        loginScreen.verifyOTPLockedCardError();
    }

    @QAFTestStep
    @When("^Login with AFE second card$")
    public void loginWithAFESecondCard() throws Exception {
        Logger.logStep("Login with AFE second card");
        AutomationData.switchCustomer(AutomationData.getAnotherCardNumberForETransfer(), AutomationData.getAnotherCardPasswordForETransfer(), AutomationData.FEATURE.AFE);
        loginScreen.enterLoginCredentials(AutomationData.getAnotherCardNumberForETransfer(), AutomationData.getAnotherCardPasswordForETransfer());
        loginScreen.clickLoginSubmitButton();
        experienceDialog.closeExperienceDialog();
    }

    /**
     * click login button
     */
    @QAFTestStep
    @When("^Login - Verify eye icon on the password tab$")
    public void eyeIcon() throws Exception {
        Logger.logStep("Login - Verify eye icon on the password tab");
        loginScreen.verifyEyeIconOnPasswordField();
    }
}
