package com.quantum.interfaces.salesOffers;
public interface PAPLPApplicationFormInterface {
    /**
     * To click on ApplyNow Button in banner
     * @throws Exception
     */
    void clickPAPLPBannerAcceptNowButton() throws Exception;

    /**
     * To click on Continue Button on Landing Page
     * @throws Exception
     */
    void clickOnContinueButtonOnLandingPage() throws Exception;

    /**
     * To click on CheckBox Button on T/C Page
     * @throws Exception
     */
    void clickOnCheckboxOnTCPage() throws Exception;

    /**
     * To click on Continue Button on T/C Page
     * @throws Exception
     */
    void clickOnContinueButtonOnTCPage() throws Exception;

    /**
     * To click on Address Picker on Review Page
     * @throws Exception
     */
    void clickOnAddressDatePicker() throws Exception;

    /**
     * To click on Work Phone Number on Review Page
     * @throws Exception
     */
    void clickOnWorkPhoneNumber() throws Exception;

    /**
     * To click on Loan Purpose dropdown on Review Page
     * @throws Exception
     */
    void clickOnLoanPurposeDropdown() throws Exception;

    /**
     * To click on No Radio button on Review Page
     * @throws Exception
     */
    void selectNoRadioButton() throws Exception;

    /**
     * To click on Submit Button on Review Page
     * @throws Exception
     */
    void clickSubmitButton() throws Exception;

    /**
     * To verify if Confirmation Screen is displayed
     * @throws Exception
     */
    void verifyConfirmationScreen() throws Exception;

}
