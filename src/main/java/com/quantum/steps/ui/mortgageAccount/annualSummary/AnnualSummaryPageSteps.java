package com.quantum.steps.ui.mortgageAccount.annualSummary;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.When;

public class AnnualSummaryPageSteps extends PageObject_Base {

    @QAFTestStep
    @When("^User verifying all the info on Annual Summary tab on Mortgage Details page$")
    public void verifyAnnualSummaryPage() throws Exception {
        Logger.logStep("Verify all info on Annual summary Page");
        annualSummaryPage.verifyAnnualSummaryPage();
    }
}
