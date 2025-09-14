package com.quantum.steps.ui.manageProfile.yourInformationEdit;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.manageProfile.occupation.OccupationWeb;
import cucumber.api.java.cs.A;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class YourInformationSteps extends PageObject_Base {

    /**
     * Verify Your Info Takeover Opened
     * @throws Exception
     */
    @QAFTestStep
    @When("^Verify Your Info Takeover Opened$")
    public void verifyYourInfoTakeoverOpened() throws Exception {
        Logger.logStep("Verify Your Info Takeover Opened");
        yourInformation.verifyTakeoverOpenedOrClosed(true);
    }

    /**
     * Your Info Takeover Is Not Opened
     * @throws Exception
     */
    @QAFTestStep
    @Given("^Your Info Takeover Is Not Opened$")
    public void verifyYourInfoTakeoverNotOpened() throws Exception {
        Logger.logStep("Your Info Takeover Is Not Opened");
        yourInformation.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User Close Your Info Takeover
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User Close Your Info Takeover$")
    public void userCloseYourInfoTakeover() throws Exception {
        Logger.logStep("User Close Your Info Takeover");
        yourInformation.verifyTakeoverOpenedOrClosed(false);
    }

    /**
     * User is on Your Info Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Given("^User is on Your Info Takeover on Step \"(.+)\"$")
    public void userIsOnYourInfoTakeoverStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("User is on Your Info Takeover on Step %s", currentStep));
        yourInformation.verifyUserIsOnTakeoverStepX(currentStep);
    }

    /**
     * Verify Your Info Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Your Info Takeover on Step \"(.+)\"$")
    public void verifyYourInfoTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Your Info Takeover on Step %s", currentStep));
        yourInformation.verifyTakeoverOnStepX(currentStep);
    }

    /**
     * Verify Your Info Takeover on Step X with Auth User
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify AuthUser Banner on My profile take over form Step \"(.+)\"$")
    public void verifyAuthUserYourInfoTakeoverOnStepX(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Your Info Takeover on Step %s with Auth User", currentStep));
        yourInformation.verifyAuthUserYourInfoTakeoverOnStepX(currentStep);
    }

    /**
     * User Click on Your Info Primary Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Your Info Takeover Primary Button on Step \"(.+)\"$")
    public void clickOnYourInfoTakeoverPrimaryButton(int currentStep) throws Exception {
        Logger.logStep(String.format("User Click on Your Info Primary Button '%s'", currentStep));
        yourInformation.clickOnTakeoverPrimaryButton(currentStep);
    }

    /**
     * Verify suggestive address when City wrong
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters valid data And Verify Suggestive Address for City on Your Info Takeover on Step \"(.+)\"$")
    public void verifySuggestiveCityToMyProfileTakeOverForm(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Suggestive Address for City on Your Info Takeover on Step '%s'", currentStep));
        yourInformation.verifySuggestiveCityToMyProfileTakeOverForm(currentStep);
    }

    /**
     * Verify suggestive address when Postal Code wrong
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters valid data And Verify Suggestive Address for Postal Code on Your Info Takeover on Step \"(.+)\"$")
    public void verifySuggestivePostalCodeToMyProfileTakeOverForm(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Suggestive Address for Postal Code on Your Info Takeover on Step '%s'", currentStep));
        yourInformation.verifySuggestivePostalCodeToMyProfileTakeOverForm(currentStep);
    }

    /**
     * Verify error page when Canada post validation failed
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Enters invalid data And Verify Error page on Your Info Takeover on Step \"(.+)\"$")
    public void verifyCanadaPostFailedToVerifyAddress(int currentStep) throws Exception {
        Logger.logStep(String.format("User Enters invalid data And Verify Error page on Your Info Takeover on Step '%s'", currentStep));
        yourInformation.verifyCanadaPostFailedToVerifyAddress(currentStep);
    }



    /**
     * User Click on Your Info Takeover Exit Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Your Info Takeover Exit Button on Step \"(.+)\"$")
    public void clickOnYourInfoTakeoverExitButton(int currentStep) throws Exception {
        Logger.logStep("User Click on Your Info Exit Button");
        yourInformation.clickOnTakeoverExitButton(currentStep);
    }


    /**
     * Verify Your Info Confirm Cancellation Components
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Your Info Confirm Cancellation Components on Step \"(.+)\"$")
    public void verifyYourInfoConfirmCancellationComponents(int currentStep) throws Exception {
        Logger.logStep("Verify Your Info Confirm Cancellation Components");
        yourInformation.verifyConfirmCancellationComponents(currentStep);
    }

    /**
     * User Click on Your Info Confirm Cancellation Stay Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Your Info Confirm Cancellation Stay Button on Step \"(.+)\"$")
    public void clickOnYourInfoTakeoverStayButton(int currentStep) throws Exception {
        Logger.logStep("User Click on Your Info Confirm Cancellation Stay Button");
        yourInformation.clickOnTakeoverStayButton(currentStep);
    }

    /**
     * User Click on Your Info Confirm Cancellation Leave Button
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Click on Your Info Confirm Cancellation Leave Button on Step \"(.+)\"$")
    public void clickOnYourInfoTakeoverLeaveButton(int currentStep) throws Exception {
        Logger.logStep("User Click on Your Info Confirm Cancellation Leave Button");
        yourInformation.clickOnTakeoverLeaveButton(currentStep);
    }


    /**
     * Verify Your Info Confirmation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Your Info Confirmation Details$")
    public void verifyYourInfoConfirmationDetails() throws Exception {
        Logger.logStep("Verify Your Info Confirmation Details");
        yourInformation.verifyConfirmationDetails();
    }


    /**
     * Verify Link Navigation Works on Your Info
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Link Navigation Works on Your Info$")
    public void verifyLinkNavigationWorksOnYourInfo() throws Exception {
        Logger.logStep("Verify Link Navigation Works on Your Info");
        yourInformation.verifyNavigationLinks();
    }

    /**
     * Verify Link Navigation Works on Your Info
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify All the labels and content on Your Info Step \"(.+)\"$")
    public void verifyAllLabelsAndContentOnYourInfo(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify all labels on Your Info Takeover on Step %s", currentStep));
        yourInformation.verifyAllLabelsAndContent(currentStep);
    }

    /**
     * Step: Get Profile Info (both debit and credit card) Return response for UI verification
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("^BOS - Get Profile : Info Response and Store data$")
    public void bosGetProfileInfoResponse() throws Exception {
        Logger.logStep(String.format("BOS - Get Profile Info Response and Store data"));
        yourInformation.getProfileInfoResponseAndStoreData();
    }

    /**
     * Edit Your Information With "Employment Status" Option Full Time Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Employment Status Not Unemployed")
    public void userSelectsEmploymentStatusAs() throws Exception {
        Logger.logStep(String.format("User Selects Employment Status as %s", YourInformationWeb.getValidEmployment()));
        yourInformation.selectEmploymentStatus(YourInformationWeb.getValidEmployment());
    }

    /**
     * Edit Your Information With "Employment Status" Option SelectOne Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects \"(.+)\" as Select One$")
    public void userSelectsAnyDropDownAsSelectOne(String dropDownName) throws Exception {
        Logger.logStep(String.format("User Selects dropDownName Status as %s", LocaleWeb.OccupationInfo.selectOneText));
        switch (dropDownName) {
            case "EmploymentStatus":
                yourInformation.selectEmploymentStatus(LocaleWeb.OccupationInfo.selectOneText);
                break;
            case "Occupation":
                yourInformation.selectOccupation(LocaleWeb.OccupationInfo.selectOneText);
                break;
            case "Position":
                yourInformation.selectPosition(LocaleWeb.OccupationInfo.selectOneText);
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
    @And("^User Selects Valid Occupation from API Response")
    public void userSelectsOccupationAs() throws Exception {
        Logger.logStep(String.format("User Selects Occupation as %s", YourInformationWeb.getValidOccupation()));
        yourInformation.selectOccupation(YourInformationWeb.getValidOccupation());
    }

    /**
     * Edit Your Information With "Position" Option Selected
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Position from API Response$")
    public void userSelectsPositionAs() throws Exception {
        Logger.logStep(String.format("User Selects Position as %s", YourInformationWeb.getValidPosition()));
        yourInformation.selectPosition(YourInformationWeb.getValidPosition());
    }

    /**
     * Enter Occupation Details as Occupation DropDown value
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("User Enter Occupation Details as Same as Selected Occupation DrpDwn")
    public void enterOccupationDetailsAsSelectedOccupation() throws Exception {
        Logger.logStep("User Enter Occupation Details as Same as Selected Occupation DrpDwn");
        //Occupation Detail to enter first word of occupation, Need to trim before space.
        String trimmedOccupation=YourInformationWeb.getValidOccupation().trim();
        Logger.logComment(String.format("User Enters Repeated Characters as %s", trimmedOccupation));
        yourInformation.enterOccupationDetailsInput(trimmedOccupation);
    }

    /**
     * Enter valid Occupation Details as Passing Parameters value
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("User Enter Occupation Details as \"(.+)\"$")
    public void enterOccupationDetailsPassingParameter(String OccupationDetail) throws Exception {
        Logger.logStep(String.format("User Enter Occupation Details as %s", OccupationDetail));
        //Setting OccupationDetail value into thread local string, For further use.
        YourInformationWeb.setValidDescription(OccupationDetail);
        yourInformation.enterOccupationDetailsInput(OccupationDetail);
    }

    /**
     * verify DropDown of Occupation and Position with Data Modifications
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("verify DropDown of Occupation and Position with Data Modifications")
    public void verifyEachDropDownExistence() throws Exception {
        Logger.logStep("verify DropDown of Occupation and Position with Data Modifications");
        yourInformation.verifyEachDropDownExistence();
    }

    /**
     * Edit Your Information With "Position" Option Selected Without Occupation Description
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Position Without OccupationDetails$")
    public void userSelectsPositionNoDescription() throws Exception {
        Logger.logStep("User Selects Valid Position Without OccupationDetails");
        OccupationWeb.setValidPosition(LocaleWeb.OccupationInfo.positionNoDescriptionText);
        Logger.logComment("Setting OccupationDetails as Empty");
        OccupationWeb.setValidDescription("");
        Logger.logComment(String.format("User Selects Position as %s", YourInformationWeb.getValidPosition()));
        yourInformation.selectPosition(YourInformationWeb.getValidPosition());
    }

    /**
     * Edit Your Information With "Occupation" Option Selected Without Position but with Occupation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Occupation With OccupationDetails and No Position value$")
    public void userSelectsOccupationWithDescription() throws Exception {
        Logger.logStep("User Selects Valid Occupation With OccupationDetails and No Position value");
        YourInformationWeb.setValidOccupation(LocaleWeb.OccupationInfo.occupationWithDetailsText);
        Logger.logComment("Setting Position as Empty");
        YourInformationWeb.setValidPosition("");
        Logger.logComment(String.format("User Selects Position as %s", YourInformationWeb.getValidOccupation()));
        yourInformation.selectOccupation(YourInformationWeb.getValidOccupation());
    }

    /**
     * Verify email subscription and link navigation on My Profile takeOver step-2
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify email subscription and link navigation")
    public void verifyEmailSubscriptionAndLinkNavigation() throws Exception {
        Logger.logStep("Verify email subscription and link navigation on My Profile takeOver step-2");
        yourInformation.verifyEmailSubscriptionAndLinkNavigation();
    }

    /**
     * User Enters Valid Data to My Profile takeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User Enters Valid Data to My profile take over form Step \"(.+)\"$")
    public void userEntersValidDataToMyProfileTakeOverForm(int currentStep) throws Exception {
        Logger.logStep(String.format("User enters valid data on my profile take over form step %s", currentStep));
        yourInformation.userEntersValidDataToMyProfileTakeOverForm(currentStep);
    }

    /**
     * Edit Your Information With "Occupation" Option Selected Without Position and Occupation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Occupation Without OccupationDetails and Position")
    public void userSelectsOccupationWithOutPositionDescription() throws Exception {
        Logger.logStep("User Selects Valid Occupation Without OccupationDetails and Position");
        YourInformationWeb.setValidOccupation(LocaleWeb.OccupationInfo.occupationOnlyText);
        Logger.logComment("Setting Position as Empty");
        OccupationWeb.setValidPosition("");
        Logger.logComment("Setting OccupationDetails as Empty");
        YourInformationWeb.setValidDescription("");
        Logger.logComment(String.format("User Selects Position as %s", YourInformationWeb.getValidOccupation()));
        yourInformation.selectOccupation(YourInformationWeb.getValidOccupation());
    }

    /**
     * Edit Your Information With "Employment Status" Option Selected as UnEmployed
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^User Selects Valid Employment Status as UnEmployed")
    public void userSelectsEmploymentAsUnEmployed() throws Exception {
        Logger.logStep("User Selects Valid Employment Status as UnEmployed");
        YourInformationWeb.setValidEmployment(LocaleWeb.OccupationInfo.unEmployedText);
        Logger.logComment("Setting Position as Empty");
        YourInformationWeb.setValidPosition("");
        Logger.logComment("Setting OccupationDetails as Empty");
        YourInformationWeb.setValidDescription("");
        Logger.logComment("Setting Position as Empty");
        YourInformationWeb.setValidPosition("");
        Logger.logComment(String.format("User Selects Position as %s", YourInformationWeb.getValidEmployment()));
        yourInformation.selectEmploymentStatus(YourInformationWeb.getValidEmployment());
    }

    /**
     * Verify Mandatory Error InLine Error on Employment Status dropdown
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Mandatory Error InLine Error on Employment Status dropdown")
    public void verifyEditYourInformationFormEmploymentStatusInLineError() throws Exception {
        Logger.logStep("Verify Mandatory Error InLine Error on Employment Status Step 1");
        yourInformation.verifyEmploymentStatusInLineError();
    }

    /**
     * Verify Mandatory Error InLine Error on OccupationDetail input field
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Mandatory Error InLine Error on OccupationDetail$")
    public void verifyOccupationDetailMandatoryErrorLineError() throws Exception {
        Logger.logStep("Verify Mandatory Error InLine Error on OccupationDetail input field Step 1");
        yourInformation.verifyOccupationDetailMandatoryErrorLineError();
    }

    /**
     * Verify InLine Error on OccupationDetail input field not repeated value from occupation DropDown
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify OccupationDetail InLine Error repeat the value selected from occupation DrpDown$")
    public void verifyOccupationDetailNotRepeatValueSelectedDrpDwnError() throws Exception {
        Logger.logStep("Verify OccupationDetail InLine Error value selected from Occupation DrpDown");
        yourInformation.verifyOccupationDetailRepeatValueSelectedInLineError();
    }

    /**
     * Enter Repeated Same Characters in Occupation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("User Enter Repeated Characters in Occupation Details")
    public void enterRepeatedCharactersOccupationDetails() throws Exception {
        Logger.logStep("User Enter Repeated Characters in Occupation Details");
        Logger.logComment(String.format("User Enters Repeated Characters as %s", "AAAAAAAAA"));
        yourInformation.enterOccupationDetailsInput("AAAAAAAAA");
    }

    /**
     * Verify InLine Error on OccupationDetail input field not repeat a single character multiple times
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify OccupationDetail InLine Error not repeat single Character$")
    public void verifyOccupationDetailNotRepeatASameSingleCharacterError() throws Exception {
        Logger.logStep("Verify OccupationDetail InLine Error not repeat single Character");
        yourInformation.verifyOccupationDetailNotRepeatASingleCharacterInLineError();
    }

    /**
     * Enter numbers,symbols with alpha Characters Occupation Details
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("User Enter all combination Characters in Occupation Details")
    public void enterInvalidOccupationDetails() throws Exception {
        Logger.logStep("User Enter all combination Characters in Occupation Details");
        Logger.logComment(String.format("User Enters all combination Characters as %s", "ABC$@"));
        yourInformation.enterOccupationDetailsInput("ABC$@#5334");
    }

    /**
     * Verify InLine Error on OccupationDetail input field MinimumLength
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify OccupationDetail InLine Error Includes Only Letters$")
    public void verifyOccupationDetailIncludesOnlyLettersInLineError() throws Exception {
        Logger.logStep("Verify OccupationDetail InLine Error Includes Only Letters");
        yourInformation.verifyOccupationDetailOnlyIncludeLettersInLineError();
    }

    /**
     * Verify banners on profile landing page
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify banner errors on Profile landing page$")
    public void verifyProfileBanners() throws Exception {
        Logger.logStep("Verify banner errors on Profile landing page");
        yourInformation.verifyProfileBanners();
    }

    /**
     * Verify handling of International phone number on Your Info Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify international phone number field is clear on My profile take over form Step \"(.+)\"$")
    public void verifyInternationalPhoneNumberHandling(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify international phone number field is clear on My profile take over form Step %s", currentStep));
        yourInformation.verifyInternationalPhoneNumberHandling(currentStep);
    }

    /**
     * Verify Non Matching Statement Page
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Non Matching Statement page")
    public void verifyNonMatchingStatementPage() throws Exception {
        Logger.logStep(String.format("Verify Non Matching Statement page"));
        yourInformation.verifyNonMatchingStatementPage();
    }

    /**
     * Verify Mandatory Error InLine Error on Position dropdown
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Mandatory Error InLine Error on Position dropdown$")
    public void verifyEditYourInformationFormPositionInLineError() throws Exception {
        Logger.logStep(String.format("Verify Mandatory Error InLine Error on Position dropdown Step 1"));
        yourInformation.verifyPositionInLineError();
    }

    /**
     * Verify Mandatory Error InLine Error on Occupation dropdown
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Mandatory Error InLine Error on Occupation dropdown$")
    public void verifyEditYourInformationFormOccupationInLineError() throws Exception {
        Logger.logStep(String.format("Verify Mandatory Error InLine Error on Occupation DroDown Step 1"));
        yourInformation.verifyOccupationInLineError();
    }

    /**
     * User clear input field
     * @param fieldName
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User Clear \"(.+)\" Input field on Your Information page$")
    public void userClearInputFieldOnYourInformationPage(String fieldName) throws Exception {
        Logger.logStep(String.format("User clear '%s' input field on Your Information page", fieldName));
        yourInformation.clearInputFieldOnYourInformation(fieldName);
    }

    /**
     * User clear drop down
     * @param fieldName
     * @throws Exception
     */
    @QAFTestStep
    @Then("^User Clear \"(.+)\" Dropdown field on Your Information page$")
    public void userClearDropDownOnYourInformationPage(String fieldName) throws Exception {
        Logger.logStep(String.format("User clear '%s' dropdown on Your Information page", fieldName));
        yourInformation.clearDropDownFieldOnYourInformation(fieldName);
    }

    /**
     * User enter valid value in input field
     * @param fieldName
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Enter valid value in \"(.+)\" Input field on Your Information page$")
    public void enterValidValueInInputFieldOnYourInformationPage(String fieldName) throws Exception {
        Logger.logStep(String.format("Enter valid value in '%s' input field on Your Information page", fieldName));
        yourInformation.enterValidInputFieldOnYourInformation(fieldName);
    }

    /**
     * User select valid value in drop down
     * @param fieldName
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Select valid value in \"(.+)\" Dropdown field on Your Information page$")
    public void selectValidValueInDropDownOnYourInformationPage(String fieldName) throws Exception {
        Logger.logStep(String.format("Select valid value in '%s' dropdown on Your Information page", fieldName));
        yourInformation.selectValidValueDropDownFieldOnYourInformation(fieldName);
    }

    /**
     * User enter Invalid value in input field
     * @param fieldName
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Enter invalid value in \"(.+)\" Input field on Your Information page$")
    public void enterInValidValueInInputFieldOnYourInformationPage(String fieldName) throws Exception {
        Logger.logStep(String.format("Enter invalid value in '%s' input field on Your Information page", fieldName));
        yourInformation.enterInValidInputFieldOnYourInformation(fieldName);
    }

    /**
     * Verify Mandatory Error InLine Error on Primary Address Fields
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Mandatory Error InLine Error for Your Info Takeover Page$")
    public void verifyEditYourInformationFormAddressInLineError() throws Exception {
        Logger.logStep(String.format("Verify Mandatory Error InLine Error for all Primary Address fields"));
        yourInformation.verifyMandatoryAddressFieldsInLineError();
    }

    /**
     * Verify Invalid value Error InLine Error on Primary Address Fields
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Invalid Error InLine Error for Your Info Takeover Page$")
    public void verifyEditYourInformationFormInvalidValuesAddressInLineError() throws Exception {
        Logger.logStep(String.format("Verify Invalid Error InLine Error for all Primary Address fields"));
        yourInformation.verifyInvalidAddressFieldsInLineError();
    }

    /**
     * Verify Mandatory Error InLine Error on Primary Address Fields
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify Mandatory Error InLine Error for StreetName on Your Info Takeover Page$")
    public void verifyEditYourInformationFormStreetNameInLineError() throws Exception {
        Logger.logStep(String.format("Verify Mandatory Error InLine Error for StreetName on Your Info Takeover Page"));
        yourInformation.verifyMandatoryStreetNameFieldsInLineError();
    }

    /**
     * Verify RSA Challenge Screen and Submit
     * @throws Exception
     */
    @QAFTestStep
    @And("^Verify and Submit RSA Challenge prompt on Your Info Takeover Page$")
    public void verifyEditYourInformationRSAChallenge() throws Exception {
        Logger.logStep(String.format("Verify and Submit RSA Challenge prompt on Your Info Takeover Page"));
        yourInformation.verifyEditYourInformationRSAChallenge();
    }

    /**
     * Verify RSA Challenge Prompt during Edit Your Info Takeover on Step X
     *
     * @param currentStep
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify RSA Challenge Edit Your Info Takeover on Step \"(.+)\"$")
    public void verifyRSAChallengeFlowOnEditYourInfoTakeOverForm(int currentStep) throws Exception {
        Logger.logStep(String.format("Verify Your Info Takeover on Step %s", currentStep));
        yourInformation.verifyRSAChallengeFlowOnEditYourInfoTakeOverForm(currentStep);
    }

    /**
     * Verify RSA Deny page
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify RSA Deny page")
    public void verifyRSADenyOnEditYourInfoTakeOverForm() throws Exception {
        Logger.logStep("Verify RSA Deny on Edit Your Info Takeover");
        yourInformation.verifyRSADenyOnEditYourInfoTakeOverForm();
    }

    /**
     * Click on Write to us navigation link
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Click on Write to us navigation link on My Profile page")
    public void clickOnWriteToUsLink() throws Exception {
        Logger.logStep("Clicking on Write to us navigation link on My profile page");
        yourInformation.clickOnWriteToUsLink();
    }

    /**
     * Verify the OSFI Content on Edit your Info Step 1
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("Verify the new changes introduced by OSFI to the Edit Step 1")
    public void verifyTheOSFIChangesInTheEditPageStep1() throws Exception {
        Logger.logStep("Checking the OSFI Texts and Labels in Edit your Info Step 1");
        yourInformation.verifyOSFIContentOnStep1();
    }

    /**
     * Verify the OSFI Content on Edit your Info Step 1
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("Verify the OSFI Content on Step \"(.+)\"")
    public void verifyOSFIContentOnStep2And3(int currentStep) throws Exception {
        Logger.logStep("Checking OSFI Changes for Edit your info Step 2");
        yourInformation.verifyOSFIContentOnStep2And3(currentStep);
    }
    /**
     * User selects full time employment status
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("User Enters EmploymentStatus Details as Full Time")
    public void userSelectsEmploymentStatus() throws Exception {
        Logger.logStep(String.format("User Selects Employment Status as Full Time"));
        yourInformation.selectEmploymentStatus("Full Time (30 hours or more per week)");
    }

    /**
     * User clears input fields in Physical Address Accordion
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("User Clear \"(.+)\" Input fields in Physical Address Accordion")
    public void clearInputFieldsOnPhysicalAddressAccordion(String fieldName) throws Exception {
        Logger.logStep("Clearing all input and dropdown fields in Physical Address Accordion");
        yourInformation.clearInputFieldsOnPhysicalAddressAccordion(fieldName);
    }

    /**
     * User clears Dropdown fields in Physical Address Accordion
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("User Clear \"(.+)\" Dropdown fields in Physical Address Accordion")
    public void clearDropDownFieldsOnPhysicalAddressAccordion(String fieldName) throws Exception {
        Logger.logStep("Clearing all Dropdown fields in Physical Address Accordion");
        yourInformation.clearDropDownFieldsOnPhysicalAddressAccordion(fieldName);
    }

    /**
     * Verify InLine Error messages in Physical Address Accordion
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("Verify InLine Errors in Physical Address Accordion")
    public void verifyInLineErrorsInPhysicalAddressAccordion() throws Exception {
        Logger.logStep("Verifying InLine Errors in Physical Address Accordion");
        yourInformation.verifyInLineErrorsInPhysicalAddressAccordion();
    }

    @QAFTestStep
    @And("^Enter valid value in \"(.+)\" Input fields On Physical Address accordion$")
    public void enterValidInputToPhysicalAddressAccordion(String fieldName) throws Exception {
        Logger.logStep("Entering valid details in Physical Address accordion");
        yourInformation.enterValidInputToPhysicalAddressAccordion(fieldName);
    }

    @QAFTestStep
    @And("Enter valid Primary Address details on Edit Page Step 1")
    public void enterValidPrimaryAddressDetails() throws Exception {
        Logger.logStep("Entered the Primary Address details on Step 1");
        yourInformation.enterValidPrimaryAddressDetails();
    }

    @QAFTestStep
    @And("^User Enter Invalid input in \"(.+)\" Input fields On Physical Address accordion$")
    public void enterInvalidInputToPhysicalAddressAccordion(String fieldName) throws Exception {
        Logger.logStep("Entering invalid input to Physical Address accordion");
        yourInformation.enterInvalidInputToPhysicalAddressAccordion(fieldName);
    }

    @QAFTestStep
    @And("Verify Invalid input InLine Errors for Physical Address Accordion")
    public void verifyInvalidInLineErrorPhysicalAddressAccordion() throws Exception {
        Logger.logStep("Checking the InLine errors for Invalid input in Physical Address accordion");
        yourInformation.verifyInvalidInLineErrorPhysicalAddressAccordion();
    }

    @QAFTestStep
    @And("^User Select valid value in \"(.+)\" Dropdown field on Physical Address Accordion$")
    public void selectValidValueDropDownFieldOnPhysicalAddressAccordion(String fieldName)throws Exception {
        Logger.logStep("Selecting a valid value on Physical Address Accordion dropdown fields");
        yourInformation.selectValidValueDropDownFieldOnPhysicalAddressAccordion(fieldName);
    }

    @QAFTestStep
    @And("User Clears Input and Dropdown fields in Rural address and Extra Info Accordion")
    public void clearFieldsOfRuralAddressAndExtraInfoAccordion() throws Exception {
        Logger.logStep("Clearing the Input and Dropdown fields of Rural Address and Extra Info Accordions");
        yourInformation.clearInputAndDropdownFieldsOnRuralAddressAccordion();
        yourInformation.clearInputAndDropdownFieldsOnExtraInfoAccordion();
    }

    /**
     * Verify InLine Error on OccupationDetail input field MinimumLength
     *
     * @throws Exception
     */

    @QAFTestStep
    @And("^Verify Top Notification Banner for Repeated Occupation$")
    public void verifyTopNotificationRepeatedOccupation() throws Exception{
        Logger.logStep("Verifying top notification banner when Repeated occupation entered in Occupation Details field");
        yourInformation.verifyGenericTopNotificationError();
        yourInformation.verifyTopNotificationErrorRepeatedOccupation();
    }

    @QAFTestStep
    @And("^Verify Top Notification Banner for Prohibited Occupation$")
    public void verifyTopNotificationProhibitedOccupation() throws Exception{
        Logger.logStep("Verifying top notification banner when Prohibited occupation entered in Occupation Details field");
        yourInformation.verifyGenericTopNotificationError();
        yourInformation.verifyTopNotificationErrorProhibitedOccupation();
    }

    @QAFTestStep
    @And("^Verify Occupation Details Inline Error when Prohibited value entered$")
    public void verifyOccupationDetailProhibitedValueEnteredInLineError() throws Exception{
        Logger.logStep("Verifying Occupation Details inline error when Prohibited value is entered");
        yourInformation.verifyOccupationDetailProhibitedValueEnteredInLineError();
    }

    @QAFTestStep
    @And("^Verify Top Notification Banner for Single Repeated Occupation$")
    public void verifyTopNotificationSingleRepeatedOccupationDetail() throws Exception{
        Logger.logStep("Verifying top notification banner when Single repeated occupation entered in Occupation Details field");
        yourInformation.verifyGenericTopNotificationError();
        yourInformation.verifyTopNotificationErrorSingleRepeatedOccupation();
    }

    @QAFTestStep
    @And("^Verify Occupation Details Inline Error when Single Repeated value entered$")
    public void verifyOccupationDetailSingleRepeatedValueEnteredInLineError() throws Exception{
        Logger.logStep("Verifying Occupation Details inline error when single repeated value is entered");
        yourInformation.verifyOccupationDetailSingleRepeatedValueEnteredInLineError();
    }
}
