/**
 * Login olb methods to be defined in here. Created by Roland Castelino - 9th March 2020
 */
package com.quantum.steps.ui.login;

import com.quantum.locale.LocaleBase.languageOptions;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;

public class LoginOLB extends LoginBase {

    // ************************** OLB locators ************************************************
    public static String challengeQuestionContinueBtnID = "btnContinue";
    public static String challengeQuestionID = "signInSecurityQuestion";
    private static String continueBtnID = "btnBankCardContinue";
    private static String cardNumberID = "siBankCard";
    private static String passwordID = "regSignInPassword";
    private static String continueBtnXpath = "//*[text()='Continue']";

    // ****************************************************************************************

    @Override
    public void launchAndLoginWithCardType(String cardType) throws Exception {
        launchBMOApplication();
        loginCardHolderType(cardType);
        accountSummary.getProfileName();
    }

    @Override
    public void launchApplicationWithLangURL(String langValue) throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void loginCardHolder(String cardNumber, String password) throws Exception {
        Logger.logAction(String.format("Logging in user with card '%s' and password '%s'", cardNumber, password));
        enterLoginCredentials(cardNumber, password);
        waitForElementToLoadByLocator(continueBtnXpath, AutomationData.WAIT_TIME_60S);
        findElementAndClickByLoc(continueBtnXpath);
        enterSecurityAnswer(AutomationData.SECURITY_ANSWER);
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    @Override
    public void enterSecurityAnswer(String securityAns) throws Exception {
        Logger.logAction(String.format("Entering Security Answer %s'", securityAns));
        //Check if Challenge Question Page is Appeared or Not
        try {
            waitForElementToLoadByID(challengeQuestionID, AutomationData.WAIT_TIME_10S);
            enterTextByID(challengeQuestionID, securityAns);
            findElementAndClickByID(challengeQuestionContinueBtnID);
        } catch (Exception ex) {
            Logger.logComment("Security Answer screen did not appear, so we assume it is NOT required, we are good to go");
        }
    }

    @Override
    public void waitForLoginScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void validateLoginScreenElements() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void enterLoginCredentials(String cardNumber, String password) throws Exception {
        enterTextByID(cardNumberID, cardNumber);
        enterTextByID(passwordID, password);
    }

    @Override
    public void clickLoginSubmitButton() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void clickForgotPasswordLink() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyForgotPasswordPage() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void clickDebitCardRegistrationLink() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyDebitCardRegistrationPage() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void clickCreditCardRegistrationLink() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyCreditCardRegistrationPage() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyErrorTextOnBlankCardNumber() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyErrorTextOnBlankPassword() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyErrorMessageInvalidLogin() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyErrorMessageAccountLocked() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyErrorMessageRSALocked() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void clickSignInAgain() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void trustTheDevice(Boolean trust) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void signOut() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void loginWithTempPassword(String card, String password, Boolean clearStorage) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void loginCardHolder(String cardNumber, String password, String newPassword) throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void enterNewPassword(String newPassword) throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void clickRememberMyCard() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyPopOverRememberCard() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void enterNickName(String name) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyNickNameLength() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyErrorMsgInvalidNickname() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void selectCardFromDropdownByCardNum(String cardNum) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void selectCardFromDropdownByNickname(String nickname) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyCardFromDropdownByCardNum(String cardNum) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyCardFromDropdownByNickname(String nickname) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void selectSignInWithDifferentCardFromDropdown() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void forgetTheCard(String cardNum) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void forgetAllCards() throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void clickNoAndVerifyCardIsNotRemoved(String cardNum) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void loginWithRememberedCard(String cardNum, String password) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void verifyDuplicateCardIsNotRemembered(String cardNum) throws Exception {
        throw new Exception("Not yet implemented for OLB!!!");
    }

    @Override
    public void UnCheckRememberMyCard() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void clickBindDeviceContinue() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void toggleLanguage() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public boolean isLoginScreenEnglish() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void verifyCardNumberFieldCharCount(int count) throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void verifyPasswordFieldCharCount(int count) throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void verifyOnlineBankingForBusinessTile() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void clickOnContinueForOnlineBankingForBusiness() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void verifyOnlineBankingForBusinessLoginPage(String tokenPrefix, String token) throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void verifyAppLanguageIsSetToEnglish() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void verifyAppLanguageIsSetToFrench() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void setAppLanguage(languageOptions language) throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }


    @Override
    public void dismissSuccessBanner() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }

    @Override
    public void verifyYourSecurityMessage() throws Exception {
        throw new Exception("Not yet implemented for OLB !!!");
    }
}
