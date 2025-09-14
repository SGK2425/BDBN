package com.quantum.steps.ui.manageProfile.yourInformationEdit.physicalAddressEdit;

import com.quantum.interfaces.PhysicalAddressInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.profileReview.BOS_GetProfileInfo;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.testng.Assert.assertTrue;

public abstract class PhysicalAddressBase extends PageObject_Base implements PhysicalAddressInterface {

    private List<Takeover> takeovers =
            List.of(new Takeover(By.xpath("//app-edit-physical-address-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-edit-physical-address-step1//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-edit-physical-address-step2//div[contains(@class,'inline-takeover')]"), 3),
                    new Takeover(By.xpath("//app-edit-physical-address-step3//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> titleBys =
            List.of(By.xpath(".//*[@id='edit-physical-address-step1-takeover-title']"),
                    By.xpath(".//*[@id='edit-physical-address-step1-takeover-title']"),
                    By.xpath(".//*[@id='edit-physical-address-step2-takeover-title']"),
                    By.xpath(".//*[@id='edit-physical-address-step3-takeover-title']"));


    private static List<By> exitButtonBys =
            List.of(By.xpath(".//*[@id='edit-physical-address-step1-takeover-bottom-link']//button"),
                    By.xpath(".//*[@id='edit-physical-address-step1-takeover-bottom-link']//button"),
                    By.xpath(".//*[@id='edit-physical-address-step2-takeover-bottom-link']//button"),
                    By.xpath(".//*[@id='edit-physical-address-step3-takeover-bottom-link']//button"));

    private static List<By> primaryButtonBys =
            List.of(By.xpath(".//*[@id='edit-physical-address-step1-takeover-primary-button']//button"),
                    By.xpath(".//*[@id='edit-physical-address-step1-takeover-primary-button']//button"),
                    By.xpath(".//*[@id='edit-physical-address-step2-takeover-primary-button']//button"),
                    By.xpath(".//*[@id='edit-physical-address-step3-takeover-primary-button']//button"));

    private static List<By> confirmCancellationHeaderBys =
            List.of(By.xpath("//*[@id='edit-physical-address-step2-takeover-banner']//h2"),
                    By.xpath("//*[@id='edit-physical-address-step2-takeover-banner']//h2"),
                    By.xpath("//*[@id='edit-physical-address-step2-takeover-banner']//h2"),
                    By.xpath("//*[@id='edit-physical-address-step2-takeover-banner']//h2"));

    private static List<By> confirmCancellationInstructionsBys =
            List.of(By.xpath("//*[@id='edit-physical-address-step2-takeover-banner']//*[contains(@class, 'dismiss-body')]"),
                    By.xpath("//*[@id='edit-physical-address-step2-takeover-banner']//*[contains(@class, 'dismiss-body')]"),
                    By.xpath("//*[@id='edit-physical-address-step2-takeover-banner']//*[contains(@class, 'dismiss-body')]"),
                    By.xpath("//*[@id='edit-physical-address-step2-takeover-banner']//*[contains(@class, 'dismiss-body')]"));

    private static List<By> confirmCancellationLeaveButtonBys =
            List.of(By.xpath("//*[@id='edit-physical-address-step1-takeover-banner-primary-button']//span[2]"),
                    By.xpath("//*[@id='edit-physical-address-step1-takeover-banner-primary-button']//span[2]"),
                    By.xpath("//*[@id='edit-physical-address-step2-takeover-banner-primary-button']//span[2]"),
                    By.xpath("//*[@id='edit-physical-address-step3-takeover-banner-primary-button']//span[2]"));

    private static List<By> confirmCancellationStayButtonBys =
            List.of(By.xpath("//*[@id='edit-physical-address-step1-takeover-banner-secondary-button']//span[2]"),
                    By.xpath("//*[@id='edit-physical-address-step1-takeover-banner-secondary-button']//span[2]"),
                    By.xpath("//*[@id='edit-physical-address-step2-takeover-banner-secondary-button']//span[2]"),
                    By.xpath("//*[@id='edit-physical-address-step3-takeover-banner-secondary-button']//span[2]"));

    // Takeover progress bar locators
    private static List<By> stepLabelBys =
            List.of(By.id("edit-physical-address-step1-takeover-stepper-step-label"),
                    By.id("edit-physical-address-step1-takeover-stepper-step-label"),
                    By.id("edit-physical-address-step2-takeover-stepper-step-label"),
                    By.id("edit-physical-address-step3-takeover-stepper-step-label"));

    private static List<By> stepNameBys =
            List.of(By.id("edit-physical-address-step1-takeover-stepper-step-name"),
                    By.id("edit-physical-address-step1-takeover-stepper-step-name"),
                    By.id("edit-physical-address-step2-takeover-stepper-step-name"),
                    By.id("edit-physical-address-step3-takeover-stepper-step-name"));

    //Additional locators
    private static By step3PrintButtonBy = By.id("update-physical-address-print-button");
    private static By step3ReferenceNumberLabelBy = By.xpath("//app-edit-physical-address-step3//*[contains(@class,'fdc-body2 granite')]");

    // Physical Address locators
    private static final By streetNumberFdcInputXpath = By.xpath(String.format("//form//*[@id='edit-physical-address-street-number']"));
    private static final By streetNameFdcInputXpath = By.xpath(String.format("//form//*[@id='edit-physical-address-street-name']"));
    private static final By otherDescriptionFdcInputXpath = By.xpath(String.format("//form//*[@id='edit-physical-address-description']"));
    private static final By cityFdcInputXpath = By.xpath(String.format("//form//*[@id='edit-physical-address-city']"));
    private static final By postalCodeFdcInputXpath = By.xpath(String.format("//form//*[@id='edit-physical-address-postal-code']"));
    private static final By provinceFdcDrpDwnIDSelectXpath = By.xpath(String.format("//fdc-dropdown[@id='province']"));
    private static final By aptNumberFdcInputXpath= By.xpath(String.format("//form//*[@id='edit-physical-address-unit-number']"));
    private static final By streetNumberXpath = By.xpath(String.format("//form//*[starts-with(@id,'edit-physical-address-street-number-input')]"));
    private static final By streetNameXpath = By.xpath(String.format("//form//*[starts-with(@id,'edit-physical-address-street-name-input')]"));
    private static final By otherDescriptionXpath = By.xpath(String.format("//form//*[starts-with(@id,'edit-physical-address-description-input')]"));
    private static final By aptUnitDropDownXpath = By.xpath("//*[@id='edit-physical-address-unit-type']//select");
    private static final By aptNumberXpath= By.xpath("//fdc-input[@id='edit-physical-address-unit-number']//input");
    private static final By cityXpath = By.xpath(String.format("//form//*[starts-with(@id,'edit-physical-address-city-input')]"));
    private static final By postalCodeXpath = By.xpath(String.format("//form//*[starts-with(@id,'edit-physical-address-postal-code-input')]"));
    private static final By provinceDrpDwnIDSelectXpath = By.xpath(String.format("//fdc-dropdown[starts-with(@id,'province')]//select"));
    private static final By topNotificationErrHeader = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.PhysicalAddress.topNotificationErrHeader));
    private static final By topNotificationErrBody = By.xpath(String.format(".//*[contains(text(),'%s')]",LocaleWeb.PhysicalAddress.topNotificationErrBody));


    //My Profile data for Valid flow
    private static String streetNumber = "28";
    private static String streetName = "KAMLOOPS DRIVE";
    private static String description = "AIRPORT ROAD";
    private static String city = "BRAMPTON";
    private static String postalCode = "L6R2X6";
    private static String prohibitedValue = "PO BOX";
    private static String specialChar = "@#$^-'!";



    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(titleBys.get(currentStep), LocaleWeb.PhysicalAddress.editPhysicalAddressTitle);

        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                stepNameBys.get(currentStep),
                new String[]{
                        LocaleWeb.PhysicalAddress.stepOneProgressBarTitle,
                        LocaleWeb.PhysicalAddress.stepTwoProgressBarTitle,
                        LocaleWeb.PhysicalAddress.stepThreeProgressBarTitle
                });

        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(currentStep,
                stepLabelBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);

        //Verify the Progress Bar
        takeover.verifyProgressBarOnStepX(currentStep,
                GlobalsWeb.stepperProgressBarIndicatorsBy);

        //Verify Exit Button is present
        takeover.verifyExitButtonOnStepX(currentStep,
                exitButtonBys.toArray(new By[exitButtonBys.size()]),
                new String[]{
                        LocaleWeb.PhysicalAddress.exitButton,
                        LocaleWeb.PhysicalAddress.exitButton,
                        LocaleWeb.PhysicalAddress.exitButton,
                        LocaleWeb.PhysicalAddress.exitButton
                },
                true);

        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                primaryButtonBys.toArray(new By[primaryButtonBys.size()]),
                new String[]{
                        LocaleWeb.PhysicalAddress.stepOneprimaryButton,
                        LocaleWeb.PhysicalAddress.stepOneprimaryButton,
                        LocaleWeb.PhysicalAddress.stepTwoprimaryButton,
                        LocaleWeb.PhysicalAddress.stepThreeprimaryButton
                },
                true);

        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);

        //Verify Reference Number is present
        takeover.verifyReferenceNumberOnStepX(currentStep, step3ReferenceNumberLabelBy, LocaleWeb.PhysicalAddress.stepThreeRefNo);
    }

    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        takeovers.get(currentStep).verifyStepTextOnStepX(currentStep,
                stepLabelBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    @Override
    public void clickOnTakeoverPrimaryButton(int currentStep) throws Exception {
        Thread.sleep(3000);
        Logger.logAction(String.format("Passing the current step '%s' to click on Primary button", currentStep));
        takeovers.get(currentStep).clickOnPrimaryButton(primaryButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverExitButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnExitButton(exitButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverStayButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnStayButton(confirmCancellationStayButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverLeaveButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnLeaveButton(confirmCancellationLeaveButtonBys.get(currentStep));
    }

    @Override
    public void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception {
        if (checkForOpen) {
            assertTrue(takeovers.get(0).isModalOpen(AutomationData.WAIT_TIME_60S), "Takeover has not opened");
        }
        else {
            for (int i = 0; i < takeovers.size(); i++) {
                Logger.logComment(String.format("Try exiting takeover from step (%s)", i));
                takeovers.get(i)
                        .exitInAnyCase(confirmCancellationLeaveButtonBys.get(i),
                                exitButtonBys.get(i),
                                primaryButtonBys.get(i));
            }
        }
    }

    @Override
    public void verifyConfirmCancellationComponents(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);
        waitForElementToPresentAndDisplayed(confirmCancellationHeaderBys.get(currentStep),AutomationData.WAIT_TIME_60S);
        takeover.verifyConfirmCancellationHeader(
                confirmCancellationHeaderBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationHeader);
        takeover.verifyConfirmCancellationInstructions(
                confirmCancellationInstructionsBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationInstructions);
        takeover.verifyConfirmCancellationLeaveButton(
                confirmCancellationLeaveButtonBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationLeaveButtonText);
        takeover.verifyConfirmCancellationStayButton(
                confirmCancellationStayButtonBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationStayButtonText);
    }

    @Override
    public void verifyAllLabelsAndContent(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        //Personal Info Labels and Copy text
        takeover.getElementByInnerText(LocaleWeb.PhysicalAddress.editPhysicalAddressTitle, true);
        takeover.getElementByInnerText(LocaleWeb.PhysicalAddress.editPhysicalAddressHeaderDes, true);
        takeover.getElementByInnerText(LocaleWeb.PhysicalAddress.editPhysicalAddressBodyDes, true);
        takeover.getElementByInnerText(LocaleWeb.PhysicalAddress.editPhysicalAddressLabelInfoText, true);

        //Current Physical Address Labels and Copy text
        takeover.getElementByInnerText(LocaleWeb.PhysicalAddress.streetNumberLabel, false);
        takeover.getElementByInnerText(LocaleWeb.PhysicalAddress.streetNameLabel, false);
        takeover.getElementByInnerText(LocaleWeb.PhysicalAddress.aptUnitTypeLabel, false);
        takeover.getElementByInnerText(LocaleWeb.PhysicalAddress.cityLabel, false);
        takeover.getElementByInnerText(LocaleWeb.PhysicalAddress.provinceLabel, false);
        takeover.getElementByInnerText(LocaleWeb.PhysicalAddress.postalCodeLabel, false);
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

    @Override
    public void userEntersValidDataToPhysicalAddressTakeOverForm(int currentStep) throws Exception {

        Takeover takeover = takeovers.get(currentStep);
        String takeoverContent = takeover.getContent();

        switch (currentStep) {
            case 1:

                // Enter Street Number
                clearAndSendKeysToTextBox(streetNumberXpath, streetNumber, 10);
                // Enter Street Name
                clearAndSendKeysToTextBox(streetNameXpath, streetName, 40);
                // Enter Other Description
                clearAndSendKeysToTextBox(otherDescriptionXpath, description, 40);
                // Select value in Apt Unit from dropdown
                selectDropdownByVisibleText(aptUnitDropDownXpath, LocaleWeb.PhysicalAddress.selectOneAptDropDown, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.PhysicalAddress.selectOneAptDropDown));
                // Enter City
                clearAndSendKeysToTextBox(cityXpath, city, 30);
                // Select Province from dropdown
                selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.PhysicalAddress.province, true);
                Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.PhysicalAddress.province));
                // Enter Postal Code
                clearAndSendKeysToTextBox(postalCodeXpath, postalCode, 10);

                break;
        }
        switch (currentStep) {
            case 2:
                //Verifying entered Address is same on Step-2
                String streetNumberAndName = streetNumber + " " + streetName;
                takeover.getElementByInnerText(streetNumberAndName, false);
                takeover.getElementByInnerText(city, false);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, postalCode);
                break;
        }
        switch (currentStep) {
            case 3:
                //Verifying takeover confirmation page on Step-3
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PhysicalAddress.stepThreeSuccess);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PhysicalAddress.stepThreeBodyDes);
                verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PhysicalAddress.stepThreeRefNo);

                break;
        }
    }

    @Override
    public void verifyPhysicalAddressInLineError() throws Exception {
        Logger.logComment("Verify Inline error for Edit Physical Address StreetNumberInLineError Step 1");
        waitForElementToPresentAndDisplayed(streetNumberFdcInputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors inputStreetNumber = new ElementInLineErrors(streetNumberFdcInputXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.PhysicalAddress.inlineErrorStreenNameNumberAndDes));
        List<String> errorTabTextStreetNumber = new ArrayList<>(Collections.singletonList(LocaleWeb.PhysicalAddress.inlineErrorStreenNameNumberAndDes));
        inputStreetNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetNumber, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetNumber));

        Logger.logComment("Verify Inline error for Edit Physical Address StreetNameInLineError Step 1");
        waitForElementToPresentAndDisplayed(streetNameFdcInputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors inputStreetName = new ElementInLineErrors(streetNameFdcInputXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.PhysicalAddress.inlineErrorStreenNameNumberAndDes));
        List<String> errorTabTextStreetName = new ArrayList<>(Collections.singletonList(LocaleWeb.PhysicalAddress.inlineErrorStreenNameNumberAndDes));
        inputStreetName.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetName, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetName));

        Logger.logComment("Verify Inline error for Edit Physical Address Other Description Step 1");
        waitForElementToPresentAndDisplayed(otherDescriptionFdcInputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors inputOtherDes = new ElementInLineErrors(otherDescriptionFdcInputXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.PhysicalAddress.inlineErrorStreenNameNumberAndDes));
        List<String> errorTabTextOtherDes = new ArrayList<>(Collections.singletonList(LocaleWeb.PhysicalAddress.inlineErrorStreenNameNumberAndDes));
        inputOtherDes.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextOtherDes, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextOtherDes));

        Logger.logComment("Verify Inline error for Edit Physical Address City Step 1");
        waitForElementToPresentAndDisplayed(cityFdcInputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors inputCity = new ElementInLineErrors(cityFdcInputXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.PhysicalAddress.inlineErrorCity));
        List<String> errorTabTextCity = new ArrayList<>(Collections.singletonList(LocaleWeb.PhysicalAddress.inlineErrorCity));
        inputCity.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextCity, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextCity));

        Logger.logComment("Verify Inline error for Edit Physical Address Province Step 1");
        waitForElementToPresentAndDisplayed(provinceFdcDrpDwnIDSelectXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors inputProvince = new ElementInLineErrors(provinceFdcDrpDwnIDSelectXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.PhysicalAddress.inlineErrorProvince));
        List<String> errorTabTextProvince = new ArrayList<>(Collections.singletonList(LocaleWeb.PhysicalAddress.inlineErrorProvince));
        inputProvince.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextProvince, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextProvince));

        Logger.logComment("Verify Inline error for Edit Physical Address Postal Code Step 1");
        waitForElementToPresentAndDisplayed(postalCodeFdcInputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors inputPostalCode = new ElementInLineErrors(postalCodeFdcInputXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.PhysicalAddress.inlineErrorPostalCode));
        List<String> errorTabTextPostalCode = new ArrayList<>(Collections.singletonList(LocaleWeb.PhysicalAddress.inlineErrorPostalCode));
        inputPostalCode.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextPostalCode, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextPostalCode));
    }

    @Override
    public void clearAllFieldsOnPhysicalAddressTakeOver() throws Exception {
        Logger.logAction("Clearing all input fields and dropdowns to check inline Errors");
        // Clear Street Number
        clearTextBox(streetNumberXpath, 10);
        // Clear Street Name
        clearTextBox(streetNameXpath, 30);
        // Clear City
        clearTextBox(otherDescriptionXpath, 30);
        // Clear City
        clearTextBox(cityXpath, 30);
        // Clear Apt Unit from dropdown
        selectDropdownByVisibleText(aptUnitDropDownXpath, LocaleWeb.PhysicalAddress.selectOneAptDropDown, true);
        Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.PhysicalAddress.selectOneAptDropDown));
        // Clear Province from dropdown
        selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.PhysicalAddress.selectOneProvinceDropDown, true);
        Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.PhysicalAddress.selectOneProvinceDropDown));
        // Clear Postal Code
        clearTextBox(postalCodeXpath, 10);
    }

    @Override
    public void verifyInlineErrorWhenStreetNameProvided() throws Exception {
        Logger.logAction("Enter Street name and verify Inline error for Street Number and Other Description fields");
        // Enter Street Name
        clearAndSendKeysToTextBox(streetNameXpath, streetName, 40);

        Logger.logComment("Verify Inline error for Edit Physical Address StreetNumberInLineError Step 1");
        waitForElementToPresentAndDisplayed(streetNumberFdcInputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors inputStreetNumber = new ElementInLineErrors(streetNumberFdcInputXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.PhysicalAddress.inlineErrorStreetNumberAndDes));
        List<String> errorTabTextStreetNumber = new ArrayList<>(Collections.singletonList(LocaleWeb.PhysicalAddress.inlineErrorStreetNumberAndDes));
        inputStreetNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetNumber, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetNumber));
    }

    @Override
    public void verifyInlineErrorWhenStreetNumberProvided() throws Exception {
        Logger.logAction("Enter Street Number and verify Inline error for Street Name fields");
        // Enter Street Number
        clearAndSendKeysToTextBox(streetNumberXpath, streetNumber, 10);

        Logger.logComment("Verify Inline error for Edit Physical Address StreetNameInLineError Step 1");
        waitForElementToPresentAndDisplayed(streetNameFdcInputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors inputStreetName = new ElementInLineErrors(streetNameFdcInputXpath);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.PhysicalAddress.inlineErrorStreetName));
        List<String> errorTabTextStreetName = new ArrayList<>(Collections.singletonList(LocaleWeb.PhysicalAddress.inlineErrorStreetName));
        inputStreetName.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetName, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetName));
    }

    @Override
    public void userEntersProhibitedValueOnPhysicalAddressTakeOver(String fieldName) throws Exception{
        Logger.logAction("Enter prohibited value in Street Name field and valid values in other physical address fields");
        switch (fieldName.toUpperCase()){
            case "STREETNAME":
                Logger.logComment(String.format("Enter prohibited value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(streetNameXpath, prohibitedValue, 40);
                break;
            case "STREETNUMBER":
                Logger.logComment(String.format("Enter prohibited value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(streetNumberXpath, prohibitedValue, 10);
                break;
            case "OTHERDESCRIPTION":
                Logger.logComment(String.format("Enter prohibited value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(otherDescriptionXpath, prohibitedValue, 40);
                break;
            case "CITY":
                Logger.logComment(String.format("Enter prohibited value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(cityXpath, prohibitedValue, 30);
                break;
            case "APTNUMBER":
                selectDropdownByVisibleText(aptUnitDropDownXpath, LocaleWeb.PhysicalAddress.aptType, true);
                Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.PhysicalAddress.aptType));
                Logger.logComment(String.format("Enter prohibited value in '%s' input field", fieldName));
                clearAndSendKeysToTextBox(aptNumberXpath, prohibitedValue, 10);
            default:
                Logger.logComment("Please Enter a proper Input Field name to execute the action");
        }
    }

    @Override
    public void clearInputFieldOnPhysicalAddressTakeover(String fieldName)throws Exception {
        switch (fieldName.toUpperCase()) {
            case "STREETNAME":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                value:clearAndSendKeysToTextBox(streetNameXpath, streetName, 40);
                break;

            case "STREETNUMBER":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearAndSendKeysToTextBox(streetNumberXpath, streetNumber, 10);
                break;

            case "CITY":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearAndSendKeysToTextBox(cityXpath, city, 10);
                break;

            case "OTHERDESCRIPTION":
                Logger.logComment(String.format("Clearing '%s' input field", fieldName));
                clearAndSendKeysToTextBox(otherDescriptionXpath,description, 10);
                break;

            default:
                throw new Exception("Please Enter the proper Input field name to execute the process");
        }
    }

    @Override
    public void verifyTopNotificationErrorBannerOnPhysicalAddressTakeOver() throws Exception{
        Logger.logComment("Validating the top notification error");
        waitForElementToPresentAndDisplayed(topNotificationErrHeader, AutomationData.WAIT_TIME_30S);
        accountSummary.verifyTextByLocatorAndExpectedText(topNotificationErrHeader,LocaleWeb.PhysicalAddress.topNotificationErrHeader);
        accountSummary.verifyTextByLocatorAndExpectedText(topNotificationErrBody,LocaleWeb.PhysicalAddress.topNotificationErrBody);
    }

  @Override
  public void userEntersInvalidValueOnPhysicalAddressTakeover()throws Exception{
     //Enter Invalid Street Number
      clearAndSendKeysToTextBox(streetNumberXpath, specialChar, 10);
      // Enter Invalid Street Name
      clearAndSendKeysToTextBox(streetNameXpath, specialChar, 40);
      // Enter Other Description
      clearAndSendKeysToTextBox(otherDescriptionXpath, specialChar, 40);
      // Select value in Apt Unit from dropdown and enter Invalid apt number
      selectDropdownByVisibleText(aptUnitDropDownXpath, LocaleWeb.PhysicalAddress.aptType, true);
      Logger.logComment(String.format("Apt/Unit Selected as \"%s\")]", LocaleWeb.PhysicalAddress.aptType));
      clearAndSendKeysToTextBox(aptNumberXpath,specialChar,10);
      // Enter Invalid City
      clearAndSendKeysToTextBox(cityXpath, specialChar, 30);
      // Select Province from dropdown
      selectDropdownByVisibleText(provinceDrpDwnIDSelectXpath, LocaleWeb.PhysicalAddress.province, true);
      Logger.logComment(String.format("Province Selected as \"%s\")]", LocaleWeb.PhysicalAddress.province));
      // Enter Invalid Postal Code
      clearAndSendKeysToTextBox(postalCodeXpath, specialChar, 10);
  }

  @Override
    public void verifyInvalidInLineErrorPhysicalAddressTakeover() throws Exception{
      Logger.logAction("Verify Invalid input Inline Error for Physical Address Takeover");

      Logger.logComment("Verify Physical Address Takeover Invalid values InLineError for Street Number");
      waitForElementToPresentAndDisplayed(streetNumberFdcInputXpath, AutomationData.WAIT_TIME_60S);
      ElementInLineErrors inputFieldStreetNumber = new ElementInLineErrors(streetNumberFdcInputXpath);
      Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidStreetNumberInlineError));
      List<String> errorTabTextStreetNumber = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidStreetNumberInlineError));
      inputFieldStreetNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetNumber, AutomationData.WAIT_TIME_20S,
              String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetNumber));

      Logger.logComment("Verify Physical Address Takeover Invalid values InLineError for Street Name");
      waitForElementToPresentAndDisplayed(streetNameFdcInputXpath, AutomationData.WAIT_TIME_60S);
      ElementInLineErrors inputFieldStreetName = new ElementInLineErrors(streetNameFdcInputXpath);
      Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidStreetNameInlineError));
      List<String> errorTabTextStreetName = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidStreetNameInlineError));
      inputFieldStreetName.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextStreetName, AutomationData.WAIT_TIME_20S,
              String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextStreetName));

      Logger.logComment("Verify Physical Address Takeover Invalid values InLineError for Apt Number");
      waitForElementToPresentAndDisplayed(aptNumberFdcInputXpath, AutomationData.WAIT_TIME_60S);
      ElementInLineErrors inputFieldAptUnit = new ElementInLineErrors(aptNumberFdcInputXpath);
      Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidAptUnitInlineError));
      List<String> errorTabTextAptUnit = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidAptUnitInlineError));
      inputFieldAptUnit.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextAptUnit, AutomationData.WAIT_TIME_20S,
              String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextAptUnit));

      Logger.logComment("Verify Physical Address Takeover Invalid values InLineError for Other Description");
      waitForElementToPresentAndDisplayed(otherDescriptionFdcInputXpath, AutomationData.WAIT_TIME_60S);
      ElementInLineErrors inputFieldOtherDescription = new ElementInLineErrors(otherDescriptionFdcInputXpath);
      Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidOtherDescriptionInlineError));
      List<String> errorTabTextOtherDescription = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidOtherDescriptionInlineError));
      inputFieldOtherDescription.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextOtherDescription, AutomationData.WAIT_TIME_20S,
              String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextOtherDescription));

      Logger.logComment("Verify Physical Address Accordion Invalid values InLineError for City");
      waitForElementToPresentAndDisplayed(cityFdcInputXpath, AutomationData.WAIT_TIME_60S);
      ElementInLineErrors inputFieldCity = new ElementInLineErrors(cityFdcInputXpath);
      Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidCityInlineError));
      List<String> errorTabTextCity = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidCityInlineError));
      inputFieldCity.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextCity, AutomationData.WAIT_TIME_20S,
              String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextCity));

      Logger.logComment("Verify Physical Address Accordion Invalid values InLineError for Postal Code");
      waitForElementToPresentAndDisplayed(postalCodeFdcInputXpath, AutomationData.WAIT_TIME_60S);
      ElementInLineErrors inputFieldPostalCode = new ElementInLineErrors(postalCodeFdcInputXpath);
      Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.YourInfo.invalidPostalCodeInlineError));
      List<String> errorTabTextPostalCode = new ArrayList<>(Collections.singletonList(LocaleWeb.YourInfo.invalidPostalCodeInlineError));
      inputFieldPostalCode.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextPostalCode, AutomationData.WAIT_TIME_20S,
              String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextPostalCode));

  }
}
