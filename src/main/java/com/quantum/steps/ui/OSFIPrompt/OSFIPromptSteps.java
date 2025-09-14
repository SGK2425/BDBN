package com.quantum.steps.ui.OSFIPrompt;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;


public class OSFIPromptSteps extends PageObject_Base {

@QAFTestStep
    @And("Check the Content of OSFI Prompt")
    public void checkTheContentOfOSFIPrompt() throws Exception {
    Logger.logStep("Checking the Content of OSFI Prompt");
    osfiPrompt.checkTheContentOfOSFIPrompt();
  }

@QAFTestStep
    @And("Check for the Error Banners on the OSFI Prompt")
    public void checkIfErrorBannersAreDisplayed() throws Exception {
    Logger.logStep("Checking for Error Banners on the Prompt");
    osfiPrompt.checkIfErrorBannersAreDisplayed();
  }

@QAFTestStep
    @And("Check whether the OSFI Prompt is Standard or Access Restrict")
    public void checkTheTypeOfOSFIPrompt() throws Exception {
    Logger.logStep("Checking the type of Prompt");
    osfiPrompt.checkTheTypeOfOSFIPrompt();
  }

@QAFTestStep
    @And("Click on Edit Button on OSFI Prompt")
    public void clickOnEditOfOSFIPrompt() throws Exception {
    Logger.logStep("Clicking on Edit Button");
    osfiPrompt.clickOnEditOfOSFIPrompt();
  }

    @QAFTestStep
    @And("^Check the Content of 5.2 OSFI Prompt$")
    public void verifyTheContentOfAddressPrompt() throws Exception {
    Logger.logStep("Checking the content on 5.2 prompt");
    osfiPrompt.verifyTheContentOfAddressPrompt();
    }

    @QAFTestStep
    @And("^Click on Yes it's Right on 5.2 OSFI Prompt$")
    public void clickOnYesItsRightBtnOnAddressPrompt() throws Exception {
    Logger.logStep("Clicking on Yes it's Right Button");
    osfiPrompt.clickOnYesItsRightBtnOnAddressPrompt();
    }

    @QAFTestStep
    @And("^Check the Content on Yes it's Right Screen of 5.2 OSFI Prompt$")
    public void verifyTheContentOnYesItsRightScreenOfAddressPrompt() throws Exception {
    Logger.logStep("Checking the content on Yes its Right screen");
    osfiPrompt.verifyTheContentOnYesItsRightScreenOfAddressPrompt();
    }

    @QAFTestStep
    @And("^Click on Back button of Yes it's Right Screen of 5.2 OSFI Prompt$")
    public void clickOnBackBtnOnYesItsRightScreen() throws Exception {
    Logger.logStep("Clicking on Back button from Yes its Right screen");
    osfiPrompt.clickOnBackBtnOnYesItsRightScreen();
    }

    @QAFTestStep
    @And("^Click on No it's Not Button on 5.2 OSFI Prompt$")
    public void clickOnNoItsNotBtnOnAddressPrompt() throws Exception {
    Logger.logStep("Clicking on No its Not button on 5.2 prompt");
    osfiPrompt.clickOnNoItsNotBtnOnAddressPrompt();
    }

    @QAFTestStep
    @And("^Check the Content on No it's Not Screen of 5.2 OSFI Prompt$")
    public void verifyTheContentOnNoItsNotScreenOfAddressPrompt() throws Exception {
    Logger.logStep("Checking the content on No its not screen of 5.2 prompt");
    osfiPrompt.verifyTheContentOnNoItsNotScreenOfAddressPrompt();
    }

    @QAFTestStep
    @And("Click on Add Physical Address button on Yes It's right screen")
    public void clickOnAddPhysicalAddressBtnOnAddressPrompt() throws Exception{
        Logger.logStep("Clicking on Add Physical Address button on Yes It's Right screen of 5.2 prompt");
        osfiPrompt.clickOnAddPhysicalAddressBtnOnAddressPrompt();
    }

    @QAFTestStep
    @And("^Click on the UpdateInfo button for Your Information address")
    public void clickOnUpdateInfoButton() throws Exception {
        Logger.logStep("On 5.2 Prompt, After Yez, its right, Clicking on UpdateInfo Button");
        osfiPrompt.clickOnUpdateInfoButton();
    }
}
