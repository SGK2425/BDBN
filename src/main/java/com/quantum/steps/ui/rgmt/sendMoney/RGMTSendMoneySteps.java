/**
 * RGMT Send Money steps to be used by feature files / scripts to be defined in here. Created by Aydin Mustafayev - 12th December 2022
 */
package com.quantum.steps.ui.rgmt.sendMoney;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.When;
import org.openqa.selenium.WebElement;

public class RGMTSendMoneySteps extends PageObject_Base {

    /**
     * Click on last added contact on Overview Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on last added contact on Overview Page$")
    public void clickOnLastAddedContactOnOverviewPage() throws Exception {
        rgmtSendMoney.clickOnLastAddedContact();
    }

    /**
     * Verify Global money transfer Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Global money transfer Page$")
    public void verifyGlobalMoneyTransferPage() throws Exception {
        rgmtSendMoney.verifyGMTPage();
    }

    /**
     * Click Got It button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click Got It button$")
    public void clickGotItButton() throws Exception {
        rgmtSendMoney.clickGotItButton();
    }

    /**
     * Verify Step 1 page in Transfer Money
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Step 1 page in Transfer Money$")
    public void verifyStep1PageInTransferMoney() throws Exception {
        rgmtSendMoney.verifyStep1Page();
    }

    /**
     * Click Continue Button in Transfer Money step
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click Continue Button in Transfer Money step$")
    public void clickContinueButtonInTransferMoneyStep() throws Exception {
        rgmtSendMoney.clickGotItButton();
    }

    /**
     * Verify From Account Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify From Account Inline Error$")
    public void verifyFromAccountInlineError() throws Exception {
        rgmtSendMoney.verifyFromAccountInlineError();
    }

    /**
     * Verify You send Inline Error in Forward FX Quote
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify You send Inline Error in Forward FX Quote$")
    public void verifyYouSendInlineErrorInForwardFXQuote() throws Exception {
        rgmtSendMoney.verifyYouSendInlineError();
    }

    /**
     * Click FX Quote button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click FX Quote button$")
    public void clickFXQuoteButton() throws Exception {
        rgmtSendMoney.clickFXQuoteButton();
    }

    /**
     * Verify They Receive Inline Error in Reverse FX Quote
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify They Receive Inline Error in Reverse FX Quote$")
    public void verifyTheyReceiveInlineErrorInReverseFXQuote() throws Exception {
        rgmtSendMoney.verifyTheyReceiveInlineError();
    }

    /**
     * Verify Reason for Sending Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Reason for Sending Inline Error$")
    public void verifyReasonForSendingInlineError() throws Exception {
        rgmtSendMoney.verifyReasonForSendingInlineError();
    }

    /**
     * Select "2" Account in DropDown
     * @param index - Account index
     * throws Exception
     */
    @QAFTestStep
    @When("^Select \"(.+)\" Account in DropDown$")
    public void select1Account(int index) throws Exception {
        rgmtSendMoney.selectAccountInDropDown(index);
    }

    /**
     * Select "1" Reason in DropDown
     * @param index - Account index
     * throws Exception
     */
    @QAFTestStep
    @When("^Select \"(.+)\" Reason in DropDown$")
    public void select1Reason(int index) throws Exception {
        rgmtSendMoney.selectReasonInDropDown(index);
    }

    /**
     * Select "1" Alert in DropDown
     * @param index - Alert index
     * throws Exception
     */
    @QAFTestStep
    @When("^Select \"(.+)\" Alert in DropDown$")
    public void select1Alert(int index) throws Exception {
        rgmtSendMoney.selectAlertInDropDown(index);
    }

    /**
     * Enter amount "0.1" in Forward FX Quote
     * @param amount - Sending Amount
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter amount \"(.+)\" in Forward FX Quote$")
    public void enterAmountInForwardFXQuote(String amount) throws Exception {
        rgmtSendMoney.enterAmount(amount);
    }

    /**
     * Enter amount "10" in Reverse FX Quote
     * @param amount - Receiving Amount
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter amount \"(.+)\" in Reverse FX Quote$")
    public void enterAmountInReverseFXQuote(String amount) throws Exception {
        rgmtSendMoney.enterAmount(amount);
    }

    /**
     * Verify min limit inline error in Forward FX Quote
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify min limit inline error in Forward FX Quote$")
    public void verifyMinLimitInlineErrorInForward() throws Exception {
        rgmtSendMoney.verifyMinLimitInlineErrorInForward();
    }

    /**
     * Verify min limit inline error in Reverse FX Quote
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify min limit inline error in Reverse FX Quote$")
    public void verifyMinLimitInlineErrorInReverse() throws Exception {
        rgmtSendMoney.verifyMinLimitInlineErrorInReverse();
    }

    /**
     * Verify max limit inline error in Forward FX Quote
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify max limit inline error in Forward FX Quote$")
    public void verifyMaxLimitInlineErrorInForward() throws Exception {
        rgmtSendMoney.verifyMaxLimitInlineErrorInForward();
    }

    /**
     * Verify max limit inline error in Reverse FX Quote
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify max limit inline error in Reverse FX Quote$")
    public void verifyMaxLimitInlineErrorInReverse() throws Exception {
        rgmtSendMoney.verifyMaxLimitInlineErrorInReverse();
    }

    /**
     * Click Exchange button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click Exchange button$")
    public void clickExchangeButton() throws Exception {
        rgmtSendMoney.clickExchangeButton();
    }
    /**
     * Verify Step 2 Page in Transfer Money
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Step 2 Page in Transfer Money$")
    public void verifyStep2PageInTransferMoney() throws Exception {
        rgmtSendMoney.verifyStep2Page();
    }

    /**
     * Verify Yellow Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Yellow Banner$")
    public void verifyYellowBanner() throws Exception {
        rgmtSendMoney.verifyYellowBanner();
    }

    /**
     * Verify how much they will receive money in foreign currency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify how much they will receive money in foreign currency$")
    public void verifyHowMuch() throws Exception {
        rgmtSendMoney.verifyHowMuch();
    }

    /**
     * Verify how much they need to send local currency
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify how much they need to send local currency$")
    public void verifyHowMuchReceive() throws Exception {
        rgmtSendMoney.verifyHowMuchTheyReceive();
    }

    /**
     * Verify Exchange rate
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Exchange rate$")
    public void verifyExchangeRate() throws Exception {
        rgmtSendMoney.verifyExchangeRate();
    }

    /**
     * Click back button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click back button In RGMT$")
    public void clickBackButtonInRGMT() throws Exception {
        rgmtSendMoney.clickBackButtonInRgmt();
    }

    /**
     * Click Confirm Transfer Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click Confirm Transfer Button$")
    public void clickConfirmTransferButton() throws Exception {
        rgmtSendMoney.clickGotItButton();
    }

    /**
     * Verify Step 3 Page in Transfer Money
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Step 3 Page in Transfer Money$")
    public void verifyStep3PageInTransferMoney() throws Exception {
        rgmtSendMoney.verifyStep3Page();
    }

    /**
     * Click Check Status Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click Check Status Button$")
    public void clickCheckStatusButton() throws Exception {
        rgmtSendMoney.clickCheckStatus();
    }

    /**
     * Search and Click last added contact name on RGMT history page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Search and Click last added contact name on RGMT history page$")
    public void searchAndVerifyDetailsPageForCreatedTransaction() throws Exception {
        rgmtSendMoney.searchAndClickLastContact();
    }

    /**
     * Verify Transfer Details Page on Money transfer history
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Transfer Details Page on Money transfer history$")
    public void verifyTransferDetailsPageOnMoneyTransferHistory() throws Exception {
        rgmtSendMoney.verifyTransferDetailsPage();
    }

    /**
     * Click Money transfer history link
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click Money transfer history link$")
    public void clickMoneyTransferHistoryLink() throws Exception {
        rgmtSendMoney.clickLink();
    }

    /**
     * Enter Sender Information in Transfer Screen
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Sender Information in Transfer Screen$")
    public void enterSenderInfoInTransferPage() throws Exception {
        rgmtSendMoney.enterSenderInfoInTransferScreen();
    }

    /**
     * Verify Transaction Fees Amount for BMO Harris Account in Step 1 Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Transaction Fees Amount for BMO Harris Account in Step 1 Page$")
    public void verifyTransactionFeesStep1PageInTransferMoney() throws Exception {
        rgmtSendMoney.verifyStep1PageWithOutTransactionFees();
    }

    /**
     * Verify Transaction Fees Amount for BMO Harris Account in Step 2 Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Transaction Fees Amount for BMO Harris Account in Step 2 Page$")
    public void verifyTransactionFeesStep2PageInTransferMoney() throws Exception {
        rgmtSendMoney.verifyStep2PageWithOutTransactionFees();
    }

    /**
     * Verify Transaction Fees Amount for BMO Harris Account in Step 3 Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Transaction Fees Amount for BMO Harris Account in Step 3 Page$")
    public void verifyTransactionFeesStep3PageInTransferMoney() throws Exception {
        rgmtSendMoney.verifyStep3PageWithOutTransactionFees();
    }
}