package com.quantum.steps.ui.common;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.And;

import static com.quantum.utils.ParentTagsFromAlmFailedTags.getAllParentTagsBasedonFile;

public class CommonFunctionsSteps extends PageObject_Base {

    /**
     * To select Back Button in any of the page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Back Button")
    public void selectBack() throws Exception {
        Logger.logAction("Select Back");
        common.selectBack();
        acceptBrowserAlert();
    }

    /**
     * To select Close Button in any of the page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Close Button")
    public void selectClose() throws Exception {
        Logger.logAction("Select Close");
        common.selectClose();
    }

    /**
     * To select Close Button in any of the page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Done Button")
    public void selectDone() throws Exception {
        Logger.logAction("Select Done");
        common.selectDone();
    }

    /**
     * To select Continue Button in any of the page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Continue Button")
    public void selectContinue() throws Exception {
        Logger.logComment("Selecting the Continue button");
        common.selectContinue();
    }

    /**
     * select Continue Button on EMT (Send Money/Request Money) Form
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Continue button on EMT form")
    public void selectContinueButton() throws Exception {
        Logger.logAction("Navigate to verification screen in EMT (Send money/Request Money) form");
        common.selectContinueButton();
    }

    /**
     * To select Yes Button in any of the page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select Yes Button")
    public void selectYes() throws Exception {
        common.selectYes();
    }

    /**
     * To select No Button in any of the page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select No Button")
    public void selectNo() throws Exception {
        common.selectNo();
    }

    /**
     * Scroll to find and select button by it's label name
     *
     * @param buttonLabel - name of the button to select
     * @throws Exception
     */
    @QAFTestStep
    @Then("Select \"(.+)\" button")
    public void scrollAndClickButtonByLabel(String buttonLabel) throws Exception {
        Logger.logComment(String.format("Selecting the %s button", buttonLabel));
        common.scrollAndClickButtonByLabel(buttonLabel);
    }

    /**
     * SElect Checkbox with ID
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("Select Checkbox on Page with ID \"(.+)\"")
    public void selectCheckboxonPage(String id) throws Exception {
        Logger.logStep("Launch app and Verify Home screen prior to Login");
        common.selectCheckboxByXpath("//*[@id='" + id + "']");
    }

    /**
     * Select Radio Button with Name
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("Select Radio Button on Page with Name \"(.+)\"")
    public void selectRadioButtononPage(String name) throws Exception {
        Logger.logStep("Launch app and Verify Home screen prior to Login");
        common.selectRadioButtonByXpath("//*[@name='" + name + "']");
    }

    @QAFTestStep
    @And("^Click on No button on confirmation pop-up screen")
    public void clickNoButtonOnPopup() throws Exception{
        Logger.logStep(("Click on No button on confirmation pop-up screen"));
        common.clickNoButtonOnPopup();
    }
    @QAFTestStep
    @And("^Click on Yes button on confirmation pop-up screen")
    public void clickYesButtonOnPopup() throws Exception{
        Logger.logStep(("Click on Yes button on confirmation pop-up screen"));
        common.clickYesButtonOnPopup();
    }
    @QAFTestStep
    @And("^Open Settings and TurnOn passcode$")
    public void openSettingsTurnOn() throws Exception{
        Logger.logStep(("Click on Settings and turn-on passcode"));
        common.openSettingsTurnOnPasscode();
    }
    @QAFTestStep
    @And("^Open Settings and TurnOff passcode$")
    public void openSettingsTurnOff() throws Exception{
        Logger.logStep(("Click on Settings and turn-off passcode"));
        common.openSettingsTurnOffPasscode();
    }

    @QAFTestStep
    @And("^Disable BMO App to use Face ID$")
    public void disableBmoAppFaceId() throws Exception{
        Logger.logStep(("Disable BMO App to use Face ID"));
        common.disableBmoAppFaceID();
    }

    @Then("Print all Parent Tags from Feature File")
    public static void getAllParentTags() throws Exception {
        getAllParentTagsBasedonFile();
    }

    @QAFTestStep
    @Given("^Refresh Browser Page$")
    public static void refreshPage() throws Exception {
        getDriver().navigate().refresh();
    }
}
