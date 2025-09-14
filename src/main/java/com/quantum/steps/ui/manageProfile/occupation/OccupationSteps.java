package com.quantum.steps.ui.manageProfile.occupation;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class OccupationSteps extends PageObject_Base {

    /**
     * User clicks on Occupation Edit link
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User clicks on Occupation Edit link  Old$")
    public void userClickOnOccupationEditLinkOld() throws Exception {
        occupation.userClickOnOccupationEditLink();
    }

    /**
     * Verify User is on Profile Page
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify User is on Profile Page  Old$")
    public void verifyUserIsOnProfilePageOld() throws Exception {
        occupation.verifyUserIsOnProfilePage();
    }

    /**
     * Wait For Edit Your information Screen to Load
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Wait For Edit Your Information Screen Step 1 to Load  Old")
    public void waitForEditYourInformationScreenToLoadOld() throws Exception {
        Logger.logStep("Wait For Edit Your Information Screen Step 1 to Load");
        occupation.waitForEditYourInformationScreenToLoad();
    }

    /**
     * Verify Edit your information Takeover Opened
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Edit Your Information Takeover Opened  Old$")
    public void verifyEditYourInformationTakeoverOpenedOld() throws Exception {
        Logger.logStep("Verify Edit your information Takeover Opened");
        occupation.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Edit your information Takeover Is Not Opened
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Edit Your Information Takeover Is Not Opened  Old$")
    public void verifyEditYourInformationTakeoverNotOpenedOld() throws Exception {
        Logger.logStep("Edit your information Takeover Is Not Opened");
        occupation.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Edit Your Information Takeover
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Edit Your Information Takeover  Old$")
    public void userCloseEditYourInformationTakeoverOld() throws Exception {
        Logger.logStep("User Close Edit your information Takeover");
        occupation.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Edit Your Information Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Edit Your Information Takeover on Step \"(.+)\"  Old$")
    public void userIsOnEditYourInformationTakeoverStepXOld(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Edit your information Takeover on Step %s", currentStep));
        occupation.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Edit Your Information Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Edit Your Information Takeover on Step \"(.+)\"  Old$")
    public void verifyEditYourInformationTakeoverOnStepXOld(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Edit your information Takeover on Step %s", currentStep));
        occupation.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Edit Your Information Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Edit Your Information Takeover Primary Button  Old$")
    public void clickOnEditYourInformationTakeoverPrimaryButtonOld() throws Exception {
        Logger.logStep(String.format("User Click on  Edit Your Information Primary Button"));
        occupation.clickOnTakeoverPrimaryButton();
    }

    /**
     * User Click on Edit Your Information Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Edit Your Information Takeover Cancel Button  Old$")
    public void clickOnEditYourInformationTakeoverExitButtonOld() throws Exception {
        Logger.logStep(String.format("User Click on Edit Your Information Takeover Exit Button"));
        occupation.clickOnTakeoverExitButton();
    }

    /**
     * User Click on Edit Your Information Takeover Edit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Edit Your Information Takeover Edit Button  Old$")
    public void clickOnEditYourInformationTakeoverEditButtonOld() throws Exception {
        Logger.logStep(String.format("User Click on Edit Your Information Takeover Edit Button"));
        occupation.clickOnTakeoverEditButton();
    }

    /**
     * Verify Edit Your Information Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Edit Your Information Confirm Cancellation Components  Old$")
    public void verifyEditYourInformationConfirmCancellationComponentsOld() throws Exception {
        Logger.logStep(String.format("Verify Edit Your Information Confirm Cancellation Components"));
        occupation.verifyConfirmCancellationComponents();
    }

    /**
     * User Click on Edit Your Information Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Edit Your Information Confirm Cancellation Stay Button  Old$")
    public void clickOnEditYourInformationTakeoverStayButtonOld() throws Exception {
        Logger.logStep(String.format("User Click on Edit Your Information Confirm Cancellation Stay Button"));
        occupation.clickOnTakeoverStayButton();
    }

    /**
     * User Click on Edit Your Information Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Edit Your Information Confirm Cancellation Leave Button  Old$")
    public void clickOnEditYourInformationTakeoverLeaveButtonOld() throws Exception {
        Logger.logStep(String.format("User Click on Edit Your Information Confirm Cancellation Leave Button"));
        occupation.clickOnTakeoverLeaveButton();
    }

    /**
     * Verify Edit Your Information Form Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Edit Your Information Form Components on Step \"(.+)\"$  Old")
    public void verifyEditYourInformationFormComponentsOld(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Edit Your Information Components on Step %s", currentStep));
        occupation.verifyFormComponents(currentStep);
    }

    /**
     * Verify Edit Your Information Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Edit Your Information Confirmation Details  Old$")
    public void verifyEditYourInformationConfirmationDetailsOld() throws Exception {
        Logger.logStep(String.format("Verify Edit Your Information Confirmation Details"));
        occupation.verifyConfirmationDetails();
    }

    /**
     * Verify Edit Your Information Details Based on Data Provided by User
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Edit Your Information Details Based on Data Provided by User  Old$")
    public void verifyEditYourInformationDetailsBasedOnDataProvidedByUserOld() throws Exception {
        Logger.logStep(String.format("Verify Edit Your Information Details Based on Data Provided by User"));
        occupation.verifyDetailsBasedOnDataProvidedByUser();
    }

    /**
     * Step: Get Profile Info (both debit and credit card) Return response for UI verification
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Get Profile : Info Response and Store data Old$")
    public void bosGetProfileInfoResponseOldOld() throws Exception {
        Logger.logStep(String.format("BOS - Get Profile Info Response and Store data"));
        occupation.getProfileInfoResponseAndStoreData();
    }

    /**
     * Verify Edit Your Information Occupation Form Initial View
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Edit Your Information Form Initial View$  Old")
    public void verifyEditYourInformationFormInitialViewOld() throws Exception {
        Logger.logStep(String.format("Verify Edit Your Information Form Initial View"));
        occupation.verifyInitialView();
    }

    /**
     * Verify Mandatory Error InLine Error on Employment Status dropdown
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Mandatory Error InLine Error on Employment Status dropdown  Old$")
    public void verifyEditYourInformationFormEmploymentStatusInLineErrorOld() throws Exception {
        Logger.logStep(String.format("Verify Mandatory Error InLine Error on Employment Status Step 1"));
        occupation.verifyEmploymentStatusInLineError();
    }

    /**
     * Verify Mandatory Error InLine Error on OccupationDetail input field
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Mandatory Error InLine Error on OccupationDetail old$")
    public void verifyOccupationDetailMandatoryErrorLineErrorold() throws Exception {
        Logger.logStep(String.format("Verify Mandatory Error InLine Error on OccupationDetail input field Step 1"));
        occupation.verifyOccupationDetailMandatoryErrorLineError();
    }

    /**
     * Verify InLine Error on OccupationDetail input field not repeated value from occupation DropDown
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify OccupationDetail InLine Error repeat the value selected from occupation DrpDownold$")
    public void verifyOccupationDetailNotRepeatValueSelectedDrpDwnErrorold() throws Exception {
        Logger.logStep(String.format("Verify OccupationDetail InLine Error value selected from Occupation DrpDown"));
        occupation.verifyOccupationDetailRepeatValueSelectedInLineError();
    }

    /**
     * Verify InLine Error on OccupationDetail input field not repeat a single character multiple times
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify OccupationDetail InLine Error not repeat single Character Old$")
    public void verifyOccupationDetailNotRepeatASameSingleCharacterErrorold() throws Exception {
        Logger.logStep(String.format("Verify OccupationDetail InLine Error not repeat single Character"));
        occupation.verifyOccupationDetailNotRepeatASingleCharacterInLineError();
    }

    /**
     * Verify InLine Error on OccupationDetail input field MinimumLength
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify OccupationDetail InLine Error MinimumLength$")
    public void verifyOccupationDetailMinimumLengthInLineError() throws Exception {
        Logger.logStep(String.format("Verify OccupationDetail In Line Error Minimum Length"));
        occupation.verifyOccupationDetailMinimumLengthInLineError();
    }

    /**
     * Verify InLine Error on OccupationDetail input field MinimumLength
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify OccupationDetail InLine Error Includes Only Letters old$")
    public void verifyOccupationDetailIncludesOnlyLettersInLineErrorold() throws Exception {
        Logger.logStep(String.format("Verify InLine Error on OccupationDetail input field MinimumLength"));
        occupation.verifyOccupationDetailOnlyIncludeLettersInLineError();
    }

    /**
     * Edit Your Information With "Employment Status" Option Full Time Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Employment Status Not Unemployed  Old")
    public void userSelectsEmploymentStatusAsOld() throws Exception {
        Logger.logStep(String.format("User Selects Employment Status as %s",OccupationWeb.getValidEmployment()));
        occupation.selectEmploymentStatus(OccupationWeb.getValidEmployment());
    }

    /**
     * Edit Your Information With "Employment Status" Option SelectOne Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects \"(.+)\" as Select One  Old$")
    public void userSelectsAnyDropDownAsSelectOneOld(String dropDownName) throws Exception {

        Logger.logStep(String.format("User Selects dropDownName Status as %s", LocaleWeb.OccupationInfo.selectOneText));
        switch (dropDownName) {
            case "EmploymentStatus":
                occupation.selectEmploymentStatus(LocaleWeb.OccupationInfo.selectOneText);
                break;
            case "Occupation":
                occupation.selectOccupation(LocaleWeb.OccupationInfo.selectOneText);
                break;
            case "Position":
                occupation.selectPosition(LocaleWeb.OccupationInfo.selectOneText);
                break;
        }
    }
   /*
    /**
     * Edit Your Information With "Occupation" Option Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Occupation from API Response  Old")
    public void userSelectsOccupationAsOld() throws Exception {
        Logger.logStep(String.format("User Selects Occupation as %s", OccupationWeb.getValidOccupation()));
        occupation.selectOccupation(OccupationWeb.getValidOccupation());
    }

    /**
     * Edit Your Information With "Position" Option Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Position from API Response  Old$")
    public void userSelectsPositionAsOld() throws Exception {
        Logger.logStep(String.format("User Selects Position as %s", OccupationWeb.getValidPosition()));
        occupation.selectPosition(OccupationWeb.getValidPosition());
    }

    /**
     * Enter numbers,symbols with alpha Characters Occupation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("User Enter all combination Characters in Occupation Details Old")

    public void enterInvalidOccupationDetailsOld() throws Exception {
        Logger.logStep(String.format("User Enters all combination Characters as %s", "ABC$@"));
        occupation.enterOccupationDetailsInput("ABC$@#5334");
    }

    /**
     * Enter Repeated Same Characters in Occupation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("User Enter Repeated Characters in Occupation Details  Old")
    public void enterRepeatedCharactersOccupationDetailsOld() throws Exception {
        Logger.logStep(String.format("User Enters Repeated Characters as %s", "AAAAAAAAA"));
        occupation.enterOccupationDetailsInput("AAAAAAAAA");
    }

    /**
     * Enter Occupation Details as Occupation DropDown value
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("User Enter Occupation Details as Same as Selected Occupation DrpDwn  Old")
    public void enterOccupationDetailsAsSelectedOccupatioOld() throws Exception {
        //Occupation Detail to enter first word of occupation, Need to trim before space.
        String trimmedOccupation=OccupationWeb.getValidOccupation().substring(0, OccupationWeb.getValidOccupation().indexOf(" "));
        Logger.logStep(String.format("User Enters Repeated Characters as %s", trimmedOccupation));
        occupation.enterOccupationDetailsInput(trimmedOccupation);
    }

    /**
     * Enter valid Occupation Details as Passing Parameters value
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("User Enter Occupation Details as \"(.+)\"  Old$")
    public void enterOccupationDetailsPassingParameterOld(String OccupationDetail) throws Exception {
        Logger.logStep(String.format("User Enter Occupation Details as %s", OccupationDetail));
        //Setting OccupationDetail value into thread local string, For further use.
        OccupationWeb.setValidDescription(OccupationDetail);
        occupation.enterOccupationDetailsInput(OccupationDetail);
    }

    /**
     * verify DropDown of Occupation and Position with Data Modifications
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("verify DropDown of Occupation and Position with Data Modifications  Old")
    public void verifyEachDropDownExistenceOld() throws Exception {
        Logger.logStep("verify DropDown of Occupation and Position with Data Modifications");
        occupation.verifyEachDropDownExistence();
    }

    /**
     * Edit Your Information With "Position" Option Selected Without Occupation Description
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Position Without OccupationDetails  Old$")
    public void userSelectsPositionNoDescriptionOld() throws Exception {
        OccupationWeb.setValidPosition(LocaleWeb.OccupationInfo.positionNoDescriptionText);
        Logger.logStep("Setting OccupationDetails as Empty");
        OccupationWeb.setValidDescription("");
        Logger.logStep(String.format("User Selects Position as %s", OccupationWeb.getValidPosition()));
        occupation.selectPosition(OccupationWeb.getValidPosition());
    }

    /**
     * Edit Your Information With "Occupation" Option Selected Without Position but with Occupation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Occupation With OccupationDetails and No Position value  Old$")
    public void userSelectsOccupationWithDescriptionOld() throws Exception {
        OccupationWeb.setValidOccupation(LocaleWeb.OccupationInfo.occupationWithDetailsText);
        Logger.logStep("Setting Position as Empty");
        OccupationWeb.setValidPosition("");
        Logger.logStep(String.format("User Selects Position as %s", OccupationWeb.getValidOccupation()));
        occupation.selectOccupation(OccupationWeb.getValidOccupation());
    }

    /**
     * Edit Your Information With "Occupation" Option Selected Without Position and Occupation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Occupation Without OccupationDetails and Position  Old")
    public void userSelectsOccupationWithOutPositionDescriptionOld() throws Exception {
        OccupationWeb.setValidOccupation(LocaleWeb.OccupationInfo.occupationOnlyText);
        Logger.logStep("Setting Position as Empty");
        OccupationWeb.setValidPosition("");
        Logger.logStep("Setting OccupationDetails as Empty");
        OccupationWeb.setValidDescription("");
        Logger.logStep(String.format("User Selects Position as %s", OccupationWeb.getValidOccupation()));
        occupation.selectOccupation(OccupationWeb.getValidOccupation());
    }

    /**
     * Edit Your Information With "Employment Status" Option Selected as UnEmployed
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Employment Status as UnEmployed  Old")
    public void userSelectsEmploymentAsUnEmployedOld() throws Exception {
        OccupationWeb.setValidEmployment(LocaleWeb.OccupationInfo.unEmployedText);
        Logger.logStep("Setting Position as Empty");
        OccupationWeb.setValidPosition("");
        Logger.logStep("Setting OccupationDetails as Empty");
        OccupationWeb.setValidDescription("");
        Logger.logStep("Setting Position as Empty");
        OccupationWeb.setValidPosition("");
        Logger.logStep(String.format("User Selects Position as %s", OccupationWeb.getValidEmployment()));
        occupation.selectEmploymentStatus(OccupationWeb.getValidEmployment());
    }
}

