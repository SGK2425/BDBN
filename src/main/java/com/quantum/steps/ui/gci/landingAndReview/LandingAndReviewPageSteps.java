package com.quantum.steps.ui.gci.landingAndReview;

import com.qmetry.qaf.automation.step.QAFTestStep;
import cucumber.api.java.en.Then;

public class LandingAndReviewPageSteps extends LandingAndReviewPageBase{
    @QAFTestStep
    @Then("^GCI - Validate customer is successfully on landing page$")
    public void validateCustomerIsSuccessfullyOnLandingPage() throws Exception {
        gciLandingAndReview.validateLandingPageHeader();
    }

}