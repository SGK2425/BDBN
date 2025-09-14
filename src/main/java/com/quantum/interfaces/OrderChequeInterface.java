package com.quantum.interfaces;

public interface OrderChequeInterface {


    /**
     * User Click on Order Cheque card under Account Services
     *
     * @throws Exception
     */
    void userValidateAndClickOnOrderCheque() throws Exception;

    /**
     * validate Order Cheque Page header
     *
     * @throws Exception
     */
    void validateOrderChequePageHeader() throws Exception;

    /**
     * validate Order Cheque Page body
     *
     * @throws Exception
     */
    void validateOrderChequePageBody(boolean needToRemoveAdditional) throws Exception;

    /**
     * setup data for Execution. Make all necessary calls to have data handy when execution is started
     *
     * @throws Exception
     */
    void setupExecutionData() throws Exception;

    /**
     * user click on Order cheque Cancel button
     *
     * @throws Exception
     */
    void clickOnCancelButton() throws Exception;

    /**
     * check if banner is not present
     *
     * @throws Exception
     */
    void verifyBannerIsNotPresent() throws Exception;

    /**
     * user click on Order cheque AddAdditionalName button
     *
     * @throws Exception
     */
    void clickOnAddAdditionalNameButton() throws Exception;

    /**
     * user click on Order cheque Continue button
     *
     * @throws Exception
     */
    void clickOnContinueButton() throws Exception;

    /**
     * check inline Errors
     *
     * @throws Exception
     */
    void verifyInlineErrorsOrderCheque() throws Exception;

    /**
     * verify Banner Functionality
     *
     * @throws Exception
     */
    void verifyBannerFunctionality() throws Exception;

    /**
     * enter data for Order Cheque
     *
     * @throws Exception
     */
    void userEnterDataOnOrderChequePage() throws Exception;

    /**
     * Check Verify Page header
     *
     * @throws Exception
     */
    void userVerifyOrderChequeVerifyPageHeader() throws Exception;

    /**
     * user click on checking account
     *
     * @throws Exception
     */
    void clickOnCheckingAccount() throws Exception;

    /**
     * user click on Edit button
     *
     * @throws Exception
     */
    void userClickOnEditButtonVerifyPage() throws Exception;

    /**
     * validate Data entered before
     *
     * @throws Exception
     */
    void validateDataEntered() throws Exception;

    /**
     * Check Verify Page Body
     *
     * @throws Exception
     */
    void validateVerifyPageBody() throws Exception;

    /**
     * user click on Continue  button Verify page
     *
     * @throws Exception
     */
    void userClickOnContinueButtonVerifyPage() throws Exception;

    /**
     * Check Henderson Page url
     *
     * @throws Exception
     */
    void verifyHendersonPage() throws Exception;

    /**
     * User click on Information Link
     *
     * @throws Exception
     */
    void clickOnYourInformationLink() throws Exception;

    /**
     * Check Your Information Page url
     *
     * @throws Exception
     */
    void verifyYourInformationPage() throws Exception;

    /**
     * User click on Cancel Button on Verify PAge
     *
     * @throws Exception
     */
    void userClickOnCancelButtonOnVerifyPage() throws Exception;

    /**
     * validate yellow banner for order cheque
     *
     * @throws Exception
     */
    void verifyYellowBannerIsPresent() throws Exception;

    /**
     * validate blue banner for order cheque
     *
     * @throws Exception
     */
    void verifyBlueBannerIsPresent() throws Exception;

    /**
     * verify Info hyperlink page
     *
     * @throws Exception
     */
    void verifyYourInformationHyperlink() throws Exception;

    /**
     * verify abd Click Order Cheque card Bank Services
     *
     * @throws Exception
     */
    void verifyAndClickOrderChequeCardBankServices() throws Exception;

}
