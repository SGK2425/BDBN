package com.quantum.interfaces;

public interface ServiceChargeInquiryInterface {

    /**
     * Fetch Accounts eligible for Service Charge inquiry
     */
    void setupExecutionData() throws Exception;

    /**
     * Verify the content of Service Charge Inquiry - Step 1
     */
    void verifyContentOnServiceChargeInquiryStep1() throws Exception;

    /**
     * Verify the user is on Service Charge Inquiry Step X
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * Click on Primary button on Step X of Service Charge Inquiry
     */
    void clickPrimaryButtonOnStepX(int currentStep) throws Exception;

    /**
     * Enter Amount in Service Charge inquiry form
     */
    void enterAmountInServiceChargeInquiryForm(String amount) throws Exception;

    /**
     * Select Account in Service Charge inquiry form
     */
    void selectAccountInServiceChargeInquiryForm() throws Exception;

    /**
     * Select Date in Service Charge inquiry form
     */
    void selectDateInServiceChargeInquiryForm() throws Exception;

    /**
     * Verify cancel banner on Service charge inquiry page
     */
    void verifyCancelBannerServiceChargeInquiryStepX(int currentStep) throws Exception;

    /**
     * Click on Leave button on Service charge inquiry page
     */
    void clickOnLeaveButtonServiceChargeInquiryStepX(int currentStep) throws Exception;

    /**
     * Click on Stay button on Service charge inquiry page
     */
    void clickOnStayButtonServiceChargeInquiryStepX(int currentStep) throws Exception;

    /**
     * Click on Cancel CTA on Step X of Service Charge Inquiry flow
     */
    void clickOnCancelButtonServiceChargeInquiryStepX(int currentStep) throws Exception;

    /**
     * Verify the content of Service Charge Inquiry - Step 2
     */
    void verifyContentOnServiceChargeInquiryStep2() throws Exception;

    /**
     * Verify the inline and top notification errors on Service Charge Inquiry flow
     */
    void verifyErrorsOnServiceChargeInquiryStep1() throws Exception;

    /**
     * Verify Edit button functionality of Service Charge Inquiry
     */
    void verifyEditButtonFunctionalityServiceChargeInquiry() throws Exception;

    /**
     * Verify the content of Service Charge Inquiry - Step 3
     */
    void verifyContentOnServiceChargeInquiryStep3() throws Exception;
}
