package com.quantum.steps.ui.emt.requestMoney.form;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

@QAFTestStepProvider

public class RequestMoneyFormSteps extends PageObject_Base {

    /**
     * Selects the Request Money from e transfer menu and wait for the Form to load
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Request Money from eTransfer Menu and wait for Contacts to load")
    public void navigateToRequestMoney() throws Exception {
        Logger.logAction("Navigate To Request Money");
        requestMoneyForm.navigateToRequestMoneyContacts();
    }

    /**
     * Wait until the requestMoney contact is shown , else will throw exception
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Wait for Contacts Screen to Load within Request Money flow")
    public void waitForRequestMoneyContactScreenToLoad() throws Exception {
        Logger.logAction("Wait for Contacts Screen to load after selecting or navigating back to Request Money");
        requestMoneyForm.waitForRequestMoneyContactScreenToLoad();
    }

    /**
     * Wait until the requestMoney contact is shown , else will throw exception
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Wait for Request money form to Load")
    public void waitForRequestMoneyFormToLoad() throws Exception {
        Logger.logAction("Wait for Contacts Screen to load after selecting or navigating back to Request Money");
        requestMoneyForm.waitForRequestMoneyForm();
    }

    /**
     * Click on Cancel Request Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Click on Cancel Request Button")
    public void clickOnCancelRequestButton() throws Exception {
        Logger.logAction("Click on Cancel Request Button");
        requestMoneyForm.clickCancelRequestButton();
    }

    /**
     * VerifyRequest Money Form with empty fields
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Request Money form with Empty Fields")
    public void verifyRequestMoneyFormEmptyField() throws Exception {
        Logger.logAction("Verify for RequestMoney Form elements to be available in the screen from Request Money form with Empty Fields");
        requestMoneyForm.verifyRequestMoneyFormEmptyField();
    }

    /**
     * VerifyRequest Money Form with all field values
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Request Money form with All Field Values")
    public void verifyRequestMoneyFormAllFieldValues() throws Exception {
        Logger.logAction("Verify for RequestMoney Form elements to be available in the screen from Request Money form with ALL Field Values");
        requestMoneyForm.verifyRequestMoneyFormAllFieldValues();
    }

    /**
     * Wait for Request Money Form to load
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Wait for Request Money form to load")
    public void waitForRequestMoneyForm() throws Exception {
        Logger.logAction("Wait for RequestMoney Form elements to be available in the screen from Request Money form");
        requestMoneyForm.waitForRequestMoneyForm();
    }

    /**
     * navigates back to requestMoneyForm to e-Transfer screen by clicking 'Yes'
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Navigate back from Request Money form but select Yes in Action Sheet of contacts list screen")
    public void selectYesButton() throws Exception {
        requestMoneyForm.selectYesButton();
    }

    /**
     * will remain in same contact screen page by selecting 'No'
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Navigate back from Request Money form but select NO in Action Sheet of contacts list screen")
    public void selectNoButton() throws Exception {
        requestMoneyForm.selectNoButton();
    }

    /**
     * select Back Button on Request Money Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Back Button on Request Money Form")
    public void navigateBackToContactScreen() throws Exception {
        Logger.logAction("Navigate back to contact screen in Request Money form");
        requestMoneyForm.navigateBackToContactScreen();
    }

    /**
     * select Continue Button on Request Money Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Continue Button on Request Money Form")
    public void navigateToVerificationScreen() throws Exception {
        Logger.logAction("Navigate to verification screen in Request Money form");
        requestMoneyForm.navigateToVerificationScreen();
    }

    /**
     * To enter the Amount for Request Money
     *
     * @param amount - String rmMessage enter Amount
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter amount \"(.+)\" in Request Money form")
    public void enterRequestMoneyAmount(String amount) throws Exception {
        Logger.logAction("Entering Request Money Amount in Request Money Form");
        requestMoneyForm.enterRequestMoneyAmount(amount);
    }

    /**
     * To enter the Message for Request Money
     *
     * @param message - String rmMessage enter Message
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter message \"(.+)\" in Request Money form")
    public void enterMessageByText(String message) throws Exception {
        Logger.logComment("Navigate back to Request Money Message Field and enter Message");
        requestMoneyForm.enterMessage(message);
        moneyRequest.setMessage(message);
    }

    /**
     * To enter the Message for Request Money with random string
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Enter message in Request Money form with Random String")
    public void enterRequestMoneyMessageRandom() throws Exception {
        Logger.logAction("Navigate back to Request Money Message Field and enter Message");
        String messageText = generateText(400);
        enterMessageByText(messageText);
    }

    /**
     * To verify amount In Line Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Amount field inline error")
    public void verifyAmountInLineError() throws Exception {
        Logger.logAction("Verifying Amount Field In Line Error in Request Money Form");
        requestMoneyForm.verifyAmountInLineError();
    }

    /**
     * To verify account In Line Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Account field inline error")
    public void verifyAccountInLineError() throws Exception {
        Logger.logAction("Verifying Account Field In Line Error in Request Money Form");
        requestMoneyForm.verifyAccountInLineError();
    }

    /**
     * To verify amount In Line Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify In-Line error for Max Amount entered")
    public void verifyMaxAmountInLineError() throws Exception {
        Logger.logAction("Verifying Amount Field In Line Error for amount greater than 3000 in Request Money Form");
        requestMoneyForm.verifyMaxAmountInLineError();
    }

    /**
     * To verify amount and account In Line Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Amount and Account Empty In-Line error")
    public void verifyAmountAndAccountEmptyInlineError() throws Exception {
        Logger.logAction("Verifying Amount and Account In Line Error in Request Money Form");
        requestMoneyForm.verifyAmountAndAccountEmptyInlineError();
    }

    /**
     * To verify amount and account In Line Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Amount Max limit and Account Empty In-Line error")
    public void verifyAmountMaxAndAccountEmptyInlineError() throws Exception {
        Logger.logAction("Verifying Amount Max and Account In Line Error in Request Money Form");
        requestMoneyForm.verifyAmountMaxAndAccountEmptyInlineError();
    }

    /**
     * Select Deposit into Account on Request Money Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Deposit into Account index \"(.+)\" on Request Money Form")
    public void selectDepositIntoAccountOnRequestMoneyForm(int index) throws Exception {
        Logger.logAction("Select Deposit into Account on Request Money Form");
        requestMoneyForm.selectDepositIntoAccountOnRequestMoneyForm(index);
    }

    /**
     * To verify amount and account In Line Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Amount Max limit In-Line error")
    public void verifyAmountMaxInlineError() throws Exception {
        Logger.logAction("Verifying Amount Max In Line Error in Request Money Form");
        requestMoneyForm.verifyMaxAmountInLineError();
    }

    /**
     * To verify amount and account In Line Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Reset Money Request Object")
    public void resetMoneyRequestObject() throws Exception {
        moneyRequest.resetAll();
    }

    /**
     * Verify contact card on Request money form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify contact card on Request money form")
    public void verifyContactCardOnRequestMoneyForm() throws Exception {
        Logger.logAction("Verify contact card on Request money form");
        requestMoneyForm.verifyContactCardOnMoneyRequestForm();
    }

}