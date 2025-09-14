package com.quantum.interfaces;

public interface RequestStatementCopyInterface {

    /**
     * Verify Credit Card Statement Takeover Opened
     * @param currentStep
     * @throws Exception
     */
    void verifyTakeoverOnStepX(int currentStep) throws Exception;

    /**
     * User Is On Credit Card Statement Takeover StepX
     *
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * User Click On Credit Card Statement Primary Button
     *
     * @throws Exception
     */
    void clickOnTakeoverPrimaryButton() throws Exception;

    /**
     * User Click On Credit Card Statement Exit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverExitButton() throws Exception;

    /**
     * User Click On Credit Card Statement Takeover Edit Button
     *
     * @throws Exception
     */
    void clickOnTakeoverEditButton() throws Exception;

    /**
     * Verify Credit Card Statement Confirm Cancellation Components
     *
     * @throws Exception
     */
    void verifyConfirmCancellationComponents() throws Exception;

    /**
     * User Click on Credit Card Statement Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    void clickOnTakeoverStayButton() throws Exception;

    /**
     * User Click On Credit Card Statement Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton() throws Exception;

    /**
     * Verify Credit Card Statement Takeover Opened or Closed
     *
     * @throws Exception
     * @param checkForOpen
     */
    void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception;

    /**
     * User Select Home Address Option as "True/False" and Individual Statement Option as "True/False"
     * with "X" Number of Individual Statement(s)
     * @param isHomeAddress
     * @param isIndividual
     * @param noOfStatements
     * @throws Exception
     */
    void initiateRequestStatementCopy(boolean isHomeAddress, boolean isIndividual, int noOfStatements) throws Exception;

    /**
     * User Enters Valid Data to Credit Card Statement Form
     * @throws Exception
     */
    void enterValidDataToForm() throws Exception;

    /**
     * Verify Credit Card Statement Details Based on Data Provided by User
     * @throws Exception
     */
    void verifyCreditCardStatementDetails() throws Exception;

    /**
     * Verify Credit Card Statement Confirmation Details
     * @throws Exception
     */
    void verifyConfirmationDetails() throws Exception;

    /**
     * Verify Credit Card Statement Format Field Validation
     * @throws Exception
     */
    void verifyFieldsValidation(
            String[] streetNumberVerificationData,
            String[] streetNameVerificationData,
            String[] apartmentNumberVerificationData,
            String[] cityVerificationData,
            int[] provinceVerificationData,
            String[] postalCodeVerificationData
    ) throws Exception;

    /**
     * Verify Credit Card Statement Form Data Still Persists
     * @throws Exception
     */
    void verifyFormDataStillPersists() throws Exception;

    /**
     * User Delete X number of Individual Statement(s)
     * @param individualStatementCount
     * @throws Exception
     */
    void userDeleteXNumberOfIndividualStatement(int individualStatementCount) throws Exception;

    /**
     * User Add X number of Individual Statement(s)
     * @param individualStatementCount
     * @throws Exception
     */
    void userAddXNumberOfIndividualStatement(int individualStatementCount) throws Exception;

    /**
     * User Edit Number X Individual Statement
     * @param index
     * @throws Exception
     */
    void userEditNumberXIndividualStatement(int index) throws Exception;

    /**
     * Verify Credit Card Statement Form Components
     * @throws Exception
     */
    void verifyFormComponents() throws Exception;

    /**
     * Verify Credit Card Statement Form Components
     * @throws Exception
     */
    void verifyInitialView() throws Exception;
}