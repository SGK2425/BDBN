package com.quantum.steps.ui.manageProfile.occupation;

import com.quantum.interfaces.OccupationInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.profileReview.BOS_GetProfileInfo;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;

import java.util.*;

import static org.testng.Assert.*;

public abstract class OccupationBase extends PageObject_Base implements OccupationInterface {
    private Takeover takeover = new Takeover(By.xpath("//*[@class='inline-takeover']"), 3);
    private static ThreadLocal<String> validOccupation = ThreadLocal.withInitial(() -> "");
    private static ThreadLocal<String> validPosition = ThreadLocal.withInitial(() -> "");
    private static ThreadLocal<String> validDescription = ThreadLocal.withInitial(() -> "");
    private static ThreadLocal<String> validEmployment = ThreadLocal.withInitial(() -> "");

    //Profile and preferences
    private static final By occupationEditLink = By.cssSelector("fdc-link[data-qa-id=\"user-info-employment-edit-btn\"] a");
    private static final String editYourInformLabel = "takeover-title";
    private static final By fullNameLabelByy = By.xpath("//label[contains(@For, \"employmentFullName-input-\")]");
    private static final By fullNameLabelBy = By.xpath(String.format("//label[text()='%s']/ancestor::div[@class='form-field mercury']", LocaleWeb.OccupationInfo.fullNameLabel));
    private static final By employmentStatusLabelBy = By.xpath("//*[@for='employmentStatusDropdown']");
    private static final By employmentStatusDrpDwnSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.OccupationInfo.employmentStatusLabel));
    private static final By employmentStatusDrpDwnXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.OccupationInfo.employmentStatusLabel));
    private static final By occupationLabelBy = By.xpath("//*[@for='occupationDropdown']");
    private static final By occupationDrpDwnSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.OccupationInfo.occupationLabel));
    private static final By occupationDrpDwnXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.OccupationInfo.occupationLabel));
    private static final By positionLabelBy = By.xpath("//*[@for='positionDropdown']");
    private static final By positionDrpDwnIDSelectXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown//select", LocaleWeb.OccupationInfo.positionLabel));
    private static final By positionDrpDwnIDXpath = By.xpath(String.format("//label[text()='%s']/ancestor::fdc-dropdown", LocaleWeb.OccupationInfo.positionLabel));
    private static final By occupationDetailsLabelBy = By.xpath(String.format("//label[text()='%s']/ancestor::div[@class='form-field mercury']", LocaleWeb.OccupationInfo.occupationDetailsLabel));
    private static final By occupationDetailsXpath = By.xpath("//fdc-input[starts-with(@formcontrolname,'occupationDescription')]");
    private static final By occupationDetailsInputXpath = By.xpath("//fdc-input[starts-with(@formcontrolname,'occupationDetail')]//input[starts-with(@id,'occupationDetail-input')]");

    //Additional locators
    private static String step2DetailsInfoLocXpath = ("//app-employment-edit-step2-confirm");
    private static By step3PrintButtonBy = By.id("TODO");
    private static By step3IllustrationImageBy = By.id("TODO");
    private static By step3ConfirmationSuccessHeaderBy = By.id("TODO");
    private static By step3ConfirmationSuccessSubHeaderBy = By.id("TODO");
    private static By step3ConfirmationSuccessPaymentDetailsBy = By.id("TODO");
    private static By step3ConfirmationSuccessMessageBy = By.id("TODO");
    private static By step3ReferenceNumberLabelBy = By.id("TODO");
    private static By step3AmountBy = By.id("TODO");

    /**
     * For UI validation we are storing occupation value into validOccupation
     *
     * @param occupation Value that stores into validOccupation
     * @throws Exception
     */
    public static void setValidOccupation(String occupation) {
        Logger.logStep(String.format("Setting Occupation as  '%s'", occupation));
        validOccupation.set(occupation);
    }

    /**
     * Get getValidOccupation  globally so it can be used later
     *
     * @throws Exception
     */
    public static String getValidOccupation() {
        return validOccupation.get();
    }

    /**
     * For UI validation we are storing occupation value into ValidPosition
     *
     * @param position Value that stores into validOccupation
     * @throws Exception
     */
    public static void setValidPosition(String position) {
        Logger.logStep(String.format("Setting position as  '%s'", position));
        validPosition.set(position);
    }

    /**
     * Get getValidPosition  globally so it can be used later
     *
     * @throws Exception
     */
    public static String getValidPosition() {
        return validPosition.get();
    }

    /**
     * Get getValidDescription globally so it can be used later
     *
     * @throws Exception
     */
    public static String getValidDescription() {
        return validDescription.get();
    }

    /**
     * Get validEmployment globally so it can be used later
     *
     * @throws Exception
     */
    public static String getValidEmployment() {
        return validEmployment.get();
    }

    /**
     * For UI validation we are storing validDescription value into validDescription
     *
     * @param description Value that stores into validDescription
     * @throws Exception
     */
    public static void setValidDescription(String description) {
        Logger.logStep(String.format("Setting description as  '%s'", description));
        validDescription.set(description);
    }

    /**
     * For UI validation we are storing EmploymentStatus value into validEmployment
     *
     * @param employment Value that stores into validEmployment
     * @throws Exception
     */
    public static void setValidEmployment(String employment) {
        Logger.logStep(String.format("Setting employment as  '%s'", employment));
        validEmployment.set(employment);
    }

    @Override
    public void verifyUserIsOnProfilePage() throws Exception {
        waitForElementToPresentAndDisplayed(occupationEditLink, AutomationData.WAIT_TIME_3S);
        common.verifyTextByContainText(LocaleWeb.OccupationInfo.profileMainHeaderLabel);
    }

    @Override
    public void userClickOnOccupationEditLink() throws Exception {
        waitForElementToPresentAndDisplayed(occupationEditLink, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(occupationEditLink, AutomationData.WAIT_TIME_60S);
        //common.verifyTextByContainText(LocaleWeb.OccupationInfo.edit);
        findElementBy(occupationEditLink).click();
    }

    @Override
    public void waitForEditYourInformationScreenToLoad() throws Exception {
        waitForElementToLoadBy(By.id(editYourInformLabel), AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception {
        if (checkForOpen)
            assertTrue(takeover.isModalOpen(AutomationData.WAIT_TIME_60S), "Takeover has not opened");
        else
            takeover.exitInAnyCase();
    }

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.OccupationInfo.mainHeader);
        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                GlobalsWeb.stepperTitleBy,
                new String[]{
                        LocaleWeb.OccupationInfo.stepName1,
                        LocaleWeb.OccupationInfo.stepName2,
                        LocaleWeb.OccupationInfo.stepName3
                });
        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(currentStep, GlobalsWeb.stepperProgressBarTextBy, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
        //Verify the Progress Bar
        takeover.verifyProgressBarOnStepX(currentStep, GlobalsWeb.stepperProgressBarIndicatorsBy);
        //Verify Exit Button is present
        takeover.verifyExitButtonOnStepX(currentStep, GlobalsWeb.takeoverExitButtonBy, LocaleWeb.OccupationInfo.cancelLabel);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                GlobalsWeb.takeoverPrimaryButtonBy,
                LocaleWeb.OccupationInfo.step1Confirm,
                LocaleWeb.OccupationInfo.step2Confirm,
                LocaleWeb.OccupationInfo.step3Confirm);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Print Button is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy, LocaleWeb.StopPayment.referenceNumberText);
    }

    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        takeover.verifyStepTextOnStepX(currentStep, GlobalsWeb.stepperProgressBarTextBy, LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    @Override
    public void clickOnTakeoverExitButton() throws Exception {
        takeover.clickOnExitButton();
    }

    @Override
    public void clickOnTakeoverEditButton() throws Exception {
        takeover.clickOnEditButton();
    }

    @Override
    public void clickOnTakeoverPrimaryButton() throws Exception {
        takeover.clickOnPrimaryButton();
    }

    @Override
    public void verifyConfirmCancellationComponents() throws Exception {
        takeover.verifyConfirmCancellationHeader(
                GlobalsWeb.takeoverConfirmCancellationHeaderBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationHeader);
        takeover.verifyConfirmCancellationInstructions(
                GlobalsWeb.takeoverConfirmCancellationInstructionsBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationInstructions);
        takeover.verifyConfirmCancellationLeaveButton(
                GlobalsWeb.takeoverConfirmCancellationLeaveButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationLeaveButtonText);
        takeover.verifyConfirmCancellationStayButton(
                GlobalsWeb.takeoverConfirmCancellationStayButtonBy,
                LocaleWeb.TakeoverThreeSteps.confirmCancellationStayButtonText);
    }

    @Override
    public void clickOnTakeoverStayButton() throws Exception {
        takeover.clickOnStayButton();
    }

    @Override
    public void clickOnTakeoverLeaveButton() throws Exception {
        takeover.clickOnLeaveButton();
    }

    @Override
    public void verifyFormComponents(int currentStep) throws Exception {
        verifyComponents(currentStep);
    }

    @Override
    public void userEntersValidDataToForm() throws Exception {
        fillData();
    }

    @Override
    public void verifyRequiredFieldValidation() throws Exception {
        verifyRequiredFields();
    }

    @Override
    public void verifyConfirmationDetails() throws Exception {
        verifyConfirmation();
    }

    @Override
    public void verifyDetailsBasedOnDataProvidedByUser() throws Exception {
        verifyDetails();
    }

    @Override
    public void verifyInitialView() throws Exception {
        Logger.logStep("Verify Edit your information Takeover on Step 1");
        takeover.getElementByInnerText(LocaleWeb.OccupationInfo.personalInfoHeader, false);
        takeover.getElementByInnerText(LocaleWeb.OccupationInfo.personalInfoBodyTxt, false);
        verifyElementText(fullNameLabelBy, LocaleWeb.OccupationInfo.fullNameLabel);
        verifyElementText(employmentStatusLabelBy, LocaleWeb.OccupationInfo.employmentStatusLabel);
    }

    @Override
    public void verifyEmploymentStatusInLineError() throws Exception {
        Logger.logStep("Verify Edit your information EmploymentStatusInLineError Step 1");
        waitForElementToPresentAndDisplayed(employmentStatusDrpDwnXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(employmentStatusDrpDwnXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.OccupationInfo.occupationMandatoryError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.OccupationInfo.occupationMandatoryError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyOccupationDetailMandatoryErrorLineError() throws Exception {
        Logger.logStep("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.OccupationInfo.occupationMandatoryError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.OccupationInfo.occupationMandatoryError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyOccupationDetailNotRepeatASingleCharacterInLineError() throws Exception {
        Logger.logStep("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.OccupationInfo.occupationDetailsSingleCharacterError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.OccupationInfo.occupationDetailsSingleCharacterError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyOccupationDetailRepeatValueSelectedInLineError() throws Exception {
        Logger.logStep("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.OccupationInfo.occupationDetailsRepeatedValueError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.OccupationInfo.occupationDetailsRepeatedValueError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyOccupationDetailOnlyIncludeLettersInLineError() throws Exception {
        Logger.logStep("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.OccupationInfo.occupationDetailsAlphaCharactersError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.OccupationInfo.occupationDetailsAlphaCharactersError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyOccupationDetailMinimumLengthInLineError() throws Exception {
        Logger.logStep("Verify Edit your information Occupation Detail In LineError Step 1");
        waitForElementToPresentAndDisplayed(occupationDetailsXpath, AutomationData.WAIT_TIME_60S);
        ElementInLineErrors dropDown = new ElementInLineErrors(occupationDetailsXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.OccupationInfo.occupationDetailsMinimumError));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.OccupationInfo.occupationDetailsMinimumError));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    /**
     * Select Employment Status Based on value provided
     *
     * @throws Exception
     */
    @Override
    public void selectEmploymentStatus(String employmentStatus) throws Exception {
        Logger.logStep("Selecting Employment Status");
        waitForElementToLoadBy(employmentStatusDrpDwnSelectXpath, AutomationData.WAIT_TIME_1S);
        selectDropdownByVisibleText(employmentStatusDrpDwnSelectXpath, employmentStatus, false);
        findElementBy(By.xpath(String.format("//option[contains(text(),\"%s\")]", employmentStatus))).click();
        Logger.logStep(String.format("Employment Status Selected as \"%s\")]", employmentStatus));
    }

    /**
     * Select Occupation Status Based on value provided
     *
     * @throws Exception
     */
    @Override
    public void selectOccupation(String occupation) throws Exception {
        Logger.logStep(String.format("Setting occupation as  '%s'", occupation));
        waitForElementToLoadBy(occupationDrpDwnSelectXpath, AutomationData.WAIT_TIME_1S);
        selectDropdownByVisibleText(occupationDrpDwnSelectXpath, occupation, true);
        Logger.logStep(String.format("Occupation Selected as \"%s\")]", occupation));
    }

    /**
     * Select Position Based on value provided
     *
     * @throws Exception
     */
    @Override
    public void selectPosition(String position) throws Exception {
        Logger.logStep(String.format("Setting position as  '%s'", position));
        waitForElementToLoadBy(positionDrpDwnIDSelectXpath, AutomationData.WAIT_TIME_1S);
        selectDropdownByVisibleText(positionDrpDwnIDSelectXpath, position, true);
        Logger.logStep(String.format("Position Selected as \"%s\")]", position));
    }

    @Override
    public void enterOccupationDetailsInput(String occupationDetails) throws Exception {
        Logger.logStep(String.format("Entering OccupationDetails as  '%s'", occupationDetails));
        ElementInLineErrors amountTxtBox = new ElementInLineErrors(occupationDetailsXpath);
        waitForElementToPresentAndDisplayed(occupationDetailsInputXpath, AutomationData.WAIT_TIME_30S);
        amountTxtBox.wipeOutText(occupationDetailsInputXpath, AutomationData.WAIT_TIME_20S);
        amountTxtBox.sendTextToInput(occupationDetailsInputXpath, occupationDetails, AutomationData.WAIT_TIME_20S);
    }

    /**
     * GetProfileInfoResponseAndStoreData
     *
     * @throws Exception
     */
    @Override
    public void getProfileInfoResponseAndStoreData() throws Exception {
        //Call GetProfileInfo API from bosGetProfileInfo;
        new BOS_GetProfileInfo().bosGetProfileInfo();
    }

    /**
     * Get Profile Info Response And Store Data
     *
     * @throws Exception
     */
    @Override
    public void verifyEachDropDownExistence() throws Exception {
        //GetInfoProfile Response is stored in "getProfileInfoResponse"
        List<Map<String, String>> occupations = BOS_GetProfileInfo.getProfileInfoResponse().jsonPath().getList("GetProfileInfoRs.BodyRs.occupations");
        //Select Employment status:Other than UnEmployed We can select any DropDown value
        setValidEmployment(LocaleWeb.OccupationInfo.retiredText);
        selectEmploymentStatus(getValidEmployment());
        // Loop through Each Occupation and its child element {Position and Occupation Detail Flag}
        for (var element : occupations) {
            //Getting Current Occupation:
            String currentOccupation = element.get(LocaleWeb.OccupationInfo.apiOccupationNaming);
            //Getting requireDescription boolean:
            boolean requireDescription = Boolean.valueOf(element.get("requireDescription"));
            //Getting positionMandatory boolean:
            boolean positionMandatory = Boolean.valueOf(element.get("positionMandatory"));
            //Trimming Few Spaces of Occupation to Match UI Value
            currentOccupation = currentOccupation.replaceAll("\\s+-\\s*", " - ");
            // One Occupation has invalid components like Gouvernement &#45; Haut fonctionnaire d&#39;un parti politique &#45; Non élu*
            // Matching with UI needs below to replacements
            currentOccupation = currentOccupation.replaceAll("&#45;", "-");
            currentOccupation = currentOccupation.replaceAll("&#39;", "'");
            //Logging status of Occupation values:
            Logger.logStep(String.format("Occupation as  '%s' requireDescription '%s'  positionMandatory '%s' ", currentOccupation, requireDescription, positionMandatory));
            //Select current Occupation:
            selectOccupation(currentOccupation);
            // If Position is true then OccupationDetails text will be hidden or not visible
            if (!requireDescription && !positionMandatory) //both false:`
            {
                Logger.logStep(String.format("Both Position DropDown and Occupation are not required for '%s'", currentOccupation));
                //Position drop down and Occupation Detail  shouldn't displayed
                assertFalse(isElementExists(positionDrpDwnIDSelectXpath), "Position DropDown Shouldn't be displayed for Occupation:" + currentOccupation);
                //Only  Text box will be displayed.
                assertFalse(isElementExists(occupationDetailsXpath), "Occupation Details Shouldn't be displayed for Occupation:" + currentOccupation);
            } else if (requireDescription) {
                Logger.logStep(String.format("Occupation Detail required for '%s' But not Position", currentOccupation));
                //Verify Occupation Description is visible
                assertTrue(isElementExists(occupationDetailsXpath), "Occupation Details Should be displayed for Occupation:" + currentOccupation);
                //Position drop down and Occupation Detail  shouldn't displayed
                assertFalse(isElementExists(positionDrpDwnIDSelectXpath), "Position DropDown Shouldn't be displayed for Occupation:" + currentOccupation);
            } else if (positionMandatory) {
                //From Position List, We are checking which Position has Occupation Details textfield.
                JSONObject positionListObject = new JSONObject(element);
                //From element map list, We Grab Position Object which contains Array of Position List.
                JSONArray positionArray = (JSONArray) positionListObject.get("position");
                //Loop through each position verify combinations
                Iterator eachPosition = positionArray.iterator();
                while (eachPosition.hasNext()) {
                    JSONObject positionInDetail = (JSONObject) eachPosition.next();
                    //Getting Position Name from current position list.
                    String positionName = (String) positionInDetail.get(LocaleWeb.OccupationInfo.apiOccupationNaming);
                    //Trimming space to match with UI element
                    positionName = positionName.replaceAll("\\s+", " ").trim();
                    selectPosition(positionName);
                    //For any position where requireDescription is true , getting and storing as boolean
                    requireDescription = Boolean.valueOf((String) positionInDetail.get("requireDescription"));
                    Logger.logStep(String.format("For '%s' OccupationDetail text box is '%s'", positionName, requireDescription));
                    if (requireDescription) {
                        waitForElementToLoadBy(occupationDetailsXpath, AutomationData.WAIT_TIME_10S);
                        assertTrue(isElementExists(occupationDetailsXpath), "Occupation Details Should be displayed for Occupation:" + currentOccupation);
                        //Setting Occupation and Position:Will be used in UI validation. ONE TIME ONLY
                        if (OccupationBase.getValidPosition() == "") {
                            Logger.logStep(String.format("Setting '%s' Into setter setValidPosition", positionName));
                            OccupationBase.setValidPosition(positionName);
                            Logger.logStep(String.format("Setting '%s' Into setter setValidOccupation ", currentOccupation));
                            OccupationBase.setValidOccupation(currentOccupation);
                        }
                    } else {
                        assertFalse(isElementExists(occupationDetailsXpath), "Occupation Details Shouldn't be displayed for :" + positionName);
                    }
                }
            }
        }
    }

    /**
     * Verify All Form Components Are Present for step 1
     *
     * @throws Exception
     */
    private void verifyComponents(int currentStep) throws Exception {
        switch (currentStep) {
            case 1:
                // To Verify all Components we need to change Employment status,Occupation,Position
                //Checking getValidOccupation and getValidPosition, if API failed to give response, We are manually using it.
                if (OccupationBase.getValidOccupation() == "") {
                    OccupationBase.setValidOccupation(LocaleWeb.OccupationInfo.validoccupationText);
                }
                if (OccupationBase.getValidPosition() == "") {
                    OccupationBase.setValidPosition(LocaleWeb.OccupationInfo.otherText);
                }
                if (OccupationBase.getValidEmployment() == "") {
                    //By default we select retired dropdown value:
                    OccupationBase.setValidEmployment(LocaleWeb.OccupationInfo.retiredText);
                }
                selectEmploymentStatus(OccupationBase.getValidEmployment());
                waitForElementToLoadBy(occupationDrpDwnXpath, AutomationData.WAIT_TIME_10S);
                selectOccupation(OccupationBase.getValidOccupation());
                waitForElementToLoadBy(positionDrpDwnIDXpath, AutomationData.WAIT_TIME_10S);
                selectPosition(OccupationBase.getValidPosition());
                waitForElementToLoadBy(occupationDetailsXpath, AutomationData.WAIT_TIME_10S);
                assertTrue(isElementExists(occupationDetailsXpath), "Occupation Details text box not displayed.");
                //Verifying Occupation,Position,OccupationDetails Labels.
                verifyElementText(occupationLabelBy, LocaleWeb.OccupationInfo.occupationLabel);
                verifyElementText(positionLabelBy, LocaleWeb.OccupationInfo.positionLabel);
                verifyElementText(occupationDetailsLabelBy, LocaleWeb.OccupationInfo.occupationDetailsLabel);
                break;
        }
        switch (currentStep) {
            case 2:
                //Verifying Personal Info,FullName, EmploymentStatus,Occupation,Position,OccupationDetails Labels and Values
                String occupationDetailedList[] = findElementByXpath(step2DetailsInfoLocXpath, AutomationData.WAIT_TIME_10S).getAttribute("innerText").split("\\n");
                Logger.logStep("Step2 Occupation List :" + String.join("\n", occupationDetailedList));
                assertEquals(occupationDetailedList[0], LocaleWeb.OccupationInfo.personalInfoHeader);
                assertEquals(occupationDetailedList[1], LocaleWeb.OccupationInfo.fullNameLabel);
                assertEquals(occupationDetailedList[3], LocaleWeb.OccupationInfo.employmentStatusLabel);
                if (getValidEmployment().equals(LocaleWeb.OccupationInfo.unEmployedText)) {
                    // No Occupation label,Position label,Occupation Details
                    Logger.logStep(String.join("\n", occupationDetailedList));
                    assertEquals(occupationDetailedList.length, 5, "Expected Personal info,Full name, Employment status, However found more values");
                } else {
                    // Employment is not Unemployed.
                    for (int i = 0; i < occupationDetailedList.length; i++) {
                        if (occupationDetailedList[i].equals(LocaleWeb.OccupationInfo.fullNameLabel)) {
                            assertNotNull(occupationDetailedList[i + 1].trim(), String.format("Expected %s as a value But Actual is '%s'", LocaleWeb.OccupationInfo.fullNameLabel, occupationDetailedList[i + 1]));
                        } else if (occupationDetailedList[i].equals(LocaleWeb.OccupationInfo.occupationLabel)) {
                            assertEquals(occupationDetailedList[i + 1], OccupationBase.getValidOccupation(), String.format("Expected %s as '%s' But Actual  is '%s'", LocaleWeb.OccupationInfo.occupationLabel, occupationDetailedList[i + 1], OccupationBase.getValidOccupation()));
                        } else if (occupationDetailedList[i].equals(LocaleWeb.OccupationInfo.positionLabel)) {
                            assertEquals(occupationDetailedList[i + 1], OccupationBase.getValidPosition(), String.format("Expected %s as '%s' But Actual  is '%s'", LocaleWeb.OccupationInfo.positionLabel, occupationDetailedList[i + 1], OccupationBase.getValidPosition()));
                        } else if (occupationDetailedList[i].equals(LocaleWeb.OccupationInfo.occupationDetailsLabel)) {
                            assertEquals(occupationDetailedList[i + 1], OccupationBase.getValidDescription(), String.format("Expected %s as '%s' But Actual  is '%s'", LocaleWeb.OccupationInfo.occupationDetailsLabel, occupationDetailedList[i + 1], OccupationBase.getValidDescription()));
                        }
                    }
                }
                break;
        }
    }

    /**
     * Fill Data To Form On Step 1 Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void fillData() throws Exception {
        //TODO:UI Changes Pending.
        throw new Exception("UI Changes Pending.");
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        //TODO:UI Changes Pending.
        throw new Exception("UI Changes Pending.");
    }

    /**
     * Verify Step 3 Confirmation Components Are Present Based On User Provided Data
     *
     * @throws Exception
     */
    private void verifyConfirmation() throws Exception {
        //TODO:UI Changes Pending.
        throw new Exception("UI Changes Pending.");
    }

    /**
     * Verify Step 2 Details Components Are Present Based On User Provided Data
     *
     * @throws Exception
     */
    private void verifyDetails() throws Exception {
        //TODO:UI Changes Pending.
        throw new Exception("UI Changes Pending.");
    }
}