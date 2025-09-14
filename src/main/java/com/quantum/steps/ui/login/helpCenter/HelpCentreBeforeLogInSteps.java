package com.quantum.steps.ui.login.helpCenter;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class HelpCentreBeforeLogInSteps extends PageObject_Base {
    @QAFTestStep
    @When("^Click on Help centre icon$")
    public void clickHelpCentreIcon() throws Exception {
        Logger.logStep("Click on Help centre link");
        helpCentreBeforeLogIn.clickHelpCentreLink();
    }

    @QAFTestStep
    @Then("^Verify Help centre content$")
    public void verifyHelpCentreContent() throws Exception {
        Logger.logStep("Verify Help centre content");
        helpCentreBeforeLogIn.verifyHelpCentreContent();
    }


    @QAFTestStep
    @When("^Select on Frequently asked Questions link$")
    public void selectFAQLink() throws Exception {
        Logger.logStep("Select on Frequently asked Questions link");
        helpCentreBeforeLogIn.selectFAQ();
    }

    @QAFTestStep
    @Then("^Verify Frequently Asked Questions Title$")
    public void verifyFAQLinkTitle() throws Exception {
        Logger.logStep("Verify Frequently Asked Questions Title");
        helpCentreBeforeLogIn.verifyFrequentlyAskedQuestionsLinkTitle();
    }


    @QAFTestStep
    @When("^Enter Frequent Question on Online banking$")
    public void enterFaqQuestionOnlineBanking() throws Exception {
        Logger.logStep("Enter Question on Online banking");
        helpCentreBeforeLogIn.searchForQuestion("mobile cheque deposit");
    }

    @QAFTestStep
    @Then("^Navigate back to Help center modal$")
    public void navigateBacktoHelpModal() throws Exception {
        Logger.logStep("Navigate back to Help center modal");
        helpCentreBeforeLogIn.navigateBackFromFAQ();
    }

    @QAFTestStep
    @Then("^Verify Answer for the frequent question shows$")
    public void verifyAnswerForQuestionShows() throws Exception {
        Logger.logStep("Verify Answer for the frequent question shows");
        helpCentreBeforeLogIn.verifyAnswerIsDisplayed();
    }

    @QAFTestStep
    @When("^Click on Started Demo link$")
    public void clickDemoLink() throws Exception {
        Logger.logStep("Click on Started Demo link");
        helpCentreBeforeLogIn.selectDemo();
    }

    @QAFTestStep
    @And("^Verify Digitals demos$")
    public void verifyDigitalDemos() throws Exception {
        Logger.logStep("Verify Digitals demos all shows up");
        helpCentreBeforeLogIn.verifyDigitalDemos();
    }

}
