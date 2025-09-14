package com.quantum.steps.ui.mortgageAccount.propertyTaxAccount;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.When;

public class PropertyTaxAccountPageSteps extends PageObject_Base {

    @QAFTestStep
    @When("^User verifying all the info on Property Tax Account tab on Mortgage Details page$")
    public void verifyPropertyTaxAccountPage() throws Exception {
        Logger.logStep("Verify all info on Property Tax Account Page");
        propertyTaxAccountPage.verifyPropertyTaxAccountPage();
    }
}
