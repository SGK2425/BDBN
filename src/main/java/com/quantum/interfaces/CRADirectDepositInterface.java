package com.quantum.interfaces;

public interface CRADirectDepositInterface {
    /**
     * Click CRA Direct Deposit link
     * @throws Exception
     */
    void clickCRADirectDepositLink() throws Exception;

    /**
     * Verify CRADirectDepositLink on Manage Your Debit Card
     * @throws Exception
     */
    void verifyCRADirectDepositLink() throws Exception;

    /**
     * Click on Primary button
     * @throws Exception
     */
    void clickPrimaryButton() throws Exception;

    /**
     * Click on Exit button takeover
     * @throws Exception
     */
    void clickExitButton() throws Exception;

    /**
     * Click on Edit button takeover
     * @throws Exception
     */
    void clickEditButton() throws Exception;

    /**
     * Click on Stay button
     * @throws Exception
     */
    void clickOnTakeoverStayButton() throws Exception;

    /**
     * Click on Leave button
     * @throws Exception
     */
    void clickOnTakeoverLeaveButton() throws Exception;

    /**
     * Verify User is on Takeover by step number
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception;

    /**
     * Verify Takeover Header for Enter details
     * @throws Exception
     */
    void verifyEnterDetailsTakeoverHeaderTitle() throws Exception;

    /**
     * Verify Enter Details content
     * @throws Exception
     */
    void verifyEnterDetailsContent() throws Exception;

    /**
     * Select Account From dropdown
     * @throws Exception
     */
    void selectAccountFromDropdown() throws Exception;

    /**
     * Select Account from dropdown by value
     * @param account
     * @throws Exception
     */
    void selectAccountFromDropdownByValue(String account) throws Exception;

    /**
     * Verify Account is selected from dropdown
     * @throws Exception
     */
    void verifyAccountIsSelectedFromDropdown() throws Exception;

    /**
     * Enter SIN Number
     * @param sinNumber
     * @throws Exception
     */
    void enterSINNumber(String sinNumber) throws Exception;

    /**
     * Clear SIN Number
     * @param
     * @throws Exception
     */
    void clearSINNumber() throws Exception;

    /**
     * Verify SIN Number
     * @param sinNumber
     * @throws Exception
     */
    void verifySINNumber(String sinNumber) throws Exception;

    /**
     * Verify SIN Number is masked
     * @throws Exception
     */
    void verifySINNumberIsMasked() throws Exception;

    /**
     * Verify SIN Number is Visible
     * @throws Exception
     */
    void verifySINNumberIsUnMasked() throws Exception;

    /**
     * Verify Copy for Heads up
     * @throws Exception
     */
    void verifyHeadsUpContent() throws Exception;

    void verifyErrorNoAccountSelected() throws Exception;

    /**
     * Verify Error when no sin is entered
     * @throws Exception
     */
    void verifyErrorWhenNoSINIsEntered() throws Exception;

    /**
     * Verify Error for invalid SIN
     * @throws Exception
     */
    void verifyErrorForInvalidSIN() throws Exception;

    /**
     * Verify Error for SIN starts with 0
     * @throws Exception
     */
    void verifyErrorWhenSINStartsWithZero() throws Exception;

    /**
     * Verify Error when SIN format is incorrect
     * @throws Exception
     */
    void verifyErrorIncorrectSINFormat() throws Exception;

    /**
     * Verify Review page header
     * @throws Exception
     */
    void verifyReviewHeader() throws Exception;

    /**
     * Verify Review body and content
     * @throws Exception
     */
    void verifyReviewBodyAndContent() throws Exception;

    /**
     * Verify Account Number on Review Page
     * @throws Exception
     */
    void verifyAccountNumberOnReviewPage() throws Exception;

    /**
     * Verify SIN Number value
     * @param sinNumber
     * @throws Exception
     */
    void verifySINNumberOnReviewPage(String sinNumber) throws Exception;

    /**
     * UnMask SIN and verify
     * @param sin
     * @throws Exception
     */
    void unMaskSINNumber(String sin) throws Exception;

    /**
     * Mask SIN and verify
     * @throws Exception
     */
    void maskSINNumber() throws Exception;

    /**
     * Verify Terms and condition link
     * @throws Exception
     */
    void verifyTermsAndConditionLink() throws Exception;

    /**
     * Verify Confirmation Header
     * @throws Exception
     */
    void verifyConfirmationHeader() throws Exception;

    /**
     * Verify Confirmation Body and content
     * @throws Exception
     */
    void verifyConfirmationBodyAndContent() throws Exception;

    /**
     * Verify Confirmation Body and Image Icons
     * @throws Exception
     */
    void verifyConfirmationBodyAndImageIcons() throws Exception;

    /**
     * UnMask and verify Review SIN
     * @param sin
     * @throws Exception
     */
    void unMaskAndVerifyReviewSIN(String sin) throws Exception;

    /**
     * Mask and verify Review SIN
     * @throws Exception
     */
    void maskAndVerifyReviewSIN() throws Exception;

    /**
     * Click terms and conditions link
     * @throws Exception
     */
    void clickTermsConditionsCRA() throws Exception;

    /**
     * Verify Terms and conditions on new tab
     * @throws Exception
     */
    void verifyTermsConditionsNavigationCRA() throws Exception;

    /**
     * Verify Navigate to InfoSource on new tab
     * @throws Exception
     */
    void clickInfoSourceLink() throws Exception;

    /**
     * Verify  InfoSource CRA External link is closed
     * @throws Exception
     */
    void verifyInfoSourceExternalLinkClosed() throws Exception;

    /**
     * Verify Naviagte back to Terms and conditions and close
     * @throws Exception
     */
    void closeTermsConditions() throws Exception;

    /**
     * Click Content on T & C and verify
     * @throws Exception
     */
    void verifyContentTermsCRA() throws Exception;

}
