package com.quantum.steps.ui.login.AFEScreen;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.db.DataBaseOLB;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;

@QAFTestStepProvider
public class AFESteps extends PageObject_Base {

    @QAFTestStep
    @And("^Verify AFE opt in or opt out screen static context$")
    public void verifyAFEOptInOrOptOutScreenStaticContext() throws Exception {
        Logger.logStep("Verify AFE opt in or opt out screen static context");
        afe.verifyAFEScreenStaticContext();
    }

    @QAFTestStep
    @And("^User will navigate to AFE opt in or opt out screen$")
    public void userWillNavigateToAFEOptInOrOptOutScreen() throws Exception {
        Logger.logStep("User will navigate to AFE opt in or opt out screen");
        afe.navigateToAFEScreen();
    }

    @QAFTestStep
    @And("^Click Maybe later button on AFE Screen$")
    public void clickMaybeLaterButtonOnAFEScreen() throws Exception {
        Logger.logStep("Click Maybe later button on AFE Screen");
        afe.clickMaybeLaterButton();
    }

    @QAFTestStep
    @Given("^Click on Quick Setup Terms link on AFE Screen$")
    public void clickOnQuickSetupTermsLinkOnAFEScreen() throws Exception {
        Logger.logStep("Click on Quick Setup Terms link on AFE Screen");
        afe.clickQuickSetupTermsLink();
    }

    @QAFTestStep
    @Given("^Remove card from database for AFE verification$")
    public void removeCardFromDatabaseForAFEVerification() throws Exception {
        Logger.logStep("Remove card from database for AFE verification");
        AutomationData.switchCustomer(AutomationData.getLoginCardNumber(), AutomationData.getLoginPassword(), AutomationData.FEATURE.AFE);
        DataBaseOLB.removeCardLoginHistoryFromDB();
    }


}



