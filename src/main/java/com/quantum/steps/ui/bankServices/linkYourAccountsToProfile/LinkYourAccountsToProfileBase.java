package com.quantum.steps.ui.bankServices.linkYourAccountsToProfile;

import com.quantum.interfaces.LinkAccountsToProfileInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.OverlayBanner;
import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.testng.Assert.*;
import static org.testng.Assert.assertTrue;

public abstract class LinkYourAccountsToProfileBase extends PageObject_Base implements LinkAccountsToProfileInterface {

    ThreadLocal<List<String>> acctTypes = new ThreadLocal<>();
    ThreadLocal<List<String>> acctNumbers = new ThreadLocal<>();
    ThreadLocal<String> textArea = new ThreadLocal<>();

    // Bank Services - cards
    private final By bankServicesMainContentBy = By.id("mainContent");
    private final By linkAccountToProfileCardHeaderBy = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.LinkYourProfile.linkAccountsToYourProfileCardHeaderText));
    private final By linkAccountToProfileCardBodyBy = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.LinkYourProfile.linkAccountsToYourProfileCardBodyText));


    // Link Account to your profile page
    private OverlayBanner ob = null;
    private final By linkYourAccountsPage1 = By.xpath(".//*[@class='inline-takeover']");
    private final By linkYourAccountsPage1HeaderBy = By.id("add-retail-accounts-step1-takeover-title");
    private final By linkYourAccountsPage1Step1LabelBy = By.id("add-retail-accounts-step1-takeover-stepper-step-label");
    private final By linkYourAccountsPage1Step1DetailsBy = By.id("add-retail-accounts-step1-takeover-stepper-step-name");
    private final By linkYourAccountsPage1Step1Stepper1By = By.id("add-retail-accounts-step1-takeover-stepper-1-stepper-item");
    private final By linkYourAccountsPage1Step1Stepper2By = By.id("add-retail-accounts-step1-takeover-stepper-2-stepper-item");
    private final By linkYourAccountsPage1Step1Stepper3By = By.id("add-retail-accounts-step1-takeover-stepper-3-stepper-item");
    private final By linkYourAccountsPage1TakeOverSeparatorBy = By.xpath(".//*[@class='takeover-separator']");
    private final By linkYourAccountsPage1BodyTitle1By = By.xpath(".//*[@class='mb-16p fdc-fdc-body1']");
    private final By linkYourAccountsPage1BodyTitle2By = By.xpath(".//*[@class='fdc-body2 granite mb-16p']");

    private final By linkYourAccountsPage1BodyAcctLabelBy = By.xpath(".//*[@class='fdc-title1 mb-16p']");

    private final By linkYourAccountsPage1BodyAcctTypeDropDownBy = By.xpath(".//fdc-dropdown[@name='accountType']");
    private final By linkYourAccountsPage1BodyAcctTypeDropDownSelectBy = By.xpath(".//select");
    private final By linkYourAccountsPage1BodyAcctTypeDropDownErrorBy = By.xpath(".//fdc-inline-error");
    private final By linkYourAccountsPage1BodyAcctTypeLabelBy = By.xpath(".//*[@class='form-field__label ng-star-inserted']");

    private final By linkYourAccountsPage1BodyAcctNumberFDCInputBy = By.xpath(".//fdc-input[@formcontrolname='accountNumber']");
    private final By linkYourAccountsPage1BodyAcctNumberLabelBy = By.xpath(".//*[@class='form-field__label ng-star-inserted']");
    private final By linkYourAccountsPage1BodyAcctNumberInputBy = By.xpath(".//input");
    private final By linkYourAccountsPage1BodyAcctNumberInputErrorBy = By.xpath(".//fdc-inline-error");

    private final By linkYourAccountsPage1BodyAddAccountBtnIconBy = By.xpath(".//fdc-icon[@class='ai-center fdc-flex ng-star-inserted']//span[@class='icon medium blue enclosed-add']");
    private final By linkYourAccountsPage1BodyAddAccountBtnBy = By.xpath(".//fdc-button[@id='lra-step1-add-another-retail-account']//span[@class='ml-4p ng-star-inserted']");

    private final By linkYourAccountsPage1BodyRemoveAcctIconBy = By.xpath(".//fdc-icon[@class='fdc-flex ai-center ng-star-inserted']//span[@class='icon medium blue trash']");
    private final By linkYourAccountsPage1BodyRemoveAcctBtnBy = By.xpath(".//fdc-button//*[@class='ml-4p ng-star-inserted']");

    private final By linkYourAccountsPage1BodyDetailsLabelBy = By.xpath(".//fdc-text-area//label");
    private final By linkYourAccountsPage1BodyDetailsBy = By.xpath(".//fdc-text-area//textarea");
    private final By linkYourAccountsPage1BodyDetailsMessageBy = By.xpath(".//fdc-text-area//*[@class='assistive-text-container']");

    private final By cancelPage1BodyBtnBy = By.id("add-retail-accounts-step1-takeover-bottom-link-text");
    private final By continuePage1BodyBtnBy = By.id("add-retail-accounts-step1-takeover-primary-button-text");

    // page 2
    private final By linkYourAccountsPage2 = By.xpath(".//*[@class='inline-takeover']");
    private final By linkYourAccountsPage2HeaderBy = By.id("lra-step2-takeover-title");
    private final By linkYourAccountsPage2Step1LabelBy = By.id("lra-step2-takeover-stepper-step-label");
    private final By linkYourAccountsPage2Step1DetailsBy = By.id("lra-step2-takeover-stepper-step-name");
    private final By linkYourAccountsPage2Step1Stepper1By = By.id("lra-step2-takeover-stepper-1-stepper-item");
    private final By linkYourAccountsPage2Step1Stepper2By = By.id("lra-step2-takeover-stepper-2-stepper-item");
    private final By linkYourAccountsPage2Step1Stepper3By = By.id("lra-step2-takeover-stepper-3-stepper-item");
    private final By linkYourAccountsPage2TakeOverSeparatorBy = By.xpath(".//*[@class='takeover-separator']");

    private final By linkYourAccountsPage2BodyLabel1By = By.xpath(".//*[@class='fdc-title1 mb-16p mt-40p ng-star-inserted']");
    private final By linkYourAccountsPage2BodyLabelsBy = By.xpath(".//*[@class='fdc-title1 mb-16p mt-8p ng-star-inserted']");
    private final By linkYourAccountsPage2BodyAccountTypesBy = By.xpath(".//*[@class='fdc-row ng-star-inserted']");
    private final By linkYourAccountsPage2BodyAccountNumbersBy = By.xpath(".//*[@class='fdc-row mt-24p ng-star-inserted']");
    private final By linkYourAccountsPage2BodyDetailsBy = By.xpath(".//*[@class='fdc-row mt-8p pb-56p ng-star-inserted']");

    // buttons second page
    private final By editPage2BodyBtnBy = By.id("lra-step2takeover-secondary-button-text");
    private final By updatePage2BodyBtnBy = By.id("lra-step2-takeover-primary-button-text");
    private final By cancelPage2BodyBtnBy = By.id("lra-step2-takeover-bottom-link-text");

    // page 3
    private final By linkYourAccountsPage3 = By.xpath(".//*[@class='inline-takeover']");
    private final By linkYourAccountsPage3HeaderBy = By.id("lra-step3-takeover-title");
    private final By linkYourAccountsPage3Step1LabelBy = By.id("lra-step3-takeover-stepper-step-label");
    private final By linkYourAccountsPage3Step1DetailsBy = By.id("lra-step3-takeover-stepper-step-name");
    private final By linkYourAccountsPage3Step1Stepper1By = By.id("lra-step3-takeover-stepper-1-stepper-item");
    private final By linkYourAccountsPage3Step1Stepper2By = By.id("lra-step3-takeover-stepper-2-stepper-item");
    private final By linkYourAccountsPage3Step1Stepper3By = By.id("lra-step3-takeover-stepper-3-stepper-item");
    private final By linkYourAccountsPage3TakeOverSeparatorBy = By.xpath(".//*[@class='takeover-separator']");
    private final By linkYourAccountsPage3Body = By.xpath(".//*[@class='fdc-col-8']");
    private final By linkYourAccountsPage3BodyPrint = By.xpath("//fdc-print-button[contains(@class,'no-print')]//a");
    private final By linkYourAccountsPage3OkayBtnBy = By.id("lra-step3-takeover-primary-button-text");
    private final By linkYourAccountsPage3BodySuccessIMG = By.xpath(".//*[@class='pull-right pr-32p']");

    //overlay Banner
    private final By linkYourAccountsPage1OverlayBannerBy = By.xpath("//fdc-overlay");
    private final By linkYourAccountsPage1OverlayBannerHeaderBy = By.id("link-retail-accounts-step1-takeover-banner-banner-header");
    private final By linkYourAccountsPage1OverlayBannerBodyBy = By.xpath(".//*[@class='dismiss-body fdc-body1']");
    private final By linkYourAccountsPage1OverlayBannerLeaveBtnBy = By.xpath(".//*[@class='mercury no-print tertiary small no-marg']");
    private final By linkYourAccountsPage1OverlayBannerStayBtnBy = By.xpath(".//*[@class='mercury no-print primary small no-marg']");

    //overlay Banner page2
    private final By linkYourAccountsPage2OverlayBannerBy = By.xpath("//fdc-overlay-banner");
    private final By linkYourAccountsPage2OverlayBannerHeaderBy = By.id("lra-step2-takeover-banner-banner-header");
    private final By linkYourAccountsPage2OverlayBannerBodyBy = By.xpath(".//*[@class='dismiss-body fdc-body1']");
    private final By linkYourAccountsPage2OverlayBannerLeaveBtnBy = By.xpath(".//*[@id='lra-step2-takeover-banner-secondary-button']//*[@class='ng-star-inserted']");
    private final By linkYourAccountsPage2OverlayBannerStayBtnBy = By.xpath(".//*[@id='lra-step2-takeover-banner-primary-button']//*[@class='mercury no-print primary small no-marg']");


    public List<String> getAcctTypes() {
        return acctTypes.get();
    }

    public void setAcctTypes(List<String> acctTypes) {
        this.acctTypes.set(acctTypes);
    }

    public List<String> getAcctNumbers() {
        return acctNumbers.get();
    }

    public void setAcctNumbers(List<String> acctNumbers) {
        this.acctNumbers.set(acctNumbers);
    }

    public String getTextArea() {
        return textArea.get();
    }

    public void setTextArea(String textArea) {
        this.textArea.set(textArea);
    }

    @Override
    public void userValidateAndClickOnLinkAccountsToYourProfile() throws Exception {
        WebElement linkAccountsCardHeaderElement = getElementChainedByAndTime(bankServicesMainContentBy, linkAccountToProfileCardHeaderBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsCardBodyElement = getElementChainedByAndTime(bankServicesMainContentBy, linkAccountToProfileCardBodyBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsCardHeaderElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfileCardHeaderText, true);
        verifyInnerText(linkAccountsCardBodyElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfileCardBodyText, true);
        linkAccountsCardHeaderElement.click();
    }

    @Override
    public void verifyLinkAccountsToYourProfilePageHeader() throws Exception {
        WebElement linkAccountsPage1HeaderElement = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1HeaderBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1LabelElement = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1Step1LabelBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1DetailsElement = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1Step1DetailsBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper1Element = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1Step1Stepper1By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper2Element = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1Step1Stepper2By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper3Element = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1Step1Stepper3By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1TakeOverSeparatorElement = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1TakeOverSeparatorBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage1HeaderElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1HeaderTXT, true);
        verifyInnerText(linkAccountsPage1Step1LabelElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfileStep1TXT, true);
        verifyInnerText(linkAccountsPage1Step1DetailsElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfileStep1DetailsTXT, true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper1Element, "class", "progress complete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper2Element, "class", "progress incomplete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper3Element, "class", "progress incomplete", true);
        Assert.assertTrue("Verify is separator is present on screen", linkAccountsPage1TakeOverSeparatorElement != null);
    }

    @Override
    public void verifyLinkAccountsToYourProfilePageBody() throws Exception {
        // check body titles
        WebElement linkAccountsPage1BodyTitle1Element = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyTitle1By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1BodyTitle2Element = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyTitle2By,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage1BodyTitle1Element, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1BodyTitle1TXT, true);
        verifyInnerText(linkAccountsPage1BodyTitle2Element, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1BodyTitle2TXT, true);

        // check accounts labels and verify that only one displayed
        List<WebElement> linkAccountsPage1BodyElements = getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyAcctLabelBy,
                AutomationData.WAIT_TIME_3S);
        assertTrue(common.isTextFromListElements(linkAccountsPage1BodyElements,
                LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountLabelTXT, true), "Verify if same text and index concatenated is present for account labels");
        assertTrue(1 == linkAccountsPage1BodyElements.size());

        linkAccountsPage1BodyElements = getElementsChainedByAndTime(linkYourAccountsPage1,
                new ByChained(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeLabelBy), AutomationData.WAIT_TIME_3S);
        assertTrue(common.isTextFromListElements(linkAccountsPage1BodyElements,
                LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountTypeLabelTXT, false), "Verify if same text is present for dropdown label");
        assertTrue(1 == linkAccountsPage1BodyElements.size(), "Verify if one label is initially present");

        linkAccountsPage1BodyElements = getElementsChainedByAndTime(linkYourAccountsPage1,
                new ByChained(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberLabelBy), AutomationData.WAIT_TIME_3S);
        assertTrue(common.isTextFromListElements(linkAccountsPage1BodyElements,
                LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountNumberLabelTXT, false), "Verify text label for input");
        assertTrue(1 == linkAccountsPage1BodyElements.size(), "Verify text label for input is only one");

        // verify DropDownValues
        List<String> accounts = common.getDropDownValues(new ByChained(linkYourAccountsPage1, linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownSelectBy),
                AutomationData.WAIT_TIME_3S);
        assertThat("Verify dropDown values", accounts, is(equalTo(Arrays.asList(LocaleWeb.LinkYourProfile.linkAccountsToYourProfileList))));

        // verify buttons add/remove are present
        WebElement addButtonIcon = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyAddAccountBtnIconBy,
                AutomationData.WAIT_TIME_3S);
        WebElement addButton = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyAddAccountBtnBy,
                AutomationData.WAIT_TIME_3S);
        assertNotNull(addButtonIcon, "Verify if button is present");
        assertNotNull(addButton, "Verify if button is present");
        verifyInnerText(addButton, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AddBtnTXT, true);
        // check if removed Button is not present
        WebElement removedButton = null;
        try {
            removedButton = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyRemoveAcctBtnBy,
                    AutomationData.WAIT_TIME_1S);
        } catch (Exception e) {
            assertNull(removedButton, "Verify if button is present");
        }
        // check details label
        WebElement detailsLabel = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyDetailsLabelBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(detailsLabel, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AddDetailsTXT, true);

        WebElement details = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyDetailsBy,
                AutomationData.WAIT_TIME_3S);
        assertNotNull(details, "Verify if details element is present");

        WebElement detailsLabelMessage = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyDetailsMessageBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(detailsLabelMessage, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AddDetailsMessageTXT, true);

        // buttons
        WebElement cancelBtn = getElementChainedByAndTime(linkYourAccountsPage1, cancelPage1BodyBtnBy,
                AutomationData.WAIT_TIME_3S);
        WebElement continueButton = getElementChainedByAndTime(linkYourAccountsPage1, continuePage1BodyBtnBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(cancelBtn, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1CancelBtnTXT, true);
        verifyInnerText(continueButton, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1ContinueBtnTXT, true);
    }

    @Override
    public void verifyLinkAccountsToYourProfilePageBodyExtended() throws Exception {
        // reveal all accounts and validate
        common.clickOnElementANumberOfTimes(linkYourAccountsPage1, linkYourAccountsPage1BodyAddAccountBtnIconBy, 3);
        List<WebElement> addButton = getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyAddAccountBtnIconBy,
                AutomationData.WAIT_TIME_3S);
        assertTrue(0 == addButton.size(), "Verify if button is not present");
        addButton = getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyAddAccountBtnBy,
                AutomationData.WAIT_TIME_3S);
        assertTrue(0 == addButton.size(), "Verify if button is not present");

        List<WebElement> removeButtons = getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyRemoveAcctIconBy,
                AutomationData.WAIT_TIME_3S);
        assertTrue(3 == removeButtons.size(), "Verify if 3 buttons are present");
        removeButtons = getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyRemoveAcctBtnBy,
                AutomationData.WAIT_TIME_3S);
        assertTrue(3 == removeButtons.size(), "Verify if 3 buttons are present");
        common.isTextFromListElements(removeButtons,
                LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1RemoveAcctBtnTXT, true, 1);

        // check accounts labels and verify that 4 displayed
        List<WebElement> linkAccountsPage1BodyElements = getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyAcctLabelBy,
                AutomationData.WAIT_TIME_3S);
        assertTrue(common.isTextFromListElements(linkAccountsPage1BodyElements,
                LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountLabelTXT, true), "Verify text concatenated with index is present for all labels");
        assertTrue(4 == linkAccountsPage1BodyElements.size(), "Verify if 4 labels are present");

        //acct type
        linkAccountsPage1BodyElements = getElementsChainedByAndTime(linkYourAccountsPage1,
                new ByChained(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeLabelBy), AutomationData.WAIT_TIME_3S);
        assertTrue(common.isTextFromListElements(linkAccountsPage1BodyElements,
                LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountTypeLabelTXT, false), "Verify if label text is present");
        assertTrue(4 == linkAccountsPage1BodyElements.size(), "Verify if 4 labels are present");

        linkAccountsPage1BodyElements = getElementsChainedByAndTime(linkYourAccountsPage1,
                new ByChained(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownSelectBy), AutomationData.WAIT_TIME_3S);
        assertTrue(4 == linkAccountsPage1BodyElements.size(), "Verify if 4 dropdowns are present");
        linkAccountsPage1BodyElements.forEach(select -> {
            try {
                assertThat("Verify if values from dropdown are present", common.getDropDownValuesFromWebElement(select), is(equalTo(Arrays.asList(LocaleWeb.LinkYourProfile.linkAccountsToYourProfileList))));
                assertThat("Verify selected value for dropdown ", common.getSelectedDropDownValueFromWebElement(select), is(equalTo(Arrays.asList(LocaleWeb.LinkYourProfile.linkAccountsToYourProfileList).get(0))));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        //acct number
        linkAccountsPage1BodyElements = getElementsChainedByAndTime(linkYourAccountsPage1,
                new ByChained(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberLabelBy), AutomationData.WAIT_TIME_3S);
        assertTrue(common.isTextFromListElements(linkAccountsPage1BodyElements,
                LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountNumberLabelTXT, false),"Verify if text in labels is present");
        assertTrue(4 == linkAccountsPage1BodyElements.size(), "Verify 4 labels are present");

        //inputs
        linkAccountsPage1BodyElements = getElementsChainedByAndTime(linkYourAccountsPage1,
                new ByChained(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputBy), AutomationData.WAIT_TIME_3S);
        assertTrue(4 == linkAccountsPage1BodyElements.size(),"Verify 4 inputs are present");

        // remove added accounts and check buttons again
        common.clickOnElementANumberOfTimes(linkYourAccountsPage1, linkYourAccountsPage1BodyRemoveAcctIconBy, 3);
        addButton = getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyAddAccountBtnIconBy,
                AutomationData.WAIT_TIME_3S);
        assertTrue(1 == addButton.size(), "Verify 1 add button icon is present");
        addButton = getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyAddAccountBtnBy,
                AutomationData.WAIT_TIME_3S);
        assertTrue(1 == addButton.size(), "Verify 1 add button is present");
        assertTrue(common.isTextFromListElements(addButton,
                LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AddBtnTXT, false), "Verify text for add button present");

        removeButtons = getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyRemoveAcctIconBy,
                AutomationData.WAIT_TIME_3S);
        assertTrue(0 == removeButtons.size(), "Verify no remove button is present");
        removeButtons = getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyRemoveAcctBtnBy,
                AutomationData.WAIT_TIME_3S);
        // check if remove buttons is 1 - but is actually add button and if text is ADD ACCOUNT
        assertTrue(1 == removeButtons.size(), "Verify 1 remove button is present");
        assertTrue(common.isTextFromListElements(removeButtons,
                LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AddBtnTXT, false));

    }

    @Override
    public void userClickOnCancelButtonInitialPageLinkYourAccountsToProfile() throws Exception {
        WebElement cancelButton = getElementChainedByAndTime(linkYourAccountsPage1, cancelPage1BodyBtnBy,
                AutomationData.WAIT_TIME_3S);
        cancelButton.click();
    }

    @Override
    public void userClickOnContinueButtonInitialPageLinkYourAccountsToProfile() throws Exception {
        WebElement continueButton = getElementChainedByAndTime(linkYourAccountsPage1, continuePage1BodyBtnBy,
                AutomationData.WAIT_TIME_3S);
        continueButton.click();
    }


    @Override
    public void verifyOverlayBannerIsPresentAndValidateFunctionality() throws Exception {
        ob = new OverlayBanner
                .Builder(linkYourAccountsPage1OverlayBannerBy)
                .withBannerHeader(linkYourAccountsPage1OverlayBannerHeaderBy)
                .withBannerBody(linkYourAccountsPage1OverlayBannerBodyBy)
                .withBannerBtnStay(linkYourAccountsPage1OverlayBannerLeaveBtnBy)
                .withBannerBtnLeave(linkYourAccountsPage1OverlayBannerStayBtnBy)
                .build();

        //verify overlayHeader
        assertTrue(ob.isOverlayBannerPresent());
        assertTrue(ob.checkBannerHeader());
        assertTrue(ob.checkBannerBody());
        assertTrue(ob.checkBannerLeaveBtn());
        assertTrue(ob.checkBannerStayBtn());

        // click on Stay button
        ob.clickStayBtn();

        // verify user is still in Link Accounts Cheque Page
        WebElement linkAccountsPage1HeaderElement = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1HeaderBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage1HeaderElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1HeaderTXT, true);

        // click on cancel button to exit
        WebElement linkAccountsPage1BodyCancelBtnElement = getElementChainedByAndTime(linkYourAccountsPage1, cancelPage1BodyBtnBy, AutomationData.WAIT_TIME_3S);
        linkAccountsPage1BodyCancelBtnElement.click();

        // click on Leave button
        ob.clickLeaveBtn();
    }

    @Override
    public void userValidateInlineErrorsLinkAccountsToYourProfileInitialPage() throws Exception {
        ob = new OverlayBanner
                .Builder(linkYourAccountsPage1OverlayBannerBy)
                .withBannerHeader(linkYourAccountsPage1OverlayBannerHeaderBy)
                .withBannerBody(linkYourAccountsPage1OverlayBannerBodyBy)
                .withBannerBtnStay(linkYourAccountsPage1OverlayBannerLeaveBtnBy)
                .withBannerBtnLeave(linkYourAccountsPage1OverlayBannerStayBtnBy)
                .build();

        // reveal all accounts and validate
        common.clickOnElementANumberOfTimes(linkYourAccountsPage1, linkYourAccountsPage1BodyAddAccountBtnIconBy, 3);
        // force errors on all inputs
        WebElement continueButton = getElementChainedByAndTime(linkYourAccountsPage1, continuePage1BodyBtnBy,
                AutomationData.WAIT_TIME_3S);
        continueButton.click();
        // get acct type Errors and validate them
        List<WebElement> errors = getElementsChainedByAndTime(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownErrorBy,
                AutomationData.WAIT_TIME_3S);
        errors.forEach(error -> {
            try {
                verifyInnerText(error, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountTypeErrorTXT, true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // get acct number Errors and validate them
        errors = getElementsChainedByAndTime(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputErrorBy,
                AutomationData.WAIT_TIME_3S);
        errors.forEach(error -> {
            try {
                verifyInnerText(error, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountNumberErrorNeedAccountTXT, true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // enter non numeric and check errors again
        List<WebElement> inputElements = getElementsChainedByAndTime(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputBy,
                AutomationData.WAIT_TIME_3S);
        inputElements.forEach(inputElement -> {
            try {
                inputElement.sendKeys("-");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // get acct number Errors and validate them with new error message
        errors = getElementsChainedByAndTime(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputErrorBy,
                AutomationData.WAIT_TIME_3S);
        errors.forEach(error -> {
            try {
                verifyInnerText(error, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountNumberErrorOnlyNumbersTXT, true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        // click on cancel button to exit
        WebElement linkAccountsPage1BodyCancelBtnElement = getElementChainedByAndTime(linkYourAccountsPage1, cancelPage1BodyBtnBy, AutomationData.WAIT_TIME_3S);
        linkAccountsPage1BodyCancelBtnElement.click();

        // click on Leave button
        ob.clickLeaveBtn();
    }

    @Override
    public void userEnterValidDataLinkYourAccountsToProfile() throws Exception {
        // reveal all accounts and validate
        common.clickOnElementANumberOfTimes(linkYourAccountsPage1, linkYourAccountsPage1BodyAddAccountBtnIconBy, 3);

        // set acct types and saved them for future validation
        List<WebElement> select = getElementsChainedByAndTime(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownSelectBy,
                AutomationData.WAIT_TIME_3S);
        List<String> savedAcctTypes = new ArrayList<>();
        for (int i = 0; i < select.size(); i++) {
            scrollToElement(select.get(i));
            common.selectMenuAndClickOnOptionSelectElement(i + 1,
                    Arrays.asList(LocaleWeb.LinkYourProfile.linkAccountsToYourProfileList).get(i + 1), select.get(i));
            savedAcctTypes.add(Arrays.asList(LocaleWeb.LinkYourProfile.linkAccountsToYourProfileList).get(i + 1));
        }
        // saved acctTypes selected
        setAcctTypes(savedAcctTypes);

        // enter non numeric and check errors again
        List<WebElement> inputElements = getElementsChainedByAndTime(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputBy,
                AutomationData.WAIT_TIME_3S);
        List<String> savedAcctNumbers = new ArrayList<>();
        for (int i = 0; i < inputElements.size(); i++) {
            // force more than 16 digits ( 17 digits) to see if only 16 digits are allowed
            String acct = AutomationData.randomDataGenerator("account") +
                    AutomationData.randomDataGenerator("account") + "1";
            inputElements.get(i).sendKeys(acct);
            savedAcctNumbers.add(acct.substring(0, acct.length() - 1));
        }
        setAcctNumbers(savedAcctNumbers);

        WebElement textArea = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyDetailsBy,
                AutomationData.WAIT_TIME_3S);
        String textToEnter = AutomationData.randomDataGenerator("referenceNumber");
        textArea.sendKeys(textToEnter);
        setTextArea(textToEnter);
    }

    @Override
    public void verifyLinkAccountsToYourProfileSecondPageHeader() throws Exception {
        WebElement linkAccountsPage1HeaderElement = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2HeaderBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1LabelElement = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2Step1LabelBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1DetailsElement = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2Step1DetailsBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper1Element = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2Step1Stepper1By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper2Element = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2Step1Stepper2By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper3Element = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2Step1Stepper3By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1TakeOverSeparatorElement = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2TakeOverSeparatorBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage1HeaderElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1HeaderTXT, true);
        verifyInnerText(linkAccountsPage1Step1LabelElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfileStep2TXT, true);
        verifyInnerText(linkAccountsPage1Step1DetailsElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfileStep2DetailsTXT, true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper1Element, "class", "progress complete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper2Element, "class", "progress complete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper3Element, "class", "progress incomplete", true);
        Assert.assertTrue("Verify separator is present", linkAccountsPage1TakeOverSeparatorElement != null);
    }

    @Override
    public void userClickOnEditButtonOnLinkYourAccountsToProfileSecondPage() throws Exception {
        // click on edit button second page
        WebElement linkAccountsPage2BodyEditBtnElement = getElementChainedByAndTime(linkYourAccountsPage2, editPage2BodyBtnBy, AutomationData.WAIT_TIME_3S);
        linkAccountsPage2BodyEditBtnElement.click();
    }

    @Override
    public void validateDataEnteredBeforeIsStillPresent() throws Exception {
        // set acct types and saved them for future validation
        List<WebElement> select = getElementsChainedByAndTime(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownSelectBy,
                AutomationData.WAIT_TIME_3S);
        List<String> savedAcctTypes = new ArrayList<>();
        for (int i = 0; i < select.size(); i++) {
            savedAcctTypes.add(common.getSelectedDropDownValueFromWebElement(select.get(i)));
        }

        // get entered input values
        List<WebElement> inputElements = getElementsChainedByAndTime(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputBy,
                AutomationData.WAIT_TIME_3S);
        List<String> savedAcctNumbers = new ArrayList<>();
        for (int i = 0; i < inputElements.size(); i++) {
            // saved values entered
            savedAcctNumbers.add(inputElements.get(i).getAttribute("value"));
        }
        String textAreaEntered = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyDetailsBy,
                AutomationData.WAIT_TIME_3S).getAttribute("value");

        // assert data
        assertThat("Verify previous account types are  present", savedAcctTypes, is(equalTo(getAcctTypes())));
        assertThat("Verify previous accounts are  present", savedAcctNumbers, is(equalTo(getAcctNumbers())));
        assertThat("Verify previous comment is  present", textAreaEntered, is(equalTo(getTextArea())));
    }

    @Override
    public void verifyLinkAccountsToYourProfileSecondPageBody() throws Exception {
        // check first label
        WebElement label = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2BodyLabel1By,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(label, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountLabelTXT + 1, true);

        // check last 3 labels
        List<WebElement> labels = getElementsChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2BodyLabelsBy,
                AutomationData.WAIT_TIME_3S);
        for (int i = 0; i < labels.size(); i++) {
            verifyInnerText(labels.get(i), LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountLabelTXT + (i + 2), true);
        }

        // check acctTypes
        List<WebElement> acctTypes = getElementsChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2BodyAccountTypesBy,
                AutomationData.WAIT_TIME_3S);
        for (int i = 0; i < acctTypes.size(); i++) {
            verifyInnerText(acctTypes.get(i), LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountTypeLabelTXT, true);
            verifyInnerText(acctTypes.get(i), getAcctTypes().get(i), true);
        }

        // check acctNumbers
        List<WebElement> acctNumbers = getElementsChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2BodyAccountNumbersBy,
                AutomationData.WAIT_TIME_3S);
        for (int i = 0; i < acctNumbers.size(); i++) {
            verifyInnerText(acctNumbers.get(i), LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AccountNumberLabelTXT, true);
            verifyInnerText(acctNumbers.get(i), getAcctNumbers().get(i), true);
        }

        // check textArea
        WebElement textArea = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2BodyDetailsBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(textArea, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1AddDetailsTXT, true);
        verifyInnerText(textArea, getTextArea(), true);

        // checkButtons on second page
        //edit
        WebElement button = getElementChainedByAndTime(linkYourAccountsPage2, editPage2BodyBtnBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(button, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage2EditBtnTXT, true);
        //update
        button = getElementChainedByAndTime(linkYourAccountsPage2, updatePage2BodyBtnBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(button, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage2UpdateBtnTXT, true);
        //cancel
        button = getElementChainedByAndTime(linkYourAccountsPage2, cancelPage2BodyBtnBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(button, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1CancelBtnTXT, true);
    }

    @Override
    public void userClickOnUpdateButtonOnLinkYourAccountsToProfileSecondPage() throws Exception {
        WebElement updateButton = getElementChainedByAndTime(linkYourAccountsPage2, updatePage2BodyBtnBy,
                AutomationData.WAIT_TIME_3S);
        updateButton.click();
    }

    @Override
    public void verifyLinkAccountsToYourProfileConfirmationPageHeader() throws Exception {
        WebElement linkAccountsPage1HeaderElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3HeaderBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1LabelElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Step1LabelBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1DetailsElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Step1DetailsBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper1Element = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Step1Stepper1By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper2Element = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Step1Stepper2By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper3Element = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Step1Stepper3By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1TakeOverSeparatorElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3TakeOverSeparatorBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage1HeaderElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1HeaderTXT, true);
        verifyInnerText(linkAccountsPage1Step1LabelElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfileStep3TXT, true);
        verifyInnerText(linkAccountsPage1Step1DetailsElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfileStep3DetailsTXT, true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper1Element, "class", "progress complete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper2Element, "class", "progress complete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper3Element, "class", "progress complete", true);
        Assert.assertTrue("Verify separator is present", linkAccountsPage1TakeOverSeparatorElement != null);
    }

    @Override
    public void verifyLinkAccountsToYourProfileConfirmationPageBody() throws Exception {
        WebElement linkAccountsPage3BodyElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Body,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage3BodyElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage3Title1TXT, true);
        verifyElementAttributeTextAlphanumeric(linkAccountsPage3BodyElement, "innerText", LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage3Title2TXT, true);
        verifyInnerText(linkAccountsPage3BodyElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage3RefTXT, true);

        WebElement linkAccountsPage3BodyPrint = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3BodyPrint,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage3BodyPrint, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage3PrintBtnTXT, true);
        WebElement linkAccountsPage3OkayBtn = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3OkayBtnBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage3OkayBtn, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage3OKAYBtnTXT, true);
        WebElement linkAccountsPage3IMGSuccess = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3BodySuccessIMG,
                AutomationData.WAIT_TIME_3S);
        assertNotNull(linkAccountsPage3IMGSuccess, "Verify image is present on screen");
    }

    @Override
    public void userClickOnOkayButtonOnLinkYourAccountsToProfileConfirmationPage() throws Exception {
        WebElement okayButton = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3OkayBtnBy,
                AutomationData.WAIT_TIME_3S);
        okayButton.click();
    }

    @Override
    public void userClickOnCancelButtonOnLinkYourAccountsToProfileSecondPage() throws Exception {
        WebElement cancelButton = getElementChainedByAndTime(linkYourAccountsPage3, cancelPage2BodyBtnBy,
                AutomationData.WAIT_TIME_3S);
        cancelButton.click();
    }

    @Override
    public void userValidateOverlayBannerAndStayOnLinkYourAccountsToProfileSecondPage() throws Exception {
        ob = new OverlayBanner
                .Builder(linkYourAccountsPage2OverlayBannerBy)
                .withBannerHeader(linkYourAccountsPage2OverlayBannerHeaderBy)
                .withBannerBody(linkYourAccountsPage2OverlayBannerBodyBy)
                .withBannerBtnStay(linkYourAccountsPage2OverlayBannerLeaveBtnBy)
                .withBannerBtnLeave(linkYourAccountsPage2OverlayBannerStayBtnBy)
                .build();

        //verify overlayHeader
        assertTrue(ob.isOverlayBannerPresent());
        assertTrue(ob.checkBannerHeader());
        assertTrue(ob.checkBannerBody());
        assertTrue(ob.checkBannerLeaveBtn());
        assertTrue(ob.checkBannerStayBtn());

        // click on Stay button
        ob.clickStayBtn();

        // verify user is still in Link Accounts Cheque Page
        WebElement linkAccountsPage1HeaderElement = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2HeaderBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage1HeaderElement, LocaleWeb.LinkYourProfile.linkAccountsToYourProfilePage1HeaderTXT, true);

    }

}
