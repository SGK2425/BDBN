/**
 * Money You sent steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 8th Nov 2021
 */
package com.quantum.steps.ui.emt.history.moneyYouSent;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Table;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class MoneyYouSentSteps extends PageObject_Base {

    /**
     * Verify Columns in Money You Sent Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Columns in Money You Sent Table")
    public void verifyColumnOnMoneyYouSentTable() throws Exception {
        moneyYouSent.verifyColumnsMoneyYouSentTable();
    }

    /**
     * Click on Money you Sent TAB
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Click on Money You Sent Tab")
    public void clickOnMoneyYouSentTab() throws Exception {
        moneyYouSent.clickOnMoneyYouSentTab();
    }

    /**
     * Check Default Sorting for Money You sent Table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify Default sorting for Money You Sent table")
    public void verifyDefaultSortingMoneyYouSentTable() throws Exception {
        moneyYouSent.verifyDefaultSortingForMoneyYouSentTable();
    }

    /**
     * Check Ascending Sorting for Date Column on Money You sent
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Date on Money You Sent table")
    public void verifyAscSortDateOnMoneyYouSentTable() throws Exception {
        common.columnSorting(MoneyYouSentWeb.moneyYouSentTableXpath, MoneyYouSentWeb.moneyYouSentPaginationSectionXpath, LocaleWeb.ETransfer.dateLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Date Column on Money You sent
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Date on Money You Sent table")
    public void verifyDscSortDateOnMoneyYouSentTable() throws Exception {
        common.columnSorting(MoneyYouSentWeb.moneyYouSentTableXpath, MoneyYouSentWeb.moneyYouSentPaginationSectionXpath, LocaleWeb.ETransfer.dateLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Contact
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Contact on Money You Sent table")
    public void verifyAscSortOnContactOnMoneyYouSentTable() throws Exception {
        common.columnSorting(MoneyYouSentWeb.moneyYouSentTableXpath, MoneyYouSentWeb.moneyYouSentPaginationSectionXpath, LocaleWeb.ETransfer.contactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Contact on Money You Sent table
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Contact on Money You Sent table")
    public void verifyDscSortOnContactMoneyYouSentTable() throws Exception {
        common.columnSorting(MoneyYouSentWeb.moneyYouSentTableXpath, MoneyYouSentWeb.moneyYouSentPaginationSectionXpath, LocaleWeb.ETransfer.contactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Amount Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Amount on Money You Sent table")
    public void verifyAscSortAmountOnMoneyYouSentTable() throws Exception {
        common.transactionAmountColumnSorting(MoneyYouSentWeb.moneyYouSentTableXpath, MoneyYouSentWeb.moneyYouSentPaginationSectionXpath, LocaleWeb.ETransfer.amountLabel, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Amount Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Amount on Money You Sent table")
    public void verifyDscSortAmountOnMoneyYouSentTable() throws Exception {
        common.transactionAmountColumnSorting(MoneyYouSentWeb.moneyYouSentTableXpath, MoneyYouSentWeb.moneyYouSentPaginationSectionXpath, LocaleWeb.ETransfer.amountLabel, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Check Ascending Sorting for Status Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify ascending sorting for Status on Money You Sent table")
    public void verifyAscSortStatusOnMoneyYouSentTable() throws Exception {
        common.firstValueColumnSorting(MoneyYouSentWeb.moneyYouSentTableXpath, MoneyYouSentWeb.moneyYouSentPaginationSectionXpath, LocaleWeb.ETransfer.statusLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Check Descending Sorting for Status Column
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Verify descending sorting for Status on Money You Sent table")
    public void verifyDscSortStatusOnMoneyYouSentTable() throws Exception {
        common.firstValueColumnSorting(MoneyYouSentWeb.moneyYouSentTableXpath, MoneyYouSentWeb.moneyYouSentPaginationSectionXpath, LocaleWeb.ETransfer.statusLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Click on Cancel Link on Money you Sent Table List
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Click on Cancel link on money you sent table list")
    public void clickOnCancelLinkOnMoneyYouSentTableList() throws Exception {
        Logger.logAction("Click on Cancel link on money you sent table list");
        moneyYouSent.moneyYouSentSearchListAndClickCancel();
    }

    /**
     * Click on Send Reminder on Money you Sent Table List
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Click on Send Reminder on Money you Sent Table List")
    public void clickOnSendReminderOnMoneyYouSentTableList() throws Exception {
        Logger.logAction("Click on Send Reminder on Money you Sent Table List");
        moneyYouSent.moneyYouSentSearchListAndClickSendReminder();
    }

    /**
     * Click on Cancel Link on Money you Sent Details Page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Click on Cancel link on Details page for money you sent")
    public void clickOnCancelLinkOnMoneyYouSentDetails() throws Exception {
        Logger.logAction("Click on Cancel link on Details page for money you sent");
        moneyYouSent.clickCancelOnMoneyYouSentDetails();
    }

    /**
     * Click on Send Reminder Link on Money you Sent Details Page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Click on Send Reminder link on Details page for money you sent")
    public void clickOnSendReminderLinkOnMoneyYouSentDetails() throws Exception {
        Logger.logAction("Click on Send Reminder link on Details page for money you sent");
        moneyYouSent.clickSendReminderOnMoneyYouSentDetails();
    }

    /**
     * Search and verify Details page for created transaction on money you sent table
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Search and verify Details page for created transaction on money you sent table")
    public void searchAndVerifyDetailsOnMoneyYouSentTable() throws Exception {
        Logger.logAction("Search and verify Details page for created transaction on money you sent table");
        moneyYouSent.searchMoneyYouSentDetailsAndOpenDetails();
    }

    @QAFTestStep
    @Then("Verify Cancel E-Transfer form and Inline Errors")
    public void verifyCancelETransferForm() throws Exception {
        Logger.logStep("Verify Cancel E-Transfer form with Inline errors");
        moneyYouSent.verifyCancelMoneyTransferForm();
    }

    /**
     * Select account and enter message * on Cancel Money Request form and proceed to review
     *
     * @param message - String Message enter Message
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select account and enter message \"(.+)\" on Cancel Money Request form and proceed to review")
    public void enterDetailsOnCancelMoneyRequestForm(String message) throws Exception {
        Logger.logComment("Select account and enter message on Cancel Money Request form and proceed to review");
        moneyYouSent.fillCancelMoneyTransferFormAndProceed(message);
    }

    @QAFTestStep
    @Then("Verify Cancel Money Transfer Review screen")
    public void verifyCancelMoneyTransferReviewScreenAndProceed() throws Exception {
        Logger.logStep("Verify Cancel Money Transfer Review screen");
        moneyYouSent.verifyCancelMoneyTransferReviewScreen();
    }

    @QAFTestStep
    @Then("Click on Cancel E Transfer Button on Review Screen")
    public void clickOnCancelETransferButton() throws Exception {
        Logger.logStep("Click on Cancel E Transfer Button");
        moneyYouSent.clickCancelTransferButtonOnReviewScreen();
    }

    @QAFTestStep
    @Then("Wait and Verify Cancel Money Transfer Confirmation screen")
    public void verifyCancelMoneyTransferConfirmationScreen() throws Exception {
        Logger.logStep("Verify Cancel Money Transfer Confirmation screen");
        moneyYouSent.waitForCancelMoneyTransferConfirmationScreenToLoad();
        moneyYouSent.verifyCancelMoneyTransferConfirmationScreen();
    }

    @QAFTestStep
    @Then("Click on Exit and Close the Review Cancel Transfer screen")
    public void clickExitAndCloseReviewCancelScreen() throws Exception {
        Logger.logStep("Click on Exit and Close the Review Cancel screen");
        moneyYouSent.clickOnExitButtonReviewScreen();
        moneyYouSent.clickOnBannerLeaveButton();
    }

    @QAFTestStep
    @Then("Send a Money Transfer via API and use token to Navigate to Cancel Money Form")
    public void apiSendMoneyAndNavigateToCancelMoneyTransferForm() throws Exception {
        Logger.logStep("Send Money Transfer via API and Navigate to Cancel Money Form");
        String token = sendMoneyConfirmation.chsSendMoney();
        moneyYouSent.navigateToCancelMoneyTransfersForm(token);
    }

    @QAFTestStep
    @Then("BOS - EMT : Cancel money you sent transfer")
    public void bosCancelMoneyYouSentTransfer() throws Exception {
        Logger.logStep("BOS - EMT Cancel money you sent transfer in current session");
        moneyYouSent.bosCancelEMTTransaction();
    }

    /**
     * Verify Auto Deposit Details on money you sent table
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Auto Deposit Details on money you sent table")
    public void verifyAutoDepositDetailsOnMoneyYouSentTable() throws Exception {
        Logger.logAction("Verify Auto Deposit Details on money you sent table");
        moneyYouSent.verifyAutoDepositTransactionOnMoneyYouSent();
    }

    /**
     * Confirm Send Reminder on Money you Sent Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("Confirm Send Reminder on Money you Sent Banner")
    public void confirmSendReminderOnMoneyYouSentBanner() throws Exception {
        if (globalsNavigation.isTableList()) {
            Logger.logComment("Table List on screen, hence no Send Reminder to click");
        } else {
            moneyYouSent.clickSendReminderOnBanner();
        }
    }

    @QAFTestStep
    @Then("Use an Invalid token to Navigate to Cancel Money Transfer Form")
    public void invalidTokenNavigateToCancelMoneyForm() throws Exception {
        Logger.logStep("Use an Invalid token to Navigate to Cancel Money Form");
        moneyYouSent.navigateToCancelMoneyTransfersForm(AutomationData.invalidETransferToken);
    }


    /**
     * Verify 'Invalid Cancel Token' Error Landing page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify 'Invalid Cancel Money Transfer Token' Error Landing page")
    public void verifyInvalidCancelTokenLandingPage() throws Exception {
        Logger.logAction("Verify 'Invalid Cancel Token' Error Landing page");
        moneyYouSent.verifyInvalidCancelTokenError();
    }

}
