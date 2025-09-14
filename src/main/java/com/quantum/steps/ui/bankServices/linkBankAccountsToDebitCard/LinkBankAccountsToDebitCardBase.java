package com.quantum.steps.ui.bankServices.linkBankAccountsToDebitCard;

import com.quantum.interfaces.LinkBankAccountsToDebitCardInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.bankServices.BOS_GetLinkedAccounts;
import com.quantum.steps.ui.globals.freddy.OverlayBanner;
import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

public abstract class LinkBankAccountsToDebitCardBase extends PageObject_Base implements LinkBankAccountsToDebitCardInterface {

    private static int linkedAccounts = 0;
    private static int countCheckBoxesClicked = 0;
    private static ThreadLocal<List<String>> dropDownValuesAvailable = new ThreadLocal();
    private static ThreadLocal<List<String>> accountsToBeLinked = new ThreadLocal();
    private static ThreadLocal<List<String>> accountsAlreadyLinked = new ThreadLocal();
    private static ThreadLocal<List<String>> dropDownsSelected = new ThreadLocal();
    private static ThreadLocal<List<String>> accountNicknames = new ThreadLocal();

    // Bank Services - cards
    private static final By bankServicesMainContentBy = By.id("mainContent");
    private static final By linkBAToDebitCardHeaderBy = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.LinkBankAccountsToDebitCard.linkBAToDebitCardHeaderTXT));
    private static final By linkBAToDebitCardBodyBy = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.LinkBankAccountsToDebitCard.linkBAToDebitCardBodyTXT));

    // Link Account to your debit Card
    private static OverlayBanner ob = null;
    private static final By linkYourAccountsPage1 = By.xpath(".//*[@class='inline-takeover']");
    private static final By linkYourAccountsPage1HeaderBy = By.id("link-bank-account-step1-takeover-title");
    private static final By linkYourAccountsPage1Step1LabelBy = By.id("link-bank-account-step1-takeover-stepper-step-label");
    private static final By linkYourAccountsPage1Step1DetailsBy = By.id("link-bank-account-step1-takeover-stepper-step-name");
    private static final By linkYourAccountsPage1Step1Stepper1By = By.id("link-bank-account-step1-takeover-stepper-1-stepper-item");
    private static final By linkYourAccountsPage1Step1Stepper2By = By.id("link-bank-account-step1-takeover-stepper-2-stepper-item");
    private static final By linkYourAccountsPage1Step1Stepper3By = By.id("link-bank-account-step1-takeover-stepper-3-stepper-item");
    private static final By linkYourAccountsPage1TakeOverSeparatorBy = By.xpath(".//*[@class='takeover-separator']");

    private static final By linkYourAccountsPage1BodyWhatYouNeedAndStillHaveBy = By.xpath(".//*[@class='fdc-body1 mb-8p']");
    private static final By linkYourAccountsPage1TitleItemsBy = By.xpath(".//*[@class='fdc-body1']");
    private static final By linkYourAccountsPage1CheckBoxBy = By.xpath(".//*[contains(@class,'checkbox-input block')]");
    private static final By linkYourAccountsPage1CheckBoxText = By.xpath(".//div[@class='form-check']");
    private static final By linkYourAccountsPage1CheckEnabledBy = By.xpath(".//*[contains(@aria-checked,'true')]");
    private static final By linkYourAccountsPage1CheckBoxDisabledBy = By.xpath(".//*[contains(@aria-checked,'false')]");
    private static final By linkYourAccountsPage1CheckBoxErrorBy = By.xpath(".//*[contains(@class,'checkbox-input block checkbox-input--error')]");

    private static final By linkYourAccountsPage1DebitCardPosition = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.LinkBankAccountsToDebitCard.linkYourAccountsPage1DebitCardPositionTXT));
    private static final By linkYourAccountsPage1DebitCardNickname = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.LinkBankAccountsToDebitCard.linkYourAccountsPage1DebitCardNicknameTXT));
    private static final By linkYourAccountsPage1DebitCardYouCanLink = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.LinkBankAccountsToDebitCard.linkYourAccountsPage1DebitCardNicknameTXT));


    private static final By linkYourAccountsPage1BodyAcctTypeDropDownBy = By.xpath(".//fdc-dropdown[@formcontrolname='accountPosition']");
    private static final By linkYourAccountsPage1BodyAcctTypeDropDownSelectBy = By.xpath(".//select");
    private static final By linkYourAccountsPage1BodyAcctTypeDropDownErrorBy = By.xpath(".//fdc-inline-error");

    private static final By linkYourAccountsPage1BodyAcctNumberFDCInputBy = By.xpath(".//fdc-input[@formcontrolname='accountNickName']");
    private static final By linkYourAccountsPage1BodyAcctNumberInputBy = By.xpath(".//input");
    private static final By linkYourAccountsPage1BodyAcctNumberInputErrorBy = By.xpath(".//fdc-inline-error");

    private static final By linkYourAccountsPage1BodyToolTipBy = By.xpath(".//span[@class='icon medium blue information']");
    private static final By linkYourAccountsPage1BodyToolTipBodyBy = By.xpath(".//*[@class='popover-content']");

    // buttons
    private static final By cancelBtnBy = By.id("link-bank-account-step1-takeover-bottom-link-text");
    private static final By continueBtnBy = By.id("link-bank-account-step1-takeover-primary-button-text");

    // banner page1
    private static final By linkYourAccountsPage1OverlayBannerBy = By.xpath("//fdc-overlay");
    private static final By linkYourAccountsPage1OverlayBannerHeaderBy = By.id("link-bank-account-step1-takeover-banner-banner-header");
    private static final By linkYourAccountsPage1OverlayBannerBodyBy = By.xpath(".//*[@class='dismiss-body fdc-body1']");
    private static final By linkYourAccountsPage1OverlayBannerLeaveBtnBy = By.xpath(".//*[@id='link-bank-account-step1-takeover-banner-secondary-button']//*[@class='ng-star-inserted']");
    private static final By linkYourAccountsPage1OverlayBannerStayBtnBy = By.xpath(".//*[@id='link-bank-account-step1-takeover-banner-primary-button']//*[@class='ng-star-inserted']");

    // bottom error page1
    private static final By linkBAToDebitCardBottomInlineErrorBy = By.xpath(String.format(".//*[contains(text(),\"%s\")]",
            LocaleWeb.LinkBankAccountsToDebitCard.bottomInLineErrorTXT));

    // page 2
    private final By linkYourAccountsPage2 = By.xpath(".//*[@class='inline-takeover']");
    private final By linkYourAccountsPage2HeaderBy = By.id("link-bank-account-step2-takeover-title");
    private final By linkYourAccountsPage2Step1LabelBy = By.id("link-bank-account-step2-takeover-stepper-step-label");
    private final By linkYourAccountsPage2Step1DetailsBy = By.id("link-bank-account-step2-takeover-stepper-step-name");
    private final By linkYourAccountsPage2Step1Stepper1By = By.id("link-bank-account-step2-takeover-stepper-1-stepper-item");
    private final By linkYourAccountsPage2Step1Stepper2By = By.id("link-bank-account-step2-takeover-stepper-2-stepper-item");
    private final By linkYourAccountsPage2Step1Stepper3By = By.id("link-bank-account-step2-takeover-stepper-3-stepper-item");
    private final By linkYourAccountsPage2TakeOverSeparatorBy = By.xpath(".//*[@class='takeover-separator']");

    // body lines
    private final By linkYourAccountsPage2BodyLinesBy = By.xpath(".//*[@class='fdc-col-10 ng-star-inserted']");

    //overlay Banner page2
    private final By linkYourAccountsPage2OverlayBannerBy = By.xpath("//fdc-overlay-banner");
    private final By linkYourAccountsPage2OverlayBannerHeaderBy = By.id("link-bank-account-step2-takeover-banner-banner-header");
    private final By linkYourAccountsPage2OverlayBannerBodyBy = By.xpath(".//*[@class='dismiss-body fdc-body1']");
    private final By linkYourAccountsPage2OverlayBannerLeaveBtnBy = By.xpath(".//*[@id='link-bank-account-step2-takeover-banner-secondary-button']//*[@class='ng-star-inserted']");
    private final By linkYourAccountsPage2OverlayBannerStayBtnBy = By.xpath(".//*[@id='link-bank-account-step2-takeover-banner-primary-button']//*[@class='ng-star-inserted']");

    // Buttons
    private static final By editPage2BtnBy = By.id("link-bank-account-step2takeover-secondary-button-text");
    private static final By cancelPage2BtnBy = By.id("link-bank-account-step2-takeover-bottom-link-text");
    private static final By updatePageBtnBy = By.id("link-bank-account-step2-takeover-primary-button-text");

    // page 3
    private final By linkYourAccountsPage3 = By.xpath(".//*[@class='inline-takeover']");
    private final By linkYourAccountsPage3HeaderBy = By.id("link-bank-account-step3-takeover-title");
    private final By linkYourAccountsPage3Step1LabelBy = By.id("link-bank-account-step3-takeover-stepper-step-label");
    private final By linkYourAccountsPage3Step1DetailsBy = By.id("link-bank-account-step3-takeover-stepper-step-name");
    private final By linkYourAccountsPage3Step3Stepper1By = By.id("link-bank-account-step3-takeover-stepper-1-stepper-item");
    private final By linkYourAccountsPage3Step3Stepper2By = By.id("link-bank-account-step3-takeover-stepper-2-stepper-item");
    private final By linkYourAccountsPage3Step3Stepper3By = By.id("link-bank-account-step3-takeover-stepper-3-stepper-item");
    private final By linkYourAccountsPage3TakeOverSeparatorBy = By.xpath(".//*[@class='takeover-separator']");

    private final By linkYourAccountsPage3Title1Body = By.xpath(".//*[@class='fdc-heading1 light mb-24p mt-0p']");
    private final By linkYourAccountsPage3Title2Body = By.xpath(".//*[@class='fdc-title2 mb-16p']");
    private final By linkYourAccountsPage3RefBody = By.xpath(".//*[@class='fdc-body2 mb-32p']");
    private final By linkYourAccountsPage3BodyPrint = By.xpath(".//fdc-print-button");
    private final By linkYourAccountsPage3BodyYourAccounts = By.xpath(".//*[@class='fdc-heading3 mb-16p']");
    private final By linkYourAccountsPage3OkayBtnBy = By.id("link-bank-account-step3-takeover-primary-button-text");
    private final By linkYourAccountsPage3BodySuccessIMG = By.xpath(".//*[@class='fdc-flex jc-end no-print']");
    // body lines
    private final By linkYourAccountsPage3BodyLinesBy = By.xpath(".//*[contains(@class,'fdc-row mb-24p')]/parent::div[@class='ng-star-inserted']");

    // buttons
    private static final By okayBtnBy = By.id("link-bank-account-step3-takeover-primary-button-text");

    @Override
    public List<String> getToBeLinkAccountsListed() throws Exception {
        return BOS_GetLinkedAccounts.stringQualifiedLinkAccountsList();
    }

    @Override
    public List<String> getAlreadyLinkedAccountsList() throws Exception {
        return BOS_GetLinkedAccounts.stringLinkedAccountsList();
    }

    public static List<String> getAccountsToBeLinked() {
        return accountsToBeLinked.get();
    }

    public static void setAccountsToBeLinked(List<String> accountsLinked) {
        accountsToBeLinked.set(accountsLinked);
    }

    public static List<String> getAccountsAlreadyLinked() {
        return accountsAlreadyLinked.get();
    }

    public static void setAccountsAlreadyLinked(List<String> alreadyLinked) {
        accountsAlreadyLinked.set(alreadyLinked);
    }

    public static List<String> getDropDownsSelected() {
        return dropDownsSelected.get();
    }

    public static void setDropDownsSelected(List<String> dropDownSelected) {
        dropDownsSelected.set(dropDownSelected);
    }

    public static List<String> getAccountNicknames() {
        return accountNicknames.get();
    }

    public static void setAccountNicknames(List<String> nicknames) {
        accountNicknames.set(nicknames);
    }

    public static List<String> getDropDownValuesAvailable() {
        return dropDownValuesAvailable.get();
    }

    public static void setDropDownValuesAvailable(List<String> dropDownValues) {
        dropDownValuesAvailable.set(dropDownValues);
    }

    @Override
    public void setupDataForLinkAccountsToDebitCard() throws Exception {
        setAccountsAlreadyLinked(getAlreadyLinkedAccountsList());
        setAccountsToBeLinked(getToBeLinkAccountsListed());

        // get acct linked and remove acct type from dropdown
        List<String> accountsLinked = getAlreadyLinkedAccountsList();
        List<String> dropDownValuesInScreen = new ArrayList(Arrays.asList(LocaleWeb.LinkBankAccountsToDebitCard.linkBAToDebitCardDropDownValues));

        accountsLinked.forEach(accountLinked -> {
            String acctPosition = accountLinked.split("\\|")[0];
            if (!(acctPosition.equals(LocaleWeb.LinkBankAccountsToDebitCard.linkBADropDownNotToBeRemoved)))
                dropDownValuesInScreen.removeIf(value -> value.equals(acctPosition));
        });

        // set the values available for dropdowns to be used later on
        setDropDownValuesAvailable(dropDownValuesInScreen);
    }

    @Override
    public void userClickOnLinkAccountsToDebitCard() throws Exception {
        WebElement linkAccountsCardHeaderElement = getElementChainedByAndTime(bankServicesMainContentBy, linkBAToDebitCardHeaderBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsCardBodyElement = getElementChainedByAndTime(bankServicesMainContentBy, linkBAToDebitCardBodyBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsCardHeaderElement, LocaleWeb.LinkBankAccountsToDebitCard.linkBAToDebitCardHeaderTXT, true);
        verifyInnerText(linkAccountsCardBodyElement, LocaleWeb.LinkBankAccountsToDebitCard.linkBAToDebitCardBodyTXT, true);
        linkAccountsCardHeaderElement.click();
    }

    @Override
    public void verifyLinkBankAccountsToDebitCardPageHeader() throws Exception {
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
        verifyInnerText(linkAccountsPage1HeaderElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1HeaderTXT, true);
        verifyInnerText(linkAccountsPage1Step1LabelElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCStep1TXT, true);
        verifyInnerText(linkAccountsPage1Step1DetailsElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCStep1DetailsTXT, true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper1Element, "class", "progress complete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper2Element, "class", "progress incomplete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper3Element, "class", "progress incomplete", true);
        Assert.assertTrue("Verify is separator is present on screen", linkAccountsPage1TakeOverSeparatorElement != null);
    }

    @Override
    public void verifyLinkBankAccountsToDebitCardPageBody() throws Exception {
        // check body - you still have and what you need to know
        List<WebElement> linkYourAccountsPage1BodyWhatYouNeedAndStillHaveElement =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyWhatYouNeedAndStillHaveBy, AutomationData.WAIT_TIME_3S);
        assertTrue(2 == linkYourAccountsPage1BodyWhatYouNeedAndStillHaveElement.size(), "verify 2 elements on screen");
        verifyInnerText(linkYourAccountsPage1BodyWhatYouNeedAndStillHaveElement.get(0), LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1WhatYouNeedTXT);
        verifyInnerText(linkYourAccountsPage1BodyWhatYouNeedAndStillHaveElement.get(1), LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1YouStillHave1TXT);
        verifyInnerText(linkYourAccountsPage1BodyWhatYouNeedAndStillHaveElement.get(1), LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1YouStillHave2TXT);

        // check items on page - bullets
        List<WebElement> linkYourAccountsPage1BodyItemsElement =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1TitleItemsBy, AutomationData.WAIT_TIME_3S);
        assertTrue(4 == linkYourAccountsPage1BodyItemsElement.size(), "verify 4 elements on screen");
        verifyInnerText(linkYourAccountsPage1BodyItemsElement.get(0), LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1BodyItem1TXT);
        verifyInnerText(linkYourAccountsPage1BodyItemsElement.get(1), LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1BodyItem2TXT);
        verifyInnerText(linkYourAccountsPage1BodyItemsElement.get(2), LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1BodyItem3TXT);
        verifyInnerText(linkYourAccountsPage1BodyItemsElement.get(3), LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1BodyItem4TXT);

        // reveal check Boxes and validate logic around those checkboxes
        revealAndValidateCheckBoxes();

        // check if bottom message is activated
        WebElement bottomElement = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1DebitCardYouCanLink, AutomationData.WAIT_TIME_3S);
        verifyInnerText(bottomElement, LocaleWeb.LinkBankAccountsToDebitCard.linkYourAccountsPage1DebitCardNicknameTXT);

        // buttons
        WebElement cancelBtn = getElementChainedByAndTime(linkYourAccountsPage1, cancelBtnBy, AutomationData.WAIT_TIME_3S);
        WebElement continueBtn = getElementChainedByAndTime(linkYourAccountsPage1, continueBtnBy, AutomationData.WAIT_TIME_3S);
        verifyInnerText(cancelBtn, LocaleWeb.LinkBankAccountsToDebitCard.cancelBtnTXT);
        verifyInnerText(continueBtn, LocaleWeb.LinkBankAccountsToDebitCard.continueBtnTXT);

    }

    @Override
    public void verifyLinkBankAccountsToDebitCardExtendedPageBody() throws Exception {
        // get dropdown labels and input labels and validate them
        // scroll above first checkbox
        List<WebElement> linkYourAccountsPage1BodyWhatYouNeedAndStillHaveElement =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyWhatYouNeedAndStillHaveBy, AutomationData.WAIT_TIME_3S);
        scrollToElement(linkYourAccountsPage1BodyWhatYouNeedAndStillHaveElement.get(1));

        List<WebElement> linkYourAccountsPage1BodyCheckBoxLabels =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1DebitCardPosition, AutomationData.WAIT_TIME_3S);
        List<WebElement> linkYourAccountsPage1BodyCheckBoxNicknameLabels =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1DebitCardNickname, AutomationData.WAIT_TIME_3S);
        assertTrue(countCheckBoxesClicked == linkYourAccountsPage1BodyCheckBoxLabels.size());
        assertTrue(countCheckBoxesClicked == linkYourAccountsPage1BodyCheckBoxNicknameLabels.size());
        // check text in labels
        common.isTextFromListElements(linkYourAccountsPage1BodyCheckBoxLabels,
                LocaleWeb.LinkBankAccountsToDebitCard.linkYourAccountsPage1DebitCardPositionTXT, false);
        common.isTextFromListElements(linkYourAccountsPage1BodyCheckBoxNicknameLabels,
                LocaleWeb.LinkBankAccountsToDebitCard.linkYourAccountsPage1DebitCardNicknameTXT, false);

        //get dropdowns and assert
        List<WebElement> linkYourAccountsPage1BodyDropDowns =
                getElementsChainedByAndTime(linkYourAccountsPage1,
                        new ByChained(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownSelectBy),
                        AutomationData.WAIT_TIME_3S);
        // grab dropdownsInscreen saved above and use them to validate
        List<String> dropDownsInScreen = dropDownValuesAvailable.get();
        for (WebElement dropDown : linkYourAccountsPage1BodyDropDowns) {
            List<String> accountsDropdownValues = common.getDropDownValuesFromWebElement(dropDown);
            String optionSelected = common.getSelectedDropDownValueFromWebElement(dropDown);
            assertTrue(dropDownsInScreen.containsAll(accountsDropdownValues), "Verify dropDown values for accounts");
            assertThat("Verify dropDown selected value for accounts", dropDownsInScreen.get(0), is(equalTo(optionSelected)));
        }

        // chek tooltips and content
        List<WebElement> linkYourAccountsPage1BodyToolTips =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyToolTipBy, AutomationData.WAIT_TIME_3S);
        assertTrue(countCheckBoxesClicked == linkYourAccountsPage1BodyToolTips.size(), "verify number of tooltips on screen");
        for (WebElement tooltip : linkYourAccountsPage1BodyToolTips) {
            tooltip.click();
            WebElement tooltipContent = getElementChainedByAndTime(linkYourAccountsPage1,
                    linkYourAccountsPage1BodyToolTipBodyBy, AutomationData.WAIT_TIME_3S);
            verifyInnerText(tooltipContent, LocaleWeb.LinkBankAccountsToDebitCard.tooltipContentTXT);
        }

        // check inputs on the page
        List<WebElement> linkYourAccountsPage1BodyInputs =
                getElementsChainedByAndTime(linkYourAccountsPage1, new ByChained(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputBy),
                        AutomationData.WAIT_TIME_3S);
        assertTrue(countCheckBoxesClicked == linkYourAccountsPage1BodyInputs.size(), "verify number of inputs on screen");
    }

    @Override
    public void userClickOnCancelButtonOnLinkYourAccountsToDebitCardInitialPage() throws Exception {
        WebElement cancelButton = getElementChainedByAndTime(linkYourAccountsPage1, cancelBtnBy,
                AutomationData.WAIT_TIME_5S);
        cancelButton.click();
    }

    @Override
    public void verifyOverlayBanner() throws Exception {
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
        verifyInnerText(linkAccountsPage1HeaderElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1HeaderTXT, true);

        // click on cancel button to exit
        WebElement linkAccountsPage1BodyCancelBtnElement = getElementChainedByAndTime(linkYourAccountsPage1, cancelBtnBy, AutomationData.WAIT_TIME_3S);
        linkAccountsPage1BodyCancelBtnElement.click();

        // click on Leave button
        ob.clickLeaveBtn();
    }

    @Override
    public void clickContinueButton() throws Exception {
        WebElement continueButton = getElementChainedByAndTime(linkYourAccountsPage1, continueBtnBy,
                AutomationData.WAIT_TIME_3S);
        continueButton.click();
    }

    @Override
    public void verifyBottomPageInlineError() throws Exception {
        // validate bottom page Inline Error
        WebElement bottomInlineErrorBy = getElementChainedByAndTime(linkYourAccountsPage1, linkBAToDebitCardBottomInlineErrorBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(bottomInlineErrorBy, LocaleWeb.LinkBankAccountsToDebitCard.bottomInLineErrorTXT, true);
        List<WebElement> linkYourAccountsPage1BodyCheckBoxesError =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1CheckBoxErrorBy, AutomationData.WAIT_TIME_3S);
        assertThat("Verify checkboxes error values from screen are the same as qualified to link accounts",
                linkYourAccountsPage1BodyCheckBoxesError.size(), is(equalTo(getAccountsToBeLinked().size())));


    }

    @Override
    public void verifyPageInlineError() throws Exception {
        // reveal check boxes
        revealAndValidateCheckBoxes();

        // click continue button to reveal errors
        WebElement continueButton = getElementChainedByAndTime(linkYourAccountsPage1, continueBtnBy,
                AutomationData.WAIT_TIME_3S);
        continueButton.click();

        // get Inline Errors for dropDown
        List<WebElement> linkYourAccountsPage1BodyInlineErrors =
                getElementsChainedByAndTime(linkYourAccountsPage1,
                        new ByChained(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownErrorBy),
                        AutomationData.WAIT_TIME_3S);
        common.isTextFromListElements(linkYourAccountsPage1BodyInlineErrors,
                LocaleWeb.LinkBankAccountsToDebitCard.inlineDropDownErrorsTXT, false);

        // enter proper value in dropdown to unlock input fields
        List<WebElement> linkYourAccountsPage1BodyDropdowns =
                getElementsChainedByAndTime(linkYourAccountsPage1,
                        new ByChained(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownSelectBy),
                        AutomationData.WAIT_TIME_3S);
        for (WebElement dropDown : linkYourAccountsPage1BodyDropdowns) {
            scrollToElement(dropDown);
            List<String> dropValues = common.getDropDownValuesFromWebElement(dropDown);
            common.selectMenuAndClickOnOptionSelectElement(dropValues.size() - 1,
                    LocaleWeb.LinkBankAccountsToDebitCard.linkBADropDownNotToBeRemoved,
                    dropDown);
        }
        // force errors on input
        List<WebElement> linkYourAccountsPage1BodyInputs =
                getElementsChainedByAndTime(linkYourAccountsPage1,
                        new ByChained(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputBy),
                        AutomationData.WAIT_TIME_3S);
        linkYourAccountsPage1BodyInputs.forEach(input -> input.sendKeys("-"));

        // get Inline Errors for input
        List<WebElement> linkYourAccountsPage1BodyInputInlineErrors =
                getElementsChainedByAndTime(linkYourAccountsPage1,
                        new ByChained(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputErrorBy),
                        AutomationData.WAIT_TIME_3S);
        common.isTextFromListElements(linkYourAccountsPage1BodyInputInlineErrors,
                LocaleWeb.LinkBankAccountsToDebitCard.inlineInputErrorsTXT, false);

    }

    @Override
    public void userEnterValidDataLinkYourAccountsToDebitCard() throws Exception {
        // enter dropdown value
        List<String> dropDowns = new ArrayList<>();
        List<String> nickNames = new ArrayList<>();
        // enter data
        WebElement aboveCheckboxes = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1BodyWhatYouNeedAndStillHaveBy,
                AutomationData.WAIT_TIME_3S);
        scrollToElement(aboveCheckboxes);
        List<WebElement> linkYourAccountsPage1BodyDropdowns =
                getElementsChainedByAndTime(linkYourAccountsPage1,
                        new ByChained(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownSelectBy),
                        AutomationData.WAIT_TIME_3S);

        for (WebElement dropDown : linkYourAccountsPage1BodyDropdowns) {
            scrollToElement(dropDown);
            List<String> dropValues = common.getDropDownValuesFromWebElement(dropDown);
            common.selectMenuAndClickOnOptionSelectElement(dropValues.size() - 1,
                    LocaleWeb.LinkBankAccountsToDebitCard.linkBADropDownNotToBeRemoved,
                    dropDown);

            dropDowns.add(common.getSelectedDropDownValue(
                    new ByChained(linkYourAccountsPage1, linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownSelectBy),
                    AutomationData.WAIT_TIME_3S));
        }
        // save selected dropdowns for future validation
        setDropDownsSelected(dropDowns);

        List<WebElement> linkYourAccountsPage1BodyInputs =
                getElementsChainedByAndTime(linkYourAccountsPage1,
                        new ByChained(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputBy),
                        AutomationData.WAIT_TIME_3S);
        for (WebElement input : linkYourAccountsPage1BodyInputs) {
            String nickName = AutomationData.randomDataGenerator("account").substring(0, 4);
            input.clear();
            input.sendKeys(nickName);
            nickNames.add(nickName);
        }
        ;
        setAccountNicknames(nickNames);
    }

    @Override
    public void verifyLinkAccountsToDebitCardSecondPageHeader() throws Exception {
        WebElement linkAccountsPage1HeaderElement = getElementChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2HeaderBy,
                AutomationData.WAIT_TIME_10S);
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
        verifyInnerText(linkAccountsPage1HeaderElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1HeaderTXT, true);
        verifyInnerText(linkAccountsPage1Step1LabelElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToDCStep2TXT, true);
        verifyInnerText(linkAccountsPage1Step1DetailsElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToDCStep2DetailsTXT, true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper1Element, "class", "progress complete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper2Element, "class", "progress complete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper3Element, "class", "progress incomplete", true);
        Assert.assertTrue("Verify separator is present", linkAccountsPage1TakeOverSeparatorElement != null);
    }

    @Override
    public void clickEditButton() throws Exception {
        WebElement editButton = getElementChainedByAndTime(linkYourAccountsPage1, editPage2BtnBy,
                AutomationData.WAIT_TIME_3S);
        editButton.click();
    }

    @Override
    public void validateDataEnteredBefore() throws Exception {
        List<String> dropDownsEntered = new ArrayList<>();
        List<String> inputEntered = new ArrayList<>();

        List<WebElement> linkYourAccountsPage1BodyDropdowns =
                getElementsChainedByAndTime(linkYourAccountsPage1,
                        new ByChained(linkYourAccountsPage1BodyAcctTypeDropDownBy, linkYourAccountsPage1BodyAcctTypeDropDownSelectBy),
                        AutomationData.WAIT_TIME_3S);
        for (WebElement dropDown : linkYourAccountsPage1BodyDropdowns) {
            dropDownsEntered.add(common.getSelectedDropDownValueFromWebElement(dropDown));
        }
        List<WebElement> linkYourAccountsPage1BodyInputs =
                getElementsChainedByAndTime(linkYourAccountsPage1,
                        new ByChained(linkYourAccountsPage1BodyAcctNumberFDCInputBy, linkYourAccountsPage1BodyAcctNumberInputBy),
                        AutomationData.WAIT_TIME_3S);
        linkYourAccountsPage1BodyInputs.forEach(input -> {
            inputEntered.add(input.getAttribute("value"));
        });
        // assert values entered and saved with previous step with values present now
        assertThat("Verify dropdown values are the same with ones entered before",
                dropDownsEntered, is(equalTo(getDropDownsSelected())));
        assertThat("Verify input values are the same with ones entered before",
                inputEntered, is(equalTo(getAccountNicknames())));
    }

    @Override
    public void validateSecondPageBody() throws Exception {
        List<WebElement> linkYourAccountsPage2BodyLinesElements =
                getElementsChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage2BodyLinesBy, AutomationData.WAIT_TIME_3S);

        // check that text lines contains text expected
        for (int i = 0; i < linkYourAccountsPage2BodyLinesElements.size(); i++) {
            // column 1
            verifyInnerText(linkYourAccountsPage2BodyLinesElements.get(i), LocaleWeb.LinkBankAccountsToDebitCard.accountTXT + " " + (i + 1));
            verifyInnerText(linkYourAccountsPage2BodyLinesElements.get(i), LocaleWeb.LinkBankAccountsToDebitCard.linkYourAccountsPage1DebitCardPositionTXT);
            verifyInnerText(linkYourAccountsPage2BodyLinesElements.get(i), LocaleWeb.LinkBankAccountsToDebitCard.linkYourAccountsPage1DebitCardNicknameTXT);
            // column 2
            assertThat("Verify values entered before are present", replaceNBSP(linkYourAccountsPage2BodyLinesElements.get(i).getAttribute("innerText")).replaceAll(" ", ""),
                    containsString(getAccountsToBeLinked().get(i).replaceAll(" ", "")));
            assertThat("Verify values entered before are present", replaceNBSP(linkYourAccountsPage2BodyLinesElements.get(i).getAttribute("innerText")).replaceAll(" ", ""),
                    containsString(getDropDownsSelected().get(i).replaceAll(" ", "")));
            assertThat("Verify values entered before are present", replaceNBSP(linkYourAccountsPage2BodyLinesElements.get(i).getAttribute("innerText")).replaceAll(" ", ""),
                    containsString(getAccountNicknames().get(i).replaceAll(" ", "")));
        }
    }

    @Override
    public void clickCancelPage2Btn() throws Exception {
        WebElement cancelButton = getElementChainedByAndTime(linkYourAccountsPage2, cancelPage2BtnBy,
                AutomationData.WAIT_TIME_3S);
        cancelButton.click();
    }

    @Override
    public void overlayBannerPage2() throws Exception {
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
        verifyInnerText(linkAccountsPage1HeaderElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1HeaderTXT, true);

    }

    @Override
    public void clickUpdateBtnPage2() throws Exception {
        WebElement updateButton = getElementChainedByAndTime(linkYourAccountsPage2, updatePageBtnBy,
                AutomationData.WAIT_TIME_3S);
        updateButton.click();
    }

    @Override
    public void verifyConfirmationPage() throws Exception {
        WebElement linkAccountsPage1HeaderElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3HeaderBy,
                AutomationData.WAIT_TIME_10S);
        WebElement linkAccountsPage1Step1LabelElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Step1LabelBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1DetailsElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Step1DetailsBy,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper1Element = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Step3Stepper1By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper2Element = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Step3Stepper2By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1Step1Stepper3Element = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Step3Stepper3By,
                AutomationData.WAIT_TIME_3S);
        WebElement linkAccountsPage1TakeOverSeparatorElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3TakeOverSeparatorBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage1HeaderElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourDCPage1HeaderTXT, true);
        verifyInnerText(linkAccountsPage1Step1LabelElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToDCStep3TXT, true);
        verifyInnerText(linkAccountsPage1Step1DetailsElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToDCStep3DetailsTXT, true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper1Element, "class", "progress complete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper2Element, "class", "progress complete", true);
        verifyElementAttributeText(linkAccountsPage1Step1Stepper3Element, "class", "progress complete", true);
        Assert.assertTrue("Verify separator is present", linkAccountsPage1TakeOverSeparatorElement != null);
    }

    @Override
    public void verifyConfirmationPageBody() throws Exception {
        // check titles
        WebElement linkAccountsPage3BodyTitle1Element = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Title1Body,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage3BodyTitle1Element, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToDCPage3Title1TXT, true);

        WebElement linkAccountsPage3BodyTitle2Element = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3Title2Body,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage3BodyTitle2Element, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToDCPage3Title2TXT, true);

        WebElement linkAccountsPage3BodyRefElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3RefBody,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage3BodyRefElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToDCPage3RefTXT, true);

        WebElement linkAccountsPage3BodyPrintElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3BodyPrint,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage3BodyPrintElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToDCPage3PrintBtnTXT, true);

        WebElement linkYourAccountsPage3BodyYourAccountsElement = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3BodyYourAccounts,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkYourAccountsPage3BodyYourAccountsElement, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToDCPage3YourAccountsTXT, true);

        WebElement linkAccountsPage3OkayBtn = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3OkayBtnBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(linkAccountsPage3OkayBtn, LocaleWeb.LinkBankAccountsToDebitCard.linkAccountsToYourProfilePage3OKAYBtnTXT, true);
        WebElement linkAccountsPage3IMGSuccess = getElementChainedByAndTime(linkYourAccountsPage3, linkYourAccountsPage3BodySuccessIMG,
                AutomationData.WAIT_TIME_3S);
        assertNotNull(linkAccountsPage3IMGSuccess, "Verify image is present on screen");

        List<WebElement> linkYourAccountsPage3BodyLinesElements =
                getElementsChainedByAndTime(linkYourAccountsPage2, linkYourAccountsPage3BodyLinesBy, AutomationData.WAIT_TIME_3S);

        // check that text lines contains text expected
        for (int i = 0; i < linkYourAccountsPage3BodyLinesElements.size(); i++) {
            // column 1
            verifyInnerText(linkYourAccountsPage3BodyLinesElements.get(i), LocaleWeb.LinkBankAccountsToDebitCard.accountTXT + " " + (i + 1));
            verifyInnerText(linkYourAccountsPage3BodyLinesElements.get(i), LocaleWeb.LinkBankAccountsToDebitCard.linkYourAccountsPage1DebitCardPositionTXT);
            verifyInnerText(linkYourAccountsPage3BodyLinesElements.get(i), LocaleWeb.LinkBankAccountsToDebitCard.linkYourAccountsPage1DebitCardNicknameTXT);
            // column 2
            // column 2
            assertThat("Verify values entered before are present", replaceNBSP(linkYourAccountsPage3BodyLinesElements.get(i).getAttribute("innerText")).replaceAll(" ", ""),
                    containsString(getAccountsToBeLinked().get(i).replaceAll(" ", "")));
            assertThat("Verify values entered before are present", replaceNBSP(linkYourAccountsPage3BodyLinesElements.get(i).getAttribute("innerText")).replaceAll(" ", ""),
                    containsString(getDropDownsSelected().get(i).replaceAll(" ", "")));
            assertThat("Verify values entered before are present", replaceNBSP(linkYourAccountsPage3BodyLinesElements.get(i).getAttribute("innerText")).replaceAll(" ", ""),
                    containsString(getAccountNicknames().get(i).replaceAll(" ", "")));
        }
    }

    @Override
    public void clickOkayConfirmationPageBody() throws Exception {
        WebElement okayButton = getElementChainedByAndTime(linkYourAccountsPage3, okayBtnBy,
                AutomationData.WAIT_TIME_3S);
        okayButton.click();
    }


    /**
     * click on checkboxes and validate them
     *
     * @throws Exception
     */
    private void revealAndValidateCheckBoxes() throws Exception {
        // reveal check boxes
        List<String> accountsToBeLinked = getAccountsToBeLinked();
        List<String> accountsAlreadyLinked = getAlreadyLinkedAccountsList();
        linkedAccounts = accountsAlreadyLinked.size();

        // get checkBoxes and text from checkBoxes
        List<WebElement> linkYourAccountsPage1BodyCheckBoxElements =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1CheckBoxBy, AutomationData.WAIT_TIME_3S);
        List<WebElement> linkYourAccountsPage1BodyCheckBoxTextElements =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1CheckBoxText, AutomationData.WAIT_TIME_3S);
        // extract checkBoxes text
        List<String> checkBoxText = new ArrayList<>();
        linkYourAccountsPage1BodyCheckBoxTextElements
                .forEach(webElement -> {
                    checkBoxText.add(webElement.getAttribute("innerText"));
                });

        // validate checkboxes and text
        assertTrue(linkYourAccountsPage1BodyCheckBoxTextElements.size() == accountsToBeLinked.size(),
                "verify that number of potential link accounts from api are the same as the ones from screen");
        for (int i = 0; i < checkBoxText.size(); i++) {
            assertThat("Verify checkboxes text values from api and screen",
                    checkBoxText.get(i).replaceAll(" ", "").replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""),
                    is(equalTo(accountsToBeLinked.get(i).replaceAll(" ", "").replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""))));
        }

        // reset counting if this method is called more than once
        if (countCheckBoxesClicked != 0) {
            countCheckBoxesClicked = 0;
        }
        // click on allowed check boxes
        for (int i = 0; i < linkYourAccountsPage1BodyCheckBoxElements.size(); i++) {
            // up to 10 accounts to be liked so we extract number of already linked accounts
            if (i < 10 - linkedAccounts) {
                linkYourAccountsPage1BodyCheckBoxElements.get(i).click();
                countCheckBoxesClicked = countCheckBoxesClicked + 1;
            }
        }
        // validate checkBoxes again - activated and disabled
        List<WebElement> activatedCheckBoxes =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1CheckEnabledBy, AutomationData.WAIT_TIME_3S);
        WebElement bottomElement = getElementChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1DebitCardYouCanLink, AutomationData.WAIT_TIME_3S);
        scrollToElement(bottomElement);
        List<WebElement> disabledCheckBoxes =
                getElementsChainedByAndTime(linkYourAccountsPage1, linkYourAccountsPage1CheckBoxDisabledBy, AutomationData.WAIT_TIME_3S);

        assertTrue(activatedCheckBoxes.size() == countCheckBoxesClicked, "verify number of activated checkBoxes");
        if (linkYourAccountsPage1BodyCheckBoxElements.size() <= countCheckBoxesClicked) {
            assertTrue(0 == disabledCheckBoxes.size(), "verify number of deactivated checkBoxes");
        } else {
            assertTrue(disabledCheckBoxes.size() == linkYourAccountsPage1BodyCheckBoxElements.size() - countCheckBoxesClicked,
                    "verify number of deactivated checkBoxes");
        }
    }
}
