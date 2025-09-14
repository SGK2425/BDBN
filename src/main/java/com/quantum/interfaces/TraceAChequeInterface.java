package com.quantum.interfaces;

public interface TraceAChequeInterface {

    /**
     * Fetch Accounts eligible for TraceACheque after the BOS API call is verified and authenticated.
     */
    void setupExecutionDataForTraceACheque() throws Exception;

    /**
     * Verify the content of Trace a cheque - Step 1
     */
    void verifyContentOnTraceAChequeStep1() throws Exception;

    /**
     * Verify User is on Step X of Trace a Cheque flow
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * Click on Primary button of Trace a Cheque flow
     */
    void clickPrimaryButtonOnStepX(int currentStep) throws Exception;

    /**
     * Verify Cancel Banner content for Trace a Cheque flow
     */
    void verifyCancelBannerTraceAChequeStepX(int currentStep) throws Exception;

    /**
     * Click on Leave button on the Cancel banner of Trace a Cheque flow
     */
    void clickOnLeaveButtonTraceAChequeStepX(int currentStep) throws Exception;

    /**
     * Click on Stay button on the Cancel banner of Trace a Cheque flow
     */
    void clickOnStayButtonTraceAChequeStepX(int currentStep) throws Exception;

    /**
     * Click on Cancel button of Trace a Cheque flow
     */
    void clickOnCancelButtonTraceAChequeStepX(int currentStep) throws Exception;

    /**
     * Select Account from dropdown in Trace a Cheque Step 1
     */
    void selectAccountInTraceAChequeForm() throws Exception;

    /**
     * Enter Amount in Trace a Cheque Step 1
     */
    void enterAmountInTraceAChequeStep1(String amount) throws Exception;

    /**
     * Select Date cheque debited from account in Trace a Cheque Step 1
     */
    void selectDateInTraceAChequeForm() throws Exception;

    /**
     * Enter Cheque Number in Trace a Cheque Step 1
     */
    void enterChequeNumberInTraceAChequeStep1(String chequeNum) throws Exception;

    /**
     * Verify error scenarios in Trace a Cheque Step 1
     */
    void verifyErrorsOnTraceAChequeStep1() throws Exception;

    /**
     * Verify the Content on Trace a Cheque Step 2
     */
    void verifyContentOnTraceAChequeStep2() throws Exception;

    /**
     * Click on Edit button on Trace a Cheque Step 2
     */
    void clickOnEditBtnOnTraceAChequeStep2() throws Exception;

    /**
     * Verify Content on Trace a Cheque Step 3
     */
    void verifyContentOnTraceAChequeStep3() throws Exception;
}