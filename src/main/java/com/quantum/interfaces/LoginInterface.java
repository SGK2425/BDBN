//Created by Roland Castelino - 9th March 2020
package com.quantum.interfaces;

import com.quantum.locale.LocaleBase.languageOptions;

import java.util.Map;

public interface LoginInterface {

    /**
     * Get Test Card details for login
     *
     * @param cardType - card type Credit / Debit
     * @return - Test Card details including card number and password
     * @throws Exception
     */
    Map<String, String> getTestCardLoginDetails(String cardType) throws Exception;

    /**
     * Set Card number used for login
     *
     * @param cardNumber card number for login
     * @throws Exception
     */
    void setLoginCardNumber(String cardNumber) throws Exception;

    /**
     * Get Card number used for login
     *
     * @return card number for login
     * @throws Exception
     */
    String getLoginCardNumber() throws Exception;

    /**
     * Set Card type used for login
     *
     * @param cardType card type for login
     * @throws Exception
     */
    void setLoginCardType(String cardType) throws Exception;

    /**
     * Get Card type used for login
     *
     * @return card type for login
     * @throws Exception
     */
    String getLoginCardType() throws Exception;

    /**
     * Set Account type
     *
     * @param accountType Visa / MasterCard etc
     * @throws Exception
     */
    void setAccountType(String accountType) throws Exception;

    /**
     * Get Account type
     *
     * @return account type - Visa / MasterCard etc
     * @throws Exception
     */
    String getAccountType() throws Exception;

    /**
     * Launch application and Login with card type
     *
     * @param cardType DebitCard, CreditCard etc
     * @throws Exception
     */
    void launchAndLoginWithCardType(String cardType) throws Exception;

    /**
     * Launch application with lang parameter value
     * @param langValue - language parameter value
     * @throws Exception
     */
    void launchApplicationWithLangURL(String langValue) throws Exception;

    /**
     * Login with Card type
     *
     * @param cardType DebitCard, CreditCard etc
     * @throws Exception
     */
    void loginCardHolderType(String cardType) throws Exception;

    /**
     * Method loginCardHolderType overloaded
     * Login with Card type
     *
     * @param cardType DebitCard, CreditCard tempPassword newPassword etc
     * @throws Exception
     */
    void loginCardHolderType(String cardType, String tempPassword, String newPassword) throws Exception;


    /**
     * Login with Card provided in Login Datasheet.
     * If debitCard - use debit card
     * If creditCard - use credit card
     * If both debitCard and creditCard - use debit card
     *
     * @throws Exception
     */
    void loginCustomerWithCardFromDataSheet() throws Exception;

    /**
     * Login with card number and password
     *
     * @param cardNumber card number
     * @param password   password
     * @throws Exception
     */
    void loginCardHolder(String cardNumber, String password) throws Exception;

    /**
     * loginCardHolder overloaded
     * Login with card number and password
     *
     * @param cardNumber card number
     * @param password   password
     * @throws Exception
     */
    void loginCardHolder(String cardNumber, String password, String newPassword) throws Exception;

    /**
     * setup a new password after login with temp password
     *
     * @param newPassword
     * @throws Exception
     */
    void enterNewPassword(String newPassword) throws Exception;

    /**
     * Login with card type and an auto deposit condition.
     *
     * @param cardType  type of card to be used for login
     * @param condition auto deposit condition
     * @throws Exception
     */
    void loginCardTypeWithCondition(String cardType, String condition) throws Exception;

    /**
     * To Get the card number from AutomationData class based on card type and Auto Deposit condition
     *
     * @param cardType  - type of Debit card
     * @param condition - AD condition
     * @return String card number that satisfies AD condition
     * @throws Exception
     */
    String getCardNumber(String cardType, String condition) throws Exception;

    /**
     * Enter Security Answer if screen available,
     *
     * @param securityAns - answer to trust device
     * @throws Exception
     */
    void enterSecurityAnswer(String securityAns) throws Exception;

    /**
     * Wait for Login screen to load
     *
     * @throws Exception
     */
    void waitForLoginScreenToLoad() throws Exception;

    /**
     * Validate login screen elements
     *
     * @throws Exception
     */
    void validateLoginScreenElements() throws Exception;

    /**
     * Enter Login Details (card / password) in login home screen
     *
     * @param cardNumber - card number
     * @param password   - password
     * @throws Exception
     */
    void enterLoginCredentials(String cardNumber, String password) throws Exception;

    /**
     * Click submit button on login home screen
     *
     * @throws Exception
     */
    void clickLoginSubmitButton() throws Exception;

    /**
     * Click Forgot password Link on login home screen
     *
     * @throws Exception
     */
    void clickForgotPasswordLink() throws Exception;

    /**
     * Verify Forgot password page is navigated
     *
     * @throws Exception
     */
    void verifyForgotPasswordPage() throws Exception;

    /**
     * Click Debit card registration on login home screen
     *
     * @throws Exception
     */
    void clickDebitCardRegistrationLink() throws Exception;

    /**
     * Verify Debit card registration page is navigated
     *
     * @throws Exception
     */
    void verifyDebitCardRegistrationPage() throws Exception;

    /**
     * Click Credit card registration on login home screen
     *
     * @throws Exception
     */
    void clickCreditCardRegistrationLink() throws Exception;

    /**
     * Verify Credit card registration page is navigated
     *
     * @throws Exception
     */
    void verifyCreditCardRegistrationPage() throws Exception;

    /**
     * Verify inline error text when card number is blank
     *
     * @throws Exception
     */
    void verifyErrorTextOnBlankCardNumber() throws Exception;

    /**
     * Verify inline error text when password is blank
     *
     * @throws Exception
     */
    void verifyErrorTextOnBlankPassword() throws Exception;

    /**
     * Verify error message for invalid login
     *
     * @throws Exception
     */
    void verifyErrorMessageInvalidLogin() throws Exception;

    /**
     * Verify error message for Account Locked
     *
     * @throws Exception
     */
    void verifyErrorMessageAccountLocked() throws Exception;

    /**
     * Verify error message for RSA Locked
     *
     * @throws Exception
     */
    void verifyErrorMessageRSALocked() throws Exception;

    /**
     * Click Sign In Again
     *
     * @throws Exception
     */
    void clickSignInAgain() throws Exception;

    /**
     * Click Trust/UnTrust the device
     *
     * @param trust - trust/untrust
     * @throws Exception
     */
    void trustTheDevice(Boolean trust) throws Exception;

    /**
     * Click Sign Out
     *
     * @throws Exception
     */
    void signOut() throws Exception;

    /** Login with temp password
     * @throws Exception
     *
     */
    void loginWithTempPassword(String card, String password, Boolean clearStorage) throws Exception;

    /**
     * Remember my card checkbox
     * @throws Exception
     *
     */
     void clickRememberMyCard() throws Exception;

    /**
     * Verify Tool tip on Remember my card
     * @throws Exception
     *
     */
    void verifyPopOverRememberCard() throws Exception;

    /**
     * Enter nickname
     * @params String nickname
     * @throws Exception
     *
     */
    void enterNickName(String name) throws Exception;

    /**
     * Verify Nickname field length
     * @throws Exception
     *
     */
    void verifyNickNameLength() throws Exception;

    /**
     * Verify Error Msg Invalid Nickname
     * @throws Exception
     *
     */
    void verifyErrorMsgInvalidNickname() throws Exception;

    /**
     * select card from dropdown
     * @params String cardNum
     * @throws Exception
     *
     */
    void selectCardFromDropdownByCardNum(String cardNum) throws Exception;

    /**
     * select card from dropdown
     * @params String nickname
     * @throws Exception
     *
     */
    void selectCardFromDropdownByNickname(String nickname) throws Exception;

    /**
     * Verify Card from dropdown
     * @params String cardNum
     * @throws Exception
     *
     */
    void verifyCardFromDropdownByCardNum(String cardNum) throws Exception;

    /**
     * Verify Card from nickname
     * @params String cardNum
     * @throws Exception
     *
     */
    void verifyCardFromDropdownByNickname(String nickname) throws Exception;

    /**
     * Sign in with different card from dropdown
     */
    void selectSignInWithDifferentCardFromDropdown() throws Exception;

    /**
     *  Forget a specific card
     *  @params String cardNum
     */
    void forgetTheCard(String cardNum) throws Exception;

    /**
     * Forget all remembered cards
     * @throws Exception
     */
    void forgetAllCards() throws Exception;

    /**
     *  Verify Forget the card Text, Click No and verify Card is not removed
     *  @params String cardNum
     */
    void clickNoAndVerifyCardIsNotRemoved(String cardNum) throws Exception;

    /**
     *  Login with a remembered card from dropdown
     *  @params String cardNum, String password
     */
    void loginWithRememberedCard(String cardNum, String password) throws Exception;

    /**
     *  verify duplicate card is not remembered
     *  @params String cardNum
     */
    void verifyDuplicateCardIsNotRemembered(String cardNum) throws Exception;

    /**
     * uncheck Remember my card checkbox
     * @throws Exception
     *
     */
    void UnCheckRememberMyCard() throws Exception;

    /**
     *  Click continue button
     * @throws Exception
     */
    void clickBindDeviceContinue() throws Exception;

    /**
     *  Switch the language provided in execution parameters
     * @throws Exception
     */
    void toggleLanguage() throws Exception;

    /**
     * To check if Login screen is English or not
     * @return true if English, else false (hence French)
     * @throws Exception
     */
    boolean isLoginScreenEnglish() throws Exception;

    /**
     * Get Char count for Card number field
     * @param count
     * @throws Exception
     */
    void verifyCardNumberFieldCharCount(int count) throws Exception;

    /**
     * Get Password for Field char count
     * @param count
     * @throws Exception
     */
    void verifyPasswordFieldCharCount(int count) throws Exception;

    /**
     * Verify Online Banking For Business Tile on the Deeplink Landing page
     * @throws Exception
     */
    void verifyOnlineBankingForBusinessTile() throws Exception;

    /**
     * Click on Continue on Online Banking For Business Tile
     * @throws Exception
     */
    void clickOnContinueForOnlineBankingForBusiness() throws Exception;

    /**
     * Verify Online Banking For Business Login page and url
     * @param tokenPrefix
     * @param token
     * @throws Exception
     */
    void verifyOnlineBankingForBusinessLoginPage(String tokenPrefix, String token) throws Exception;

    /**
     * Verify if the application language is set to English
     * @throws Exception
     */
    void verifyAppLanguageIsSetToEnglish() throws Exception;

    /**
     * Verify if the application language is set to French
     * @throws Exception
     */
    void verifyAppLanguageIsSetToFrench() throws Exception;

    /**
     * Set the application language by toggling the language button
     * @throws Exception
     */
    void setAppLanguage(languageOptions language) throws Exception;

    /**
     * Verify Success banner on sign out
     * @throws Exception
     */
    void verifySuccessBannerOnSignOut() throws Exception;

    /**
     * Dismiss banner
     * @throws Exception
     */
    void dismissSuccessBanner() throws Exception;

    /**
     * Go back to Login Page when card get Locked
     *  @throws Exception
     */
    void goToLoginPageWhenCardLocked() throws Exception;
    /**
     * Verify Data to ignore OSFI prompt
     *  @throws Exception
     */
     boolean isIgnorePromptConfirm() throws Exception;

    /**
     * Verify Your Security Message.
     * Web - Should be shown
     * Mobile - Should NOT be shown
     * @throws Exception
     */
    void verifyYourSecurityMessage() throws Exception;

    /**
     * Verify the Error Messages and codes while passing the wrong password 4 times.
     * Web - Should be shown
     * Mobile - Should be shown
     * @throws Exception
     */
    void verifyFourAttemptsPassErrorBanner() throws Exception;
    /**
     * user login with RSA locked card.
     * Web - Should be shown
     * Mobile - Should be shown
     * @throws Exception
     */
    void loginWithoutVerification() throws Exception;
    /**
     * Verify the Error Messages and codes when user login with RSA locked card.
     * Web - Should be shown
     * Mobile - Should be shown
     * @throws Exception
     */
    void verifyRSALockedCardError() throws Exception;

    /**
     * Verify the Error Messages and codes when user login with OTP locked card.
     * Web - Should be shown
     * Mobile - Should be shown
     * @throws Exception
     */
    void verifyOTPLockedCardError() throws Exception;

    /**
     * Verify eye icon on the password tab
     * Web - Should be shown
     * Mobile - Should be shown
     * @throws Exception
     */
    void verifyEyeIconOnPasswordField() throws Exception;

    /**
     * To check if Application Language is same as Execution Language
     * @return true if app language same as execution language, else false
     * @throws Exception
     */
    boolean isAppLanguageMatchesExecutionLanguage() throws Exception;
}
