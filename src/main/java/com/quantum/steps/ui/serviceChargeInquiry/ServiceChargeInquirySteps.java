package com.quantum.steps.ui.serviceChargeInquiry;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import groovy.util.logging.Log;

public class ServiceChargeInquirySteps extends PageObject_Base {

    @QAFTestStep
    @Then("Setup Data for Service Charge Inquiry Execution")
    public void setupDataForServiceChargeInquiryExecution() throws Exception {
        Logger.logStep("Initiating Data Setup");
        serviceChargeInquiry.setupExecutionData();
    }

    @QAFTestStep
    @And("Verify Service charge inquiry - Step 1 Content")
    public void verifyServiceChargeInquiryStep1Content() throws Exception{
        Logger.logStep("Verifying Service charge inquiry Step 1 content");
        serviceChargeInquiry.verifyContentOnServiceChargeInquiryStep1();
    }

    @QAFTestStep
    @Then("^User is on Service Charge Inquiry Step \"(.+)\"$")
    public void userIsOnServiceChargeInquiryTakeoverStepX(int currentStep) throws Exception{
        Logger.logStep(String.format("Verifying user is on Step %s of Service charge inquiry",currentStep));
        serviceChargeInquiry.verifyUserIsOnTakeoverStepX(currentStep);
    }

    @QAFTestStep
    @Then("^User Clicks Primary Button on Service charge inquiry Step \"(.+)\"$")
    public void clickPrimaryButtonOnServiceChargeInquiryStepX(int currentStep) throws Exception{
        Logger.logStep(String.format("Clicking on the primary button on Step %s of Service charge inquiry",currentStep));
        serviceChargeInquiry.clickPrimaryButtonOnStepX(currentStep);
    }

    @QAFTestStep
    @And("User enters valid data on Service charge inquiry")
    public void userEntersValidDateServiceChargeInquiry() throws Exception{
        Logger.logStep("Entering valid data on Service charge inquiry - Step 1 fields");
        serviceChargeInquiry.selectAccountInServiceChargeInquiryForm();
        serviceChargeInquiry.enterAmountInServiceChargeInquiryForm(AutomationData.generateRandomAmount());
        serviceChargeInquiry.selectDateInServiceChargeInquiryForm();
    }

    @QAFTestStep
    @And("^User Clicks Cancel Button on Service charge inquiry - Step \"(.+)\"$")
    public void clickCancelButtonServiceChargeInquiryStepX(int currentStep) throws Exception{
        Logger.logStep(String.format("Clicking Cancel button Step '%s'",currentStep));
        serviceChargeInquiry.clickOnCancelButtonServiceChargeInquiryStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Leave Button on Service charge inquiry - Step \"(.+)\"$")
    public void clickLeaveButtonServiceChargeInquiryStepX(int currentStep) throws Exception{
        Logger.logStep(String.format("Clicking Leave button Step '%s'",currentStep));
        serviceChargeInquiry.clickOnLeaveButtonServiceChargeInquiryStepX(currentStep);
    }

    @QAFTestStep
    @And("^User Clicks Stay Button on Service charge inquiry - Step \"(.+)\"$")
    public void clickStayButtonServiceChargeInquiryStepX(int currentStep) throws Exception{
        Logger.logStep(String.format("Clicking Stay button Step '%s'",currentStep));
        serviceChargeInquiry.clickOnStayButtonServiceChargeInquiryStepX(currentStep);
    }

    @QAFTestStep
    @Then("^Verify Cancel banner content on Service charge inquiry - Step \"(.+)\"$")
    public void verifyCancelBannerContent(int currentStep) throws Exception{
        Logger.logStep("Verifying the content of Cancel Banner");
        serviceChargeInquiry.verifyCancelBannerServiceChargeInquiryStepX(currentStep);
    }

    @QAFTestStep
    @And("^Verify Service charge inquiry - Step 2 Content$")
    public void verifyServiceChargeInquiryStep2Content() throws Exception{
        Logger.logStep("Verifying Service charge inquiry Step 2 content");
        serviceChargeInquiry.verifyContentOnServiceChargeInquiryStep2();
    }

    @QAFTestStep
    @And("^Verify Errors on Service Charge Inquiry - Step 1$")
    public void verifyServiceChargeInquiryStep1Errors() throws Exception{
        Logger.logStep("Verifying Errors on Service charge inquiry Step 1 of 3");
        serviceChargeInquiry.verifyErrorsOnServiceChargeInquiryStep1();
    }

    @QAFTestStep
    @And("^Verify Edit button functionality on Service Charge Inquiry - Step 2$")
    public void verifyEditButtonFunctionalityServiceChareInquiry() throws Exception{
        Logger.logStep("Verifying Edit button functionality");
        serviceChargeInquiry.verifyEditButtonFunctionalityServiceChargeInquiry();
    }

    @QAFTestStep
    @And("^Verify Service charge inquiry - Step 3 content$")
    public void verifyServiceChargeInquiryStep3Content() throws Exception{
        Logger.logStep("Verifying Service Charge Inquiry Step 3 content");
        serviceChargeInquiry.verifyContentOnServiceChargeInquiryStep3();
    }
}
