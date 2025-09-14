package com.quantum.steps.ui.helpCenter;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class HelpCentreSteps extends PageObject_Base {
    @QAFTestStep
    @When("Click on Help centre link")
    public void clickHelpCentreLink() throws Exception {
        Logger.logStep("Click on Help centre link");
        helpCentre.clickHelpCentreLink();
    }

    @QAFTestStep
    @Then("Verify Help centre title")
    public void verifyHelpCentreTitle() throws Exception {
        Logger.logStep("Verify Help centre title");
        helpCentre.verifyHelpCentreTitle();
    }

    @QAFTestStep
    @Then("Verify Get Answers Fast Label")
    public void verifyGetAnswersFastLabel() throws Exception {
        Logger.logStep("Verify Get Answers Fast Label");
        helpCentre.verifyGetAnswersFastLabel();
    }

    @QAFTestStep
    @Then("Verify Online support tool link")
    public void verifyOnlineSupportToolLink() throws Exception {
        Logger.logStep("Verify Online support tool link");
        helpCentre.verifyOnlineSupportToolLink();
    }

    @QAFTestStep
    @Then("Verify Frequently Asked Questions link")
    public void verifyFAQLink() throws Exception {
        Logger.logStep("Verify Frequently Asked Questions link");
        helpCentre.verifyFrequentlyAskedQuestionsLink();
    }

    @QAFTestStep
    @Then("Verify Get in touch Label")
    public void verifyGetInTouchLabel() throws Exception {
        Logger.logStep("Verify Get in touch Label");
        helpCentre.verifyGetInTouchLabel();
    }

    @QAFTestStep
    @Then("Verify Book An Appointment content")
    public void verifyBookAnAppointmentContent() throws Exception {
        Logger.logStep("Verify Book An Appointment content");
        helpCentre.verifyBookAnAppointmentContent();
    }

    @QAFTestStep
    @Then("Verify ATM and Branch Locator content")
    public void verifyATMAndBranchContent() throws Exception {
        Logger.logStep("Verify ATM and Branch Locator content");
        helpCentre.verifyATMAndBranchLocatorContent();
    }

    @QAFTestStep
    @Then("Verify Send us message content")
    public void verifySendMessageContent() throws Exception {
        Logger.logStep("Verify Send us message content");
        helpCentre.verifySendAMessageContent();
    }

    @QAFTestStep
    @Then("Verify Give us a call Label")
    public void verifyGiveUsCallLabel() throws Exception {
        Logger.logStep("Verify Give us a call Label");
        helpCentre.verifyGiveUsACallLabel();
    }

    @QAFTestStep
    @Then("Verify Online banking content")
    public void verifyOnlineBankingContent() throws Exception {
        Logger.logStep("Verify Online banking content");
        helpCentre.verifyOnlineBankingContent();
    }

    @QAFTestStep
    @Then("Verify General Inquiries button")
    public void verifyGeneralInquiriesButton() throws Exception {
        Logger.logStep("Verify General Inquiries button");
        helpCentre.verifyGeneralInquiriesButton();
    }

    @QAFTestStep
    @Then("Verify BMO Master card button")
    public void verifyBMOMasterCardButton() throws Exception {
        Logger.logStep("Verify BMO Master card button");
        helpCentre.verifyBMOMasterCardButton();
    }

    @QAFTestStep
    @Then("Verify Investment Advice button")
    public void verifyInvestmentAdviceButton() throws Exception {
        Logger.logStep("Verify Investment Advice button");
        helpCentre.verifyInvestmentAdviceButton();
    }

    @QAFTestStep
    @When("Click on online support tool link")
    public void clickOnlineSupportToolLink() throws Exception {
        Logger.logStep("Click on online support tool link");
        helpCentre.clickOnlineSupportTool();
    }

    @QAFTestStep
    @When("Click on Frequently asked Questions link")
    public void clickFAQLink() throws Exception {
        Logger.logStep("Click on Frequently asked Questions link");
        helpCentre.clickFAQ();
    }

    @QAFTestStep
    @Then("Verify Navigation for online support tool")
    public void verifyNavigationOnlineSupportTool() throws Exception {
        Logger.logStep("Verify Navigation for online support tool");
        helpCentre.verifyNavigationOnlineSupportTool();
    }

    @QAFTestStep
    @Then("Verify Navigation for FAQ")
    public void verifyNavigationFAQ() throws Exception {
        Logger.logStep("Verify Navigation for FAQ");
        helpCentre.verifyNavigationFAQ();
    }

    @QAFTestStep
    @When("Click on Book an Appointment button")
    public void clickBookAppointmentButton() throws Exception {
        Logger.logStep("Click on Book an Appointment button");
        helpCentre.clickBookAnAppointment();
    }

    @QAFTestStep
    @When("Click on ATM and Branch Locator button")
    public void clickATMLocatorButton() throws Exception {
        Logger.logStep("Click on ATM and Branch Locator button");
        helpCentre.clickATMAndBranchLocator();
    }

    @QAFTestStep
    @When("Click on Send us Message button")
    public void clickSendMessageButton() throws Exception {
        Logger.logStep("Click on Send us Message button");
        helpCentre.clickSendAMessage();
    }

    @QAFTestStep
    @Then("Verify Navigation for Book an Appointment")
    public void verifyNavigationBookAppointment() throws Exception {
        Logger.logStep("Verify Navigation for Book an Appointment");
        helpCentre.verifyNavigationBookAppointment();
    }

    @QAFTestStep
    @Then("Verify Navigation for ATM and Branch Locator")
    public void verifyNavigationATMLocator() throws Exception {
        Logger.logStep("Verify Navigation for ATM and Branch Locator");
        helpCentre.verifyNavigationATMLocator();
    }

    @QAFTestStep
    @When("Enter Question on Online banking")
    public void enterQuestionOnlineBanking() throws Exception {
        Logger.logStep("Enter Question on Online banking");
        helpCentre.searchForQuestion("mobile cheque deposit");
    }

    @QAFTestStep
    @Then("Verify Answer for the question appears")
    public void verifyAnswerForQuestion() throws Exception {
        Logger.logStep("Verify Answer for the question appears");
        helpCentre.verifyAnswerIsDisplayed();
    }

    @QAFTestStep
    @When("Search with empty Question")
    public void enterEmptyQuestionOnlineBanking() throws Exception {
        Logger.logStep("Search with empty Question");
        helpCentre.searchForQuestion("");
    }

    @QAFTestStep
    @Then("Verify Inline Error for Empty Question")
    public void verifyInlineErrorNoQuestion() throws Exception {
        Logger.logStep("Verify Inline Error for Empty Question");
        helpCentre.verifyInlineErrorEmptyQuestion();
    }

    @QAFTestStep
    @And("^Verify new Accordions Search and Support Help Articles and Digitals demos$")
    public void verifyNewAccordionsSearchAndSupportHelpArticlesAndDigitalsDemos() throws Exception {
        Logger.logStep("Verify Accordions Search and Support Help Articles and Digitals demos");
        helpCentre.verifySearchAndSupportHelpArticlesAndDigitalsDemos();
    }
    @QAFTestStep
    @And("^Verify app version at the bottom of the help centre page$")
    public void verifyAppVersionHelpCentre() throws Exception {
        Logger.logStep("Verify app version at the bottom of the help centre page");
        helpCentre.verifyAppVersionHelpCentre();
    }

}
