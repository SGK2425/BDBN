package com.quantum.interfaces;

public interface RequestMoneyFormInterface {

    /**
     * Navigate to Request Money Contacts list via Home screen
     *
     * @throws Exception
     */
    void navigateToRequestMoneyContacts() throws Exception;

    /**
     * Wait until the requestMoney contact is shown , else will throw exception
     *
     * @throws Exception
     */
    void waitForRequestMoneyContactScreenToLoad() throws Exception;

    /**
     * VerifyRequest Money Form with empty fields
     *
     * @throws Exception
     */
    void verifyRequestMoneyFormEmptyField() throws Exception;

    /**
     * VerifyRequest Money Form with all field values
     *
     * @throws Exception
     */
    void verifyRequestMoneyFormAllFieldValues() throws Exception;

    /**
     * Wait for Request Money Form to load
     *
     * @throws Exception
     */
    void waitForRequestMoneyForm() throws Exception;

    /**
     * navigates back to requestMoneyForm to e-Transfer screen by clicking 'Yes'
     *
     * @throws Exception
     */
    void selectYesButton() throws Exception;

    /**
     * will remain in same contact screen page by selecting 'No'
     *
     * @throws Exception
     */
    void selectNoButton() throws Exception;

    /**
     * select Back Button on Request Money Form
     *
     * @throws Exception
     */
    void navigateBackToContactScreen() throws Exception;

    /**
     * select Continue Button on Request Money Form
     *
     * @throws Exception
     */
    void navigateToVerificationScreen() throws Exception;

    /**
     * To enter the Amount for Request Money
     *
     * @param amount - String rmMessage enter Amount
     * @throws Exception
     */
    void enterRequestMoneyAmount(String amount) throws Exception;

    /**
     * Enter message on request money form
     *
     * @param message
     * @throws Exception
     */
    void enterMessage(String message) throws Exception;

    /**
     * To verify amount In Line Error
     *
     * @throws Exception
     */
    void verifyAmountInLineError() throws Exception;

    /**
     * To verify account In Line Error
     *
     * @throws Exception
     */
    void verifyAccountInLineError() throws Exception;

    /**
     * To verify amount In Line Error
     *
     * @throws Exception
     */
    void verifyMaxAmountInLineError() throws Exception;

    /**
     * To verify amount and account In Line Error
     *
     * @throws Exception
     */
    void verifyAmountAndAccountEmptyInlineError() throws Exception;

    /**
     * To verify amount and account In Line Error
     *
     * @throws Exception
     */
    void verifyAmountMaxAndAccountEmptyInlineError() throws Exception;

    /**
     * Select Deposit Into Account based on passed index
     *
     * @param accountIndex
     * @throws Exception
     */
    void selectDepositIntoAccountOnRequestMoneyForm(int accountIndex) throws Exception;

    /**
     * Click on Cancel Request Button
     *
     * @throws Exception
     */
    void clickCancelRequestButton() throws Exception;

    /**
     * Verify Contact Card on the Money Request Form
     * @throws Exception
     */
    void verifyContactCardOnMoneyRequestForm() throws Exception;
}
