package com.quantum.steps.ui.bankAccount.overview.transactionsDetail;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class TransactionsDetailSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Apply filter to Get Transaction with Cheque image on Bank Account Detail page$")
    public void applyFilterForOrderChequeImage() throws Exception {
        Logger.logStep("Apply filter to find cheque image");
        transactionsDetail.applyFilterForOrderChequeImage();
        }

    @QAFTestStep
    @Then("^Open Bank Account Transaction Detail page$")
    public void clickOnBankAccountTransactionHyperlink() throws Exception {
        Logger.logStep("Open Bank Account Transaction Detail page");
        transactionsDetail.clickOnBankAccountTransactionHyperlink();
    }

    @QAFTestStep
    @Then("^Verify Bank Account transaction detail page and Order for Cheque Image$")
    public void verifyAndSubmitOrderChequeImageForBankAccountTransaction() throws Exception {
        Logger.logStep("Open Bank Account Transaction Detail page");
        transactionsDetail.verifyBankAccountTransactionDetailPage();
    }

    @QAFTestStep
    @When("^Verify content in ETD page$")
    public void verifyContentInETDPage() throws Exception {
        transactionsDetail.verifyContentOFETDPage();
    }

    @QAFTestStep
    @And("^CLick on Back Arrow from ETD page$")
    public void clickOnBackArrowFromETDPage() throws Exception {
        transactionsDetail.clickOnBackArrowBtn();

    }
}
