package com.quantum.steps.ui.overviewPage.voidcheque;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class VoidChequeSteps extends PageObject_Base {

    @QAFTestStep
    @When("User Click on Download void cheque")
    public void clickDownloadVoidCheque() throws Exception {
        Logger.logStep("User Click on Download void cheque");
        voidCheque.clickDownloadVoidCheque();
    }

    @QAFTestStep
    @Then("Verify void cheque is downloaded")
    public void verifyVoidChequeIsDownloaded() throws Exception {
        Logger.logStep("Verify void cheque is downloaded");
        voidCheque.verifyVoidChequeIsDownloaded();
    }

    @QAFTestStep
    @Then("Verify Content from Void cheque pdf file")
    public void verifyContentFromVoidCheque() throws Exception {
        Logger.logStep("Verify Content from Void cheque pdf file");
        voidCheque.readPDFAndVerifyContent();
    }

    @QAFTestStep
    @Then("Verify Void Cheque Page on Bank services")
    public void verifyVoidChequePageBankServices() throws Exception {
        Logger.logStep("Verify Void Cheque Page on Banking services");
        voidCheque.verifyHeaderAndContentVoidCheque();
    }

    @QAFTestStep
    @When("Click Download Void cheque button on Bank services")
    public void clickDownloadChequeBankServices() throws Exception {
        Logger.logStep("Click Download Void cheque button on Bank services");
        voidCheque.downloadVoidChequeBankServices();
    }

    @QAFTestStep
    @Then("Verify Inline Error for Account selection Void cheque")
    public void verifyInlineErrorNoAccountSelectionVoidChequeBankServices() throws Exception {
        Logger.logStep("Verify Inline Error for Account selection Void cheque");
        voidCheque.verifyAccountSelectionInlineError();
    }

    @QAFTestStep
    @When("Select Account from Dropdown Void cheque Bank services")
    public void selectAccountFromDropdownBankServices() throws Exception {
        Logger.logStep("Select Account from Dropdown Void cheque Bank services");
        voidCheque.selectAccountFromDropdown();
    }

    @QAFTestStep
    @Then("Verify Back to Bank Services link Void cheque")
    public void verifyBackToBankServicesVoidChq() throws Exception {
        Logger.logStep("Verify Back to Bank Services link Void cheque");
        voidCheque.verifyBackToBankServicesLink();
    }

    @QAFTestStep
    @When("Click Back to Bank services Link Void cheque")
    public void clickBackToBankServicesVoidChq() throws Exception {
        Logger.logStep("Click Back to Bank services Link Void cheque");
        voidCheque.clickBackToBankServicesLink();
    }

}
