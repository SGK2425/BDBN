/**
 * Login related common methods to be defined in here. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.login;

import com.qmetry.qaf.automation.step.WebElementStepLib;
import com.qmetry.qaf.automation.ui.webdriver.QAFWebElement;
import com.quantum.interfaces.LoginInterface;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleBase.languageOptions;
import com.quantum.locale.LocaleMobile;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMobile;
import com.quantum.steps.ui.common.CommonFunctionsWeb;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.otp.OTPWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

import static com.quantum.steps.api.DataCleanUp.*;

/**
 * @Author - Created by Roland Castelino on 18th Feb 2018
 */
public abstract class LoginBase extends PageObject_Base implements LoginInterface {

    public static String securityQuestionResourceId = "input-2";
    public static String menuBar = "com.android.chrome:id/menu_button";
    public static String urlBar = "com.android.chrome:id/url_bar";
    public static String incognitoTab = LocaleMobile.Login.incognitoTab;
    public static String invalidPassThirdAttemptErrorCode = "SI/H/332";
    public static String invalidPassFourthAttemptErrorCode = "SI/H/331";
    public static String rsaErrorMsgLine4 = "SI/AA/15";

    public static String menuLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.valueType, menuBar);
    public static String urlLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.valueType, urlBar);
    public static String incognitoLocator1 = String.format("//*[contains(%s,'%s')]", "@content-desc", incognitoTab);
    public static String incognitoLocator2 = String.format("//*[contains(%s,'%s')]", "@text", incognitoTab);
    private static By BMOLogo = By.xpath(String.format("//fdc-top-navigation//header//*[@id='hn-bmo-logo']"));


    public static ThreadLocal<String> loginCardNumber = new ThreadLocal<>();
    public static ThreadLocal<String> accountType = new ThreadLocal<>();
    public static ThreadLocal<String> loginCardType = new ThreadLocal<>();


    // ************************** CDB Web locators ************************************************
    public static String pageTileXpath = "//*[@<placeolder>]";
    public static String instructionMessage16DigitCardID = "<placeholder>";
    private static String forgotPasswordLink = String.format("//span[text()='%s']/ancestor::a", LocaleWeb.HomePage.forgotPassword);
    protected static String debitCardRegistrationLink = String.format("//span[text()='%s']/ancestor::a", LocaleWeb.HomePage.debitCardRegistrationText);
    private static String creditCardRegistrationLink = String.format("//span[text()='%s']/ancestor::a", LocaleWeb.HomePage.creditCardRegistrationText);
    protected By registerANewCard = By.xpath(String.format("//h2[text()='%s']", LocaleWeb.HomePage.registerANewCardText));
    private static String loginChangePasswordXPath = "//input[contains(@id,'change-password-input')]";
    private static String updatePasswordButtonLocator = String.format("//*[contains(text(),'%s')]", LocaleWeb.HomePage.updatePasswordButton);
    private static String continueToOnlineBankingBtn = String.format("//*[contains(text(),'%s')]", LocaleWeb.HomePage.continueToOnlineBanking);
    private static By rememberCardChkBoxID = By.xpath("//div[@class='form-check']//input");
    private static String popOverBtn = "//span[@class='icon medium blue information']/ancestor::button";
    private static String popOverTxtID = "remember-card-info";
    private static String nickName = String.format("//input[starts-with(@id,'nickname-input')]");
    private static By invalidNicknameError = By.xpath("//span[contains(@id,'inline-error-nickname-input')]");
    private static By signInAgain = By.xpath(String.format("//app-in-page-error-link//*[contains(text(),'%s')]",LocaleWeb.DebitCardRegistration.backToSignIn));
    private static String cardDrpDwnID = "login-saved-cards-dropdown";
    private static String forgetThisCard = String.format("//span[contains(text(),'%s')]/ancestor::a", LocaleWeb.HomePage.forgetThisCard);
    private static String yesBtn = String.format("//span[contains(text(),'%s')]/ancestor::button", LocaleWeb.HomePage.Yes);
    private static String noBtn = String.format("//span[contains(text(),'%s')]/ancestor::button", LocaleWeb.HomePage.No);
    private static String forgetCardTxt = String.format("//p[contains(text(),'%s')]", LocaleWeb.HomePage.forgetThisCardTxt);
    protected static By lmeModalCloseButtonXpath = By.xpath("//app-lme-interstitial-content//fdc-modal//button[@id='lme-modal-close-button']");

    private static By onlineBankingForBusinessTileXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::fdc-card", LocaleWeb.HomePage.onlineBankingForBusinessTitle));
    private static By onlineBankingForBusinessButtonXpath = By.xpath("//*[@id='emt-olbb-redirect']");
    private static By onlineBankingForBusinessButtonSpanXpath = By.xpath(String.format("//*[@id='emt-olbb-redirect']//*[contains(text(),'%s')]", LocaleWeb.HomePage.continueBtnLocator));
    private static By incorrectPassErrorBannerXpath = By.xpath(String.format("", LocaleWeb.HomePage.continueBtnLocator));

    private static By onlineBankingForBusinessLoginPageTitleXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.HomePage.onlineBankingForBusinessLoginTitle));

    private static final By forgetThisCardById = By.id("login-remove-card-link");
    private static By eyeIconXpath = By.xpath("//*[contains(@class,'icon-button ng-star-inserted')]");
    private static By successBannerSignOut = By.xpath("//div[contains(@class,'alert-success')]");

    private static By dismissBtnBanner = By.xpath("//div[contains(@class,'alert-success')]//button");

    public static String challengeQuestionContinueBtnID = "<placeholder>";
    public static String challengeQuestionFieldID = "<placeholder>";
    private static String continueBtnID = "<placeholder>";
    private static By cardNumberFieldBy = By.xpath("//input[starts-with(@id,'username-input')]");
    private static By passwordFieldBy = By.xpath("//input[starts-with(@id,'password-input')]");
    protected static By submitBtnBy = By.xpath(String.format("*//fdc-button//span[text() = '%s']", LocaleWeb.HomePage.loginButtonText));
    public static String loginButtonLocator = String.format("//*[text()='%s']", LocaleWeb.HomePage.loginButtonText);
    public static By loginButtonLocatorAlternate = By.xpath("*//fdc-button[contains(@id, 'login')]");
    private static String trustDeviceLocator = String.format("//*[contains(%s, '%s')]", CommonFunctionsWeb.typeText, LocaleWeb.HomePage.trustDeviceText);
    private static String mfaInputLocator = "//fdc-input[@formcontrolname=\"mfaChallengeAnswer\"]/descendant::input";
    private static String continueButtonLocator = String.format("//*[@id='mcq-submit']//*[contains(text(),'%s')]", LocaleWeb.HomePage.continueBtnLocator);
    private static By signInAgainButtonBy = By.id("error-navigate-login");
    private static By blankCardErrorMsg = By.xpath("//span[contains(@id,'inline-error-username-input')]");
    private static By blankPasswordErrorMsg = By.xpath("//span[contains(@id,'inline-error-password-input')]");
    private static String trustCheckbox = "//input[@id='checkbox0']/following::label";
    protected static By signOutButtonBy = By.cssSelector("#hps-signout button");
    private static By continueBtn = By.cssSelector("button.primary.center");
    protected By securityTitle = By.xpath(String.format("//*[contains(text(), '%s')]", LocaleWeb.HomePage.securityMessageTitle));
    protected By securityMessage = By.xpath(String.format("//*[contains(text(), '%s')]", LocaleWeb.HomePage.securityMessage));
    protected By securityLink = By.xpath(String.format("//*[contains(text(), '%s')]//ancestor::a", LocaleWeb.HomePage.securityLinkText));
    public static final By stopLoc = By.xpath(String.format("//*[@label=\"%s\"]",LocaleWeb.DebitCardRegistration.stopText));
    private static String bannermsg = String.format("//*[@id='lp-banner-warning']//p[contains (text(), '%s')]", LocaleWeb.HomePage.bannerErrorMess);
    private static String headerMessageXpath = String.format("//h1[contains (text(), '%s')]", LocaleWeb.HomePage.invalidPassThirdAttemptLine1);
    private static String lockMessageXpath = String.format("//*[contains (text(), '%s')]", LocaleWeb.HomePage.invalidPassThirdAttemptLine2);
    private static String resetMessageXpath = String.format("//*[contains (text(), '%s')]", LocaleWeb.HomePage.invalidPassThirdAttemptLine3);
    private static String infoErrorMessageXpath = String.format("//*[contains (text(), '%s')]", LocaleWeb.HomePage.invalidPassThirdAttemptLine4);
    private static String errorCodeXpath = String.format("//*[contains (text(), '%s')]", LoginBase.invalidPassThirdAttemptErrorCode);
    private static String errorCode1Xpath = String.format("//*[contains (text(), '%s')]", LoginBase.invalidPassFourthAttemptErrorCode);
    private static String rsaErrorMsgLine1Xpath = String.format("//p[contains(text(),'%s')]", LocaleWeb.HomePage.rsaErrorMsgLine1);
    private static String rsaErrorMsgLine2Xpath = String.format("//p[contains(text(),'%s')]", LocaleWeb.HomePage.rsaErrorMsgLine2);
    private static String rsaErrorMsgLine3Xpath = String.format("//p[contains(text(),'%s')]", LocaleWeb.HomePage.rsaErrorMsgLine3);
    private static String rsaErrorMsgLine4Xpath = String.format("//p[contains(text(),'%s')]", LoginBase.rsaErrorMsgLine4);
    private static String otpErrorMsgLine1Xpath = String.format("//h1[contains(text(),'%s')]", LocaleWeb.HomePage.otpErrorMsgLine1);
    private static String otpErrorMsgLine2Xpath = String.format("//span[contains(text(),'%s')]", LocaleWeb.HomePage.otpErrorMsgLine2);
    private static String otpErrorMsgLine3Xpath = String.format("//p[contains(text(),'%s')]", LocaleWeb.HomePage.otpErrorMsgLine3);
// ****************************************************************************************
    /**
     * Enum to define card types required for login
     */
    public enum cardTypes {
        DEBIT_CARD("DebitCard"),
        CREDIT_CARD("CreditCard"),

        BDC_RETAIL("BDC Retail"),
        RETAIL("Retail"),
        BDC_SMALL_BUSINESS("BDC Small Business"),
        DMC_RETAIL_NO("DMC_RETAIL_NO"),
        DMC_RETAIL("DMC Retail"),
        DMC_SMALL_BUSINESS("DMC Small Business");

        private final String type;

        cardTypes(final String type) {
            this.type = type;
        }

        @Override
        public String toString() {
            return type;
        }
    }

    /**
     * Enum to define Auto Deposit Registration conditions
     */
    public enum autoDepositRegConditions {
        NO_AD("No AD"),
        AT_LEAST_1_AD("At least 1 AD"),
        MAX_AD("Max AD");

        private final String condition;

        autoDepositRegConditions(final String condition) {
            this.condition = condition;
        }

        public String getCondition() {
            return condition;
        }
    }

    /**
     * Login with Card provided in Login Datasheet.
     * If debitCard - use debit card
     * If creditCard - use credit card
     * If both debitCard and creditCard - use debit card
     *
     * @throws Exception
     */
    public void loginCustomerWithCardFromDataSheet() throws Exception {
        Logger.logAction("Login customer");
        String cardNumber = (String) AutomationData.getLoginCardDetails().get(AutomationData.Key.card);
        String cardType = testData.verifyCardNumberAndGetType(cardNumber);
        loginCardHolderType(cardType);
    }

    /**
     * Login user with a specific type of card.
     * Perfecto examples:
     * locked card: https://bmo-qaed.app.perfectomobile.com/reporting/test/dbb3fbc3-a930-4a1d-8342-0ef3d147f1d6
     * bad card: https://bmo-qaed.app.perfectomobile.com/reporting/test/10d091db-4b7b-4bd7-a1cf-b9888071c81c
     * good card: https://bmo-qaed.app.perfectomobile.com/reporting/test/c19b87d3-8650-41db-81ff-d33450d06f6b
     *
     * @param cardType - type of card
     * @throws Exception
     */
    public void loginCardHolderType(String cardType) throws Exception {
        Logger.logAction(String.format("Login with card type - %s", cardType));
        String cardNumber = "";
        String password = "";
        cardNumber = (String) AutomationData.getLoginCardDetails().get(AutomationData.Key.card);
        password = (String) AutomationData.getLoginCardDetails().get(AutomationData.Key.password);

        try {
            loginCardHolder(cardNumber, password);
        } catch (Exception e) {
            if (AutomationData.Environments.isProd()) {
                Logger.logWarning(String.format("Login failed for card %s", cardNumber));
                throw new Exception(e);
            }
            e.printStackTrace();
            HashMap<String, Object> cardStatus = checkCardLoginStatus(cardNumber, password);
            if ((Boolean) cardStatus.get(CARDINFO.ISLOCKED.toString())) {
                Logger.logComment("Login failed. Hence trying to reset password and login again.");
                resetCards(cardNumber, (String) cardStatus.get(CARDINFO.ERRORCODE.toString()));
                goToLoginPageWhenCardLocked();
                loginCardHolder(cardNumber, password);
            } else {
                Logger.logWarning(String.format("Login failed for card %s", cardNumber));
                throw new Exception(e);
            }
        }

        // Store the login card number in a ThreadLocal
        setLoginCardNumber(cardNumber);
        setLoginCardType(cardType);
    }

    @Override
    public void setLoginCardNumber(String cardNumber) throws Exception {
        loginCardNumber.set(cardNumber);
    }

    @Override
    public String getLoginCardNumber() throws Exception {
        return loginCardNumber.get();
    }

    @Override
    public void setLoginCardType(String cardType) throws Exception {
        loginCardType.set(cardType);
    }

    @Override
    public String getLoginCardType() throws Exception {
        return loginCardType.get();
    }

    @Override
    public void setAccountType(String cardNumber) throws Exception {
        Logger.logAction("Setting Account Type for Card Number");
        if (testData.isCreditCardMC(cardNumber)) {
            accountType.set("MasterCard");
        } else if (testData.isCreditCardVI(cardNumber)) {
            accountType.set("Visa");
        } else {
            throw new Exception(String.format("Card Number '%s' NOT recognized to identify account type", cardNumber));
        }
    }

    @Override
    public String getAccountType() throws Exception {
        Logger.logAction("Getting Account Type for Card Number");
        return accountType.get();
    }

    @Override
    public void loginCardTypeWithCondition(String cardType, String condition) throws Exception {
        Logger.logAction(String.format("Login with '%s' card and condition '%s'", cardType, condition));
        String cardNumber = getCardNumber(cardType, condition);
        loginCardHolder(cardNumber, AutomationData.PASSWORDNEW);
    }

    @Override
    public String getCardNumber(String cardType, String condition) throws Exception {
        Logger.logAction(String.format("Getting Card number for type '%s' with condition '%s'", cardType, condition));

        // BDC Retail cards
        if (cardType.equalsIgnoreCase(cardTypes.BDC_RETAIL.toString())) {

            if (condition.equalsIgnoreCase(autoDepositRegConditions.NO_AD.getCondition())) {
                return AutomationData.BDCRetailCard.BDC_RETAIL_CARD;

            } else if (condition.equalsIgnoreCase(autoDepositRegConditions.AT_LEAST_1_AD.getCondition())) {
                return AutomationData.BDCRetailCard.BDC_RETAIL_CARD;

            } else if (condition.equalsIgnoreCase(autoDepositRegConditions.MAX_AD.getCondition())) {
                // TODO add a card number
                throw new Exception(String.format("Card not available for '%s' and '%s'", cardType, condition));

            }
        }

        // BDC Small Business cards
        else if (cardType.equalsIgnoreCase(cardTypes.BDC_SMALL_BUSINESS.toString())) {

            if (condition.equalsIgnoreCase(autoDepositRegConditions.NO_AD.getCondition())) {
                // TODO add a card number
                throw new Exception(String.format("Card not available for '%s' and '%s'", cardType, condition));

            } else if (condition.equalsIgnoreCase(autoDepositRegConditions.AT_LEAST_1_AD.getCondition())) {
                return AutomationData.BDCSmallBusiness.BDC_SMALL_BUSINESS_CARD;

            } else if (condition.equalsIgnoreCase(autoDepositRegConditions.MAX_AD.getCondition())) {
                // TODO add a card number
                throw new Exception(String.format("Card not available for '%s' and '%s'", cardType, condition));
            }
        }

        // DMC Retail cards
        else if (cardType.equalsIgnoreCase(cardTypes.DMC_RETAIL.toString())) {

            if (condition.equalsIgnoreCase(autoDepositRegConditions.NO_AD.getCondition())) {
                return AutomationData.DMCRetailCard.DMC_RETAIL_NO_AD_CARD;

            } else if (condition.equalsIgnoreCase(autoDepositRegConditions.AT_LEAST_1_AD.getCondition())) {
                return AutomationData.DMCRetailCard.DMC_RETAIL_CARD;

            } else if (condition.equalsIgnoreCase(autoDepositRegConditions.MAX_AD.getCondition())) {
                // TODO add a card number
                throw new Exception(String.format("Card not available for '%s' and '%s'", cardType, condition));
            }
        }

        // DMC Small Business Cards
        else if (cardType.equalsIgnoreCase(cardTypes.DMC_SMALL_BUSINESS.toString())) {

            if (condition.equalsIgnoreCase(autoDepositRegConditions.NO_AD.getCondition())) {
                return AutomationData.DMCSmallBusiness.DMC_SMALL_BUSINESS_NO_AD_CARD;

            } else if (condition.equalsIgnoreCase(autoDepositRegConditions.AT_LEAST_1_AD.getCondition())) {
                return AutomationData.DMCSmallBusiness.DMC_SMALL_BUSINESS_CARD;

            } else if (condition.equalsIgnoreCase(autoDepositRegConditions.MAX_AD.getCondition())) {
                // TODO add a card number
                throw new Exception(String.format("Card not available for '%s' and '%s'", cardType, condition));
            }
        } else {
            throw new Exception(String.format("Card Type '%s' is not supported", cardType));
        }
        throw new Exception(String.format("Did not find Card Type '%s', with AD Registration condition '%s'", cardType, condition));
    }

    /**
     * Get Test Card details for login
     *
     * @param cardType - card type Credit / Debit
     * @return - Test Card details including card number and password
     * @throws Exception
     */
    @Override
    public Map<String, String> getTestCardLoginDetails(String cardType) throws Exception {
        Logger.logAction(String.format("Get Test Card details for card type: %s", cardType));
        Map<String, String> cardLoginDetails = new HashMap<>();

        String cardNumber = "", cardPassword = "";
        if (dataIsNotProvidedInProperty()) {
            cardNumber = AutomationData.getLoginCardNumber();
            cardPassword = AutomationData.getLoginPassword();
        } else {
            if (cardType.equalsIgnoreCase(cardTypes.DEBIT_CARD.toString())) {
                cardNumber = testData.getDebitCard();
                cardPassword = testData.getDebitCardPassword();
                if (cardNumber.isEmpty()) {
                    Logger.logWarning("Error - Debit Card is NOT available. Please provide via system properties");
                    throw new Exception("Error - Debit Card is NOT available. Please provide via system properties");
                }
            } else if (cardType.equalsIgnoreCase(cardTypes.CREDIT_CARD.toString())) {
                cardNumber = testData.getCreditCard();
                cardPassword = testData.getCreditCardPassword();
                if (cardNumber.isEmpty()) {
                    Logger.logWarning("Error - Credit Card is NOT available. Please provide via system properties");
                    throw new Exception("Error - Credit Card is NOT available. Please provide via system properties");
                }
            } else {
                throw new Exception(String.format("Card Type '%s' NOT supported", cardType));
            }
        }
        cardLoginDetails.put(cardNumber, cardPassword);
        return cardLoginDetails;
    }

    /**
     * Method loginCardHolderType overloaded
     * Login with Card type
     *
     * @param cardType DebitCard, CreditCard tempPassword, newPassword etc
     * @throws Exception
     */
    public void loginCardHolderType(String cardType, String tempPassword, String newPassword) throws Exception {
        Logger.logAction(String.format("Login with card type - %s and temporary password", cardType));
        String cardNumber = "";

        // use json data if data not provided in property
        if (dataIsNotProvidedInProperty()) {
            cardNumber = AutomationData.getLoginCardNumber();
        } else {
            // Get Test Card details with data provided in VM param
            Map loginDetails = getTestCardLoginDetails(cardType);
            cardNumber = loginDetails.keySet().toArray()[0].toString();
        }
        loginCardHolder(cardNumber, tempPassword, newPassword);

        // Store the login card number in a ThreadLocal
        setLoginCardNumber(cardNumber);
        setLoginCardType(cardType);
    }

    @Override
    public void goToLoginPageWhenCardLocked() {
        try {
            clickElement(BMOLogo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   @Override
   public boolean isIgnorePromptConfirm() throws Exception {
        try {
            return AutomationData.getIgnorePromptConfirm().equalsIgnoreCase("Y");
        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public void launchAndLoginWithCardType(String cardType) throws Exception {
        launchBMOApplication();
        loginCardHolderType(cardType);
    }

    @Override
    public void launchApplicationWithLangURL(String langValue) throws Exception {
        Logger.logAction(String.format("Launching application with lang parameter: %s", langValue));
        String langUrl = String.format("%s?lang=%s", getWebURL(), langValue);
        launchBrowserURL(langUrl);
        waitForPageToLoad();
    }

    @Override
    public void loginCardHolder(String cardNumber, String password) throws Exception {
        Logger.logAction(String.format("Logging in user with card '%s' and password '%s'", cardNumber, password));
        try {
            enterLoginCredentials(cardNumber, password);
        } catch (Exception ex) {
            ex.printStackTrace();
            Logger.logWarning("Unable to enter credentials. Most likely the Card was Remembered in the previous execution. Will try with forgetting the card");
            forgetAllCards();
            enterLoginCredentials(cardNumber, password);
        }
        clickLoginSubmitButton();
        otpModal.authenticateWithOTP();
        enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
        if (eTransfer.isReceiveMoney() || eTransfer.isFulFillRequest() || eTransfer.isCancelETransfer()) {
            Logger.logComment("Login complete");
        } else {
            Logger.logComment("Experience Dialog will be verified and closed");
            experienceDialog.closeExperienceDialog();
            accountSummary.waitForAccountsSummaryScreenToLoad();
            //TODO: Remove/fix the below hack once LME pop-up implementation is final
            if (common.checkElementPresentOrNotAfter(lmeModalCloseButtonXpath)) {
                Logger.logComment("LME Modal seem will try to close the pop-up");
                findElementBy(lmeModalCloseButtonXpath).click();
            }
        }
    }


    @Override
    public void loginCardHolder(String cardNumber, String password, String newPassword) throws Exception {
        Logger.logAction(String.format("Logging in user with card '%s' and password '%s'", cardNumber, password));
        enterLoginCredentials(cardNumber, password);
        clickLoginSubmitButton();
        otpModal.authenticateWithOTP();
        enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
        enterNewPassword(newPassword);
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    @Override
    public void enterSecurityAnswer(String securityAns) throws Exception {
        //Check if Challenge Question Page is Appeared or Not
        if (!OTPWeb.otpDisplay.get()) {
            if (isElementExistsByXpath(mfaInputLocator, AutomationData.WAIT_TIME_10_MS)) {
                Logger.logAction(String.format("Entering Security Answer: '%s'", securityAns));
                enterText(mfaInputLocator, securityAns);
                clickElementByXPath(continueButtonLocator);
            } else {
                Logger.logComment("Security Answer screen did not appear, so we assume it is NOT required, we are good to go");
            }
        } else
            Logger.logComment("Security Answer screen is not required as OTP Authentication is performed");
    }

    @Override
    public void enterNewPassword(String newPassword) throws Exception {
        //Check if Challenge Question Page is Appeared or Not
        if (isElementExistsByXpath(loginChangePasswordXPath, AutomationData.WAIT_TIME_30_MS)) {
            Logger.logAction(String.format("Entering New Password : '%s'", newPassword));
            enterText(loginChangePasswordXPath, newPassword);
            clickElementByXPath(updatePasswordButtonLocator);
            clickElementByXPath(continueToOnlineBankingBtn);
        } else {
            Logger.logComment("New Password input element not present");
        }
    }

    @Override
    public void waitForLoginScreenToLoad() throws Exception {
        waitForElementToLoadBy(loginButtonLocatorAlternate, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void validateLoginScreenElements() throws Exception {
        waitForLoginScreenToLoad();
        toggleLanguage();
        waitForLoginScreenToLoad();
        common.verifyPageTitle(LocaleWeb.HomePage.pageTitle);
        // TODO: add more code to validate Login screen
    }

    @Override
    public void enterLoginCredentials(String cardNumber, String password) throws Exception {
        Logger.logComment(String.format("Enter login credentials with card Num %s and password %s", cardNumber, password));
        //Sign-In seems to be failing a couple of times
        //Adding a Wait to make sure page is fully loaded
        waitForElementToPresentAndDisplayed(cardNumberFieldBy, AutomationData.WAIT_TIME_60S);
        findElementBy(cardNumberFieldBy).clear();
        findElementBy(cardNumberFieldBy).sendKeys(cardNumber);
        waitForElementToPresentAndDisplayed(passwordFieldBy, AutomationData.WAIT_TIME_60S);
        findElementBy(passwordFieldBy).clear();
        findElementBy(passwordFieldBy).sendKeys(password);
        hideKeyboard();
    }

    @Override
    public void clickLoginSubmitButton() throws Exception {
        waitForElementToPresentAndDisplayed(submitBtnBy, AutomationData.WAIT_TIME_60S);
        findElementBy(submitBtnBy).click();
    }

    @Override
    public void clickForgotPasswordLink() throws Exception {
        common.verifyTextByContainText(LocaleWeb.HomePage.forgotPassword);
        findElementAndClickByXpath(forgotPasswordLink);
    }
    @Override
    public void clickCreditCardRegistrationLink() throws Exception {
        common.verifyTextByContainText(LocaleWeb.HomePage.creditCardRegistrationText);
        findElementAndClickByXpath(creditCardRegistrationLink);
    }


    @Override
    public void verifyErrorTextOnBlankCardNumber() throws Exception {
        scrollToElement(blankCardErrorMsg);
        Assert.assertEquals(findElementBy(blankCardErrorMsg).getText(), LocaleWeb.HomePage.blankCardNumberMsg);
    }

    @Override
    public void verifyErrorTextOnBlankPassword() throws Exception {
        scrollToElement(blankPasswordErrorMsg);
        Assert.assertEquals(findElementBy(blankPasswordErrorMsg).getText(), LocaleWeb.HomePage.blankPasswordMsg);
    }

    @Override
    public void verifyErrorMessageInvalidLogin() throws Exception {
        waitForElementToLoadBy(By.id("lp-banner-danger"), AutomationData.WAIT_TIME_60S);
        Logger.logAction(String.format("Verify Invalid Login Message %s", findElementBy(By.cssSelector("#lp-banner-danger p.light")).getText()));
        Assert.assertTrue(findElementBy(By.cssSelector("#lp-banner-danger p.light")).getText().contains(LocaleWeb.HomePage.invalidLoginErrorMsg),
                String.format("Unable to verify Invalid Login message %s", LocaleWeb.HomePage.invalidLoginErrorMsg));
    }

    @Override
    public void verifyErrorMessageAccountLocked() throws Exception {
        waitForElementToLoadBy(By.cssSelector("div.error-message"), AutomationData.WAIT_TIME_60S);
        Logger.logAction(String.format("Verify Account Locked Message %s", findElementBy(By.cssSelector("div.error-message span")).getText()));
        Assert.assertTrue(findElementBy(By.cssSelector("div.error-message span")).getText().equals(LocaleWeb.HomePage.accountLockedErrorMsg),
                String.format("Unable to verify Account Locked message %s", LocaleWeb.HomePage.accountLockedErrorMsg));
    }

    @Override
    public void verifyErrorMessageRSALocked() throws Exception {
        waitForElementToLoadBy(By.cssSelector("div.error-message"), AutomationData.WAIT_TIME_60S);
        Logger.logAction(String.format("Verify Account RSA Message %s", findElementBy(By.cssSelector("div.error-message p")).getText()));
        Assert.assertTrue(findElementBy(By.cssSelector("div.error-message p")).getText().equals(LocaleWeb.HomePage.rsaLockedErrorMsg),
                String.format("Unable to verify RSA Locked message %s", LocaleWeb.HomePage.rsaLockedErrorMsg));
    }

    @Override
    public void clickSignInAgain() throws Exception {
        findElementBy(signInAgainButtonBy).click();
        Logger.logAction("Wait for Login screen to Load");
        waitForLoginScreenToLoad();
        Assert.assertTrue(findElementBy(submitBtnBy).isDisplayed(),
                "Login page is not loaded");
    }

    /*
        Validation needs to be added when checkbox is selected or not once dev work completes
     */
    @Override
    public void trustTheDevice(Boolean trust) throws Exception {
        waitForElementToLoadBy(By.xpath(trustCheckbox), AutomationData.WAIT_TIME_60S);
        if (!trust)
            findElementBy(By.xpath(trustCheckbox)).click();
        else
            Logger.logAction(String.format("Trust the device selected : %s", String.valueOf(trust)));
        enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    @Override
    public void loginWithTempPassword(String card, String password, Boolean clearStorage) throws Exception {
        if (clearStorage) {
            clearBrowserLocalStorage();
            getDriver().navigate().refresh();
        }
        toggleLanguage();
        enterLoginCredentials(card, password);
        clickLoginSubmitButton();
        otpModal.authenticateWithOTP();
        enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
    }

    @Override
    public void clickRememberMyCard() throws Exception {
        findElementBy(rememberCardChkBoxID).click();
        Assert.assertTrue(findElementBy(By.xpath(nickName)).isDisplayed(),
                "Nickname field is not displayed");
        if(!AutomationData.isFirstTimeBiometrics.get()){
            AutomationData.isFirstTimeBiometrics.set(true);
        } else {
            AutomationData.isFirstTimeBiometrics.set(false);
        }
    }

    @Override
    public void verifyPopOverRememberCard() throws Exception {
        findElementAndClickByXpath(popOverBtn);
        Assert.assertEquals(findElementBy(By.id(popOverTxtID)).getText(), LocaleWeb.HomePage.popOverText);
    }

    @Override
    public void enterNickName(String name) throws Exception {
        findElementBy(By.xpath(nickName)).sendKeys(name);
    }

    @Override
    public void verifyNickNameLength() throws Exception {
        WebElement nickNameText = findElementBy(By.xpath(nickName));
        Assert.assertEquals(nickNameText.getAttribute("value").length(),
                Integer.parseInt(nickNameText.getAttribute("maxlength")));
    }

    @Override
    public void verifyErrorMsgInvalidNickname() throws Exception {
        Assert.assertEquals(findElementBy(invalidNicknameError).getText(), LocaleWeb.HomePage.invalidNicknameError);
    }

    @Override
    public void selectCardFromDropdownByCardNum(String cardNum) throws Exception {
        String cardNumLastFourDigits = cardNum.substring(cardNum.length() - 4);
        findElementAndClickByID(cardDrpDwnID);
        findElementBy(By.xpath(String.format("//option[contains(text(),\"%s\")]", cardNumLastFourDigits))).click();
    }

    @Override
    public void selectCardFromDropdownByNickname(String nickname) throws Exception {
        findElementAndClickByID(cardDrpDwnID);
        findElementBy(By.xpath(String.format("//option[contains(text(),\"%s\")]", nickname))).click();
    }

    @Override
    public void verifyCardFromDropdownByCardNum(String cardNum) throws Exception {
        String cardNumLastFourDigits = cardNum.substring(cardNum.length() - 4);
        Logger.logComment("Validating card number last 4 digits from dropdown " + cardNumLastFourDigits);
        Assert.assertTrue(findElementBy(By.xpath(String.format("//option[contains(text(),'%s') and @selected='true']", cardNumLastFourDigits))).isDisplayed(),
                "Last 4 digits card number is not pre-selected in dropdown " + cardNumLastFourDigits);
    }

    @Override
    public void verifyCardFromDropdownByNickname(String nickname) throws Exception {
        Logger.logComment("Validating Nickname from dropdown " + nickname);
        Assert.assertTrue(findElementBy(By.xpath(String.format("//option[contains(text(),'%s') and @selected='true']", nickname))).isDisplayed(),
                "Nickname is not pre-selected in dropdown " + nickname);
    }

    @Override
    public void selectSignInWithDifferentCardFromDropdown() throws Exception {
        findElementAndClickByID(cardDrpDwnID);
        findElementBy(By.xpath("//option[@value='1']")).click();
        Assert.assertTrue(findElementBy(cardNumberFieldBy).isDisplayed(),
                "Card Number field is not available");
    }

    @Override
    public void forgetTheCard(String cardNum) throws Exception {
        toggleLanguage();
        selectCardFromDropdownByCardNum(cardNum);
        findElementAndClickByXpath(forgetThisCard);
        findElementAndClickByXpath(yesBtn);
        Assert.assertTrue(findElementBy(cardNumberFieldBy).isDisplayed(),
                "Card is not removed from dropdown");
        clearBrowserLocalStorage();
        AutomationData.isFirstTimeBiometrics.set(false);
    }

    @Override
    public void forgetAllCards() throws Exception {
        toggleLanguage();
        int retry = 0;
        while (isElementExists(forgetThisCardById)) {
            common.scrollAndClickElement(forgetThisCardById);
            findElementAndClickByXpath(yesBtn);
            clearBrowserLocalStorage();
            retry++;

            // Check to avoid an infinite loop. We won't expect more than 3 retries at the moment.
            if (retry > AutomationData.RE_TRY_3) {
                Logger.logWarning(String.format("Forget this card was executed %d times. The forget this card link is still show. Check if this is an issue. Failing here.", retry));
                throw new Exception(String.format("Forget this card was executed %d times. The forget this card link is still show. Check if this is an issue. Failing here.", retry));
            }
        }
        Assert.assertTrue(findElementBy(cardNumberFieldBy).isDisplayed(), "Card is not removed from dropdown");
        Logger.logComment("All saved cards removed");
    }

    @Override
    public void clickNoAndVerifyCardIsNotRemoved(String cardNum) throws Exception {
        toggleLanguage();
        selectCardFromDropdownByCardNum(cardNum);
        findElementAndClickByXpath(forgetThisCard);
        Assert.assertEquals(findElementBy(By.xpath(forgetCardTxt)).getText(), LocaleWeb.HomePage.forgetThisCardTxt);
        findElementAndClickByXpath(noBtn);
        verifyCardFromDropdownByCardNum(cardNum);
    }

    @Override
    public void loginWithRememberedCard(String cardNum, String password) throws Exception {
        toggleLanguage();
        selectCardFromDropdownByCardNum(cardNum);
        findElementBy(passwordFieldBy).sendKeys(password);
        clickLoginSubmitButton();
        otpModal.authenticateWithOTP();
        AutomationData.isFirstTimeBiometrics.set(false);
    }

    @Override
    public void verifyDuplicateCardIsNotRemembered(String cardNum) throws Exception {
        String cardNumLastFourDigits = cardNum.substring(cardNum.length() - 4);
        int count = findElementBy(By.id(cardDrpDwnID)).findElements(By.xpath(String.format("//option[contains(@value,'%s')]", cardNumLastFourDigits))).size();
        Assert.assertTrue(count == 1, "Duplicate card is remembered");
    }

    @Override
    public void UnCheckRememberMyCard() throws Exception {
        findElementBy(By.xpath("//label[@for='yes']//input[contains(@aria-checked,'true')]")).click();
        try {
            findElementBy(By.xpath(nickName)).isDisplayed();
            Assert.assertFalse(findElementBy(By.xpath(nickName)).isDisplayed(), "Nickname field is visible");
        } catch (Exception e) {
            Assert.assertTrue(e.toString().contains("NoSuchElementException"), "Nickname field is not visible");
        }
        AutomationData.isFirstTimeBiometrics.set(false);
    }

    @Override
    public void clickBindDeviceContinue() throws Exception {
        if (isElementExists(continueBtn, true, AutomationData.WAIT_TIME_30S)) {
            findElementBy(continueBtn).click();
        } else
            Logger.logComment("Device binding screen does not appear.");
    }

    @Override
    public void setAppLanguage(languageOptions lang) throws Exception {
        waitForElementToLoadBy(By.xpath(GlobalsWeb.languageTextXpath), AutomationData.WAIT_TIME_60S);
        QAFWebElement el = (QAFWebElement) findElementByLoc(GlobalsWeb.headerLanguageID);
        WebElementStepLib.waitForElementVisible(el);
        boolean isEN = findElementBy(By.xpath(GlobalsWeb.languageTextXpath)).getText().contains("FR");
        if (lang.toString().equalsIgnoreCase("fr")) {
            Logger.logAction("Toggle to French mode");
            if (isEN)
                findElementAndClickByID(GlobalsWeb.headerLanguageID);
            else
                Logger.logComment("Language is already set to French");
        } else {
            Logger.logAction("Toggle to English mode");
            if (!isEN)
                findElementAndClickByID(GlobalsWeb.headerLanguageID);
            else
                Logger.logComment("Language is already set to English");
        }
    }

    @Override
    public boolean isLoginScreenEnglish() throws Exception {
        QAFWebElement el = findElementByLoc(GlobalsWeb.headerLanguageID);
        WebElementStepLib.waitForElementVisible(el);
        return findElementBy(By.xpath(GlobalsWeb.languageTextXpath)).getText().contains("FR");
    }

    @Override
    public void verifyCardNumberFieldCharCount(int count) throws Exception {
        Assert.assertEquals(findElementBy(cardNumberFieldBy).getAttribute("value").length(), count);
    }

    @Override
    public void verifyPasswordFieldCharCount(int count) throws Exception {
        Assert.assertEquals(findElementBy(passwordFieldBy).getAttribute("value").length(), count);
    }

    @Override
    public void verifyOnlineBankingForBusinessTile() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(onlineBankingForBusinessTileXpath, AutomationData.WAIT_TIME_10S);
        waitForElementToPresentAndDisplayed(onlineBankingForBusinessButtonXpath, AutomationData.WAIT_TIME_5S);
        String tileText = findElementBy(onlineBankingForBusinessTileXpath).getAttribute("innerText");
        Assert.assertTrue(tileText.contains(LocaleWeb.HomePage.onlineBankingForBusinessTxt),
                String.format("'%s' Expected Text not seen on the actual tile content '%s'", LocaleWeb.HomePage.onlineBankingForBusinessTxt, tileText));
    }

    @Override
    public void clickOnContinueForOnlineBankingForBusiness() throws Exception {
        waitForElementToPresentAndDisplayed(onlineBankingForBusinessButtonXpath, AutomationData.WAIT_TIME_5S);
        waitForAnElementPresenceToBeLocatedBy(onlineBankingForBusinessButtonSpanXpath, AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(onlineBankingForBusinessButtonXpath);
    }

    @Override
    public void verifyOnlineBankingForBusinessLoginPage(String tokenPrefix, String token) throws Exception {
        waitForElementToPresentAndDisplayed(onlineBankingForBusinessLoginPageTitleXpath, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(isBrowserLinkContainsUrl(tokenPrefix + "%3D" + token),
                String.format("'%s' Expected Text not seen in navigated URL", tokenPrefix + "%3D" + token));
    }

    @Override
    public void verifyAppLanguageIsSetToEnglish() throws Exception {
        String lang = getBrowserLanguageCode();
        Assert.assertTrue(isLoginScreenEnglish() && lang.equals(LocaleBase.languageCode.ENGLISH.toString()), String.format("Application UI language is not in English and the Lang parameter in the browser local storage is '%s' ", lang));
    }

    @Override
    public void verifyAppLanguageIsSetToFrench() throws Exception {
        String lang = getBrowserLanguageCode();
        Assert.assertTrue(!isLoginScreenEnglish() && lang.equals(LocaleBase.languageCode.FRENCH.toString()), String.format("Application UI language is not in French and the Lang parameter in the browser local storage is '%s' ", lang));
    }

    @Override
    public void verifyFourAttemptsPassErrorBanner() throws Exception{
        for(int i=1; i<=4; i++) {
            loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), AutomationData.generateRandomPassword());
            loginScreen.clickLoginSubmitButton();
            if(i<=2){
                Assert.assertEquals(LocaleWeb.HomePage.verifyInvalidLoginErrorMsg,getElementText(bannermsg).trim());
            }
            if(i>=3){
                Assert.assertEquals(LocaleWeb.HomePage.verifyInvalidPassThirdAttemptMsgLine1,getElementText(headerMessageXpath).trim());
                Assert.assertEquals(LocaleWeb.HomePage.verifyInvalidPassThirdAttemptLine2,getElementText(lockMessageXpath).trim());
                Assert.assertEquals(LocaleWeb.HomePage.verifyInvalidPassThirdAttemptLine3,getElementText(resetMessageXpath).trim());
                Assert.assertEquals(LocaleWeb.HomePage.verifyInvalidPassThirdAttemptLine4,getElementText(infoErrorMessageXpath).trim());
                if(i==3){
                    Assert.assertEquals(LoginBase.invalidPassThirdAttemptErrorCode,getElementText(errorCodeXpath).trim());
                    findElementBy(signInAgain).click();
                }else{
                    Assert.assertEquals(LoginBase.invalidPassFourthAttemptErrorCode,getElementText(errorCode1Xpath).trim());
                }
            }
        }
    }
    @Override
    public void loginWithoutVerification() throws Exception {
        loginScreen.enterLoginCredentials(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword());
        loginScreen.clickLoginSubmitButton();
    }
    @Override
    public void verifyRSALockedCardError() throws Exception{
        Assert.assertEquals(LocaleWeb.HomePage.verifyRSAErrorMsgLine1,getElementText(rsaErrorMsgLine1Xpath).trim());
        Assert.assertEquals(LocaleWeb.HomePage.verifyRSAErrorMsgLine2,getElementText(rsaErrorMsgLine2Xpath).trim());
        Assert.assertEquals(LocaleWeb.HomePage.verifyRSAErrorMsgLine3,getElementText(rsaErrorMsgLine3Xpath).trim());
        Assert.assertEquals(LoginBase.rsaErrorMsgLine4Xpath,getElementText(rsaErrorMsgLine4Xpath).trim());
    }
    @Override
    public void verifyOTPLockedCardError() throws Exception{
        Assert.assertEquals(LocaleWeb.HomePage.verifyOTPErrorMsgLine1,getElementText(otpErrorMsgLine1Xpath).trim());
        Assert.assertEquals(LocaleWeb.HomePage.verifyOTPErrorMsgLine2,getElementText(otpErrorMsgLine2Xpath).trim());
        Assert.assertEquals(LocaleWeb.HomePage.verifyOTPErrorMsgLine3,getElementText(otpErrorMsgLine3Xpath).trim());
    }
    @Override
    public void verifySuccessBannerOnSignOut() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(successBannerSignOut, AutomationData.WAIT_TIME_20S);
        String content = findElementBy(successBannerSignOut).getText();
        Assert.assertTrue(content.contains(LocaleWeb.HomePage.successBannerTxt),
                "Success Banner is not displayed after sign out");
    }
    @Override
    public void verifyEyeIconOnPasswordField() throws Exception {
        clickElementBy(eyeIconXpath,AutomationData.WAIT_TIME_3S);
    }

    @Override
    public boolean isAppLanguageMatchesExecutionLanguage() throws Exception {
        String loginButtonText = getElementText(loginButtonLocatorAlternate);
        Logger.logComment(String.format("Checking Application Language based on Login Submit Button text we found as: '%s'", loginButtonText));

        if (loginButtonText.equalsIgnoreCase(LocaleWeb.HomePage.loginButtonText)) {
            isAppLanguageMatchesExecutionLanguage.set(true);
        } else {
            isAppLanguageMatchesExecutionLanguage.set(false);
            Logger.logWarning(String.format("We determined based on Login Button that app language '%s' does NOT seem to match with Execution Language '%s'." +
                    "\nResults of this Execution would be flawed.", loginButtonText, LocaleBase.getLanguage()));
        }
        return isAppLanguageMatchesExecutionLanguage.get();
    }
}