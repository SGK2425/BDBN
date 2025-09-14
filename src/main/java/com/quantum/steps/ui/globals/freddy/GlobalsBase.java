package com.quantum.steps.ui.globals.freddy;

import com.quantum.interfaces.GlobalsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

import static org.testng.Assert.*;

public abstract class GlobalsBase extends PageObject_Base implements GlobalsInterface {

    // ************************** BDBN Web locators ************************************************

    public static String errorIconXpath = "//*[@id='mainContent']//fdc-in-page-error//img";

    //header icons and components
    public static String headerLogoBMOclass = "bmo-logo-img";
    public static String headerFindUsID = "uhc-location";
    public static String headerContactUsID = "uhc-contactus";
    public static String headerLanguageID = "uhc-language";
    public static String languageTextXpath = "//*[@id='uhc-language']//a";


    // Page Loading
    public static String buttonToLoadPage = "spinner-btn-primary";
    //public static String buttonToLoadPage = "//*[contains(@class, 'mercury no-print')]//*[contains(@class, 'icon medium') and contains(@class, 'settings')]";
    public static String loadingSpinnerOnButton = "//*[contains(@id, 'spinner-btn') and contains(@id, '-spinner')]";
    public static String loadedTickOnButton = "//*[contains(@id, 'spinner-btn') and contains(@id, '-success')]";
    public static String loadingSpinner = "//img[@src='assets/loading.svg' and @alt='loading']";
    public static String loadingPageMessageXpath = String.format("//*[@class='bmo-loading-text' and contains(text(), '%s')]", LocaleWeb.PageLoading.pageLoadingLabel);
    public static String loadCompletionMessageXpath = String.format("//*[contains(text(),'%s')]", LocaleWeb.PageLoading.loadCompletionMessage);

    //************************** Header *************************************************************

    public static By appHeader = By.xpath("//*[contains(@class,'bmo-header')]");
    public static By appHeaderIcon = By.id("hn-bmo-logo");
    public static By appHeaderInbox = By.id("hps-inbox");
    public static By appHeaderHelp = By.id("hps-help");
    public static By loginPageTitle = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.HomePage.headerTitle));
    public static By appHeaderSignOut = By.id("hps-signout");


    //************************** Left Rail *************************************************************
    public static By leftRail = By.id("sn-account-list");
    public static By leftRailGroup = By.xpath(".//div[(@role='list')]");
    public static By leftRailItems = By.xpath(".//span[contains(@class,'fdc-body2 granite account-number')]");
    public static By showMoreDropDown = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.chevronDownLabel));
    public static By showLessDropDown = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.AccountSummary.chevronUpLabel));

    public static By leftRailItemUserIsOn = By.xpath(".//span[@class='side-nav__link-text-name bold']");
    public static By headerLinkHelpContext = By.id("hps-help");
    public static By footer = By.xpath("//*[contains(@class, 'side-nav-layout__footer')]");

    public static By leftRailItemsDivider = By.xpath("//*[@class='side-nav__divider m-1u']");
    public static By leftMenuWidth = By.xpath("//*[@class='side-nav-layout__side-nav']");


    public static String footerXpath = "//*[contains(@class, 'side-nav-layout__footer')]";
    public static String leftRailItemsXpath = "//*[@class='side-nav__link']";


    //************************** Footer Links *************************************************************

    public static By appFooter = By.xpath("//*[contains(@class,'bmo-footer')]");
   /* CHanging locator from Help Center to Accessibility
    public static By appFooterHelp = By.xpath(".//fdc-footer-link[@id='fn-help-no-auth']//a");*/

    public static By appFooterAccessibility = By.xpath(String.format(".//*[starts-with(@id,'fn-accessibility__account-details')]//*[contains(text(), '%s')]", LocaleWeb.Footer.footerAccessibilityText));
    public static By appFooterLegal = By.xpath(String.format(".//*[starts-with(@id,'fn-legal__account-details')]//*[contains(text(), '%s')]", LocaleWeb.Footer.footerLegalText));
    public static By appFooterPrivacy = By.xpath(String.format(".//*[starts-with(@id,'fn-privacy__account-details')]//*[contains(text(), '%s')]", LocaleWeb.Footer.footerPrivacyText));
    public static By appFooterSecurity = By.xpath(String.format(".//*[starts-with(@id,'fn-security__account-details')]//*[contains(text(), '%s')]", LocaleWeb.Footer.footerSecurityText));
    public static By appFooterCDICMember = By.xpath(String.format(".//*[starts-with(@id,'fn-cdic__account-details')]//*[contains(text(), '%s')]", LocaleWeb.Footer.footerCDICText));
    public static By appFooterCDICLogo = By.xpath(".//*[starts-with(@id,'fn-cdic-logo__account-details')]");

    //Full Page ERROR
    public static String fullPageErrorCodeTextXpath = String.format("//*[contains(@class,\"error-code\") and contains(text(),\"%s\")]", BOS_Base.ErrorCodes.PC022033);
    public static String fullPageErrorMessage = String.format("//*[@class=\"error-message\" and contains(.,\"%s\") and contains(.,\"%s\") and contains(.,\"%s\")]", LocaleWeb.FullPageError.message1, LocaleWeb.FullPageError.message2, LocaleWeb.FullPageError.message3);
    public static String fullPageErrorHeader = String.format("//h1[contains(text(),\"%s\")]", LocaleWeb.FullPageError.header);

    //Warning Notifications
    public static String warningMessageTextXpath = String.format("//*[@class='alert-message-wrap']/p[text()='%s']", LocaleWeb.Globals.alertWarningMessage);
    public static String warningMessageBodyTextXpath = String.format("//*[@class='alert-message-wrap']//p[text()='%s']", LocaleWeb.Globals.alertWarningBodyMessage);
    public static String warningMessageCTAXpath = String.format("//*[@class='primary micro' and text()='%s']", LocaleWeb.Globals.alertWarningCTA);
    public static String warningMessageXbuttonXpath = "//*[@class='icon medium granite close']";

    //Stepper
    public static String stepperTitleXpath = String.format("//h1[contains(@class,'stepper-title') and contains(.,'%s')]", LocaleWeb.Stepper.stepperTitle);
    public static String stepperCurrentStepOfOverallStepsXpath = String.format("//span[contains(@class,'step label') and contains(.,'%s')]", LocaleWeb.Stepper.currentStepOfTotalSteps);
    public static String stepperCurrentStepXpath = String.format("//span[contains(@class,'step no-print') and contains(.,'%s')]", LocaleWeb.Stepper.currentStep);

    // **************************************** Components *************************************************************
    // **************************************** ToolTips ***************************************************************
    public static By tooltipWithLinkId = By.xpath("//*[@id='tooltip1']");
    public static By tooltipWithLinkIdBtn = By.id("tooltip1-popover-btn");
    public static By tooltipWithLinkTitleId = By.id("tooltip1-popover-header");
    public static By tooltipWithLinkContentId = By.xpath(".//*[@id='tooltip1-popover-content']//div//div");
    public static By tooltipWithLinkCloseBtnId = By.id("tooltip1-popover-close-btn");
    public static By tooltipWithLinkLinkId = By.id("tooltip1-tooltip-link");
    public static By tooltipNoLinkId = By.id("tooltip2");
    public static By tooltipNoLinkTitleId = By.id("tooltip2-popover-header");
    public static By tooltipNoLinkContentId = By.id("tooltip2-popover-content");
    public static By tooltipNoLinkCloseBtnId = By.id("tooltip2-popover-close-btn");
    public static By popoverId = By.id("popover1");
    public static By popoverIdBtn = By.id("popover1-popover-btn");
    public static By popoverTitleId = By.id("popover1-popover-header");
    public static By popoverContentId = By.id("popover1-popover-content");
    public static By popoverCloseBtnId = By.id("popover1-popover-close-btn");
    public static By footerLinkHelpAndSupportXpath = By.xpath("//*[contains(text(),'Help and support')]");

    //************************************ Modals **********************************************************************
    public static By modalBtn = By.xpath("//*[contains(text(),'Large Modal Long Content')]"); // to be changed when it will be integrated in the app with proper locator
    public static By modalWindow = By.id("global-modal");
    public static By modalWindowCloseBtn = By.id("global-modal-close-button");
    public static By modalWindowTitle = By.id("global-modal-title");
    public static By modalWindowBody = By.xpath(".//*[@class='bmo-container no-print p-1u']");
    public static By btnSpinner = By.id("spinner-btn-primary");
    public static By btnSpinnerLoading = By.id("spinner-btn-primary-spinner");
    public static By btnCheckMark = By.id("spinner-btn-primary-success");

    //************************************ Stepper **********************************************************************
    public static By stepperTitleBy = By.xpath("(//*[starts-with(@class,'takeover-stepper-group')]//fdc-stepper-group//span)[2]");
    public static By stepperProgressBarTextBy = By.xpath("(//*[starts-with(@class,'takeover-stepper-group')]//fdc-stepper-group//span)[1]");
    public static By stepperProgressBarIndicatorsBy = By.xpath(".//*[contains(@class, 'progress-bar-container')]//fdc-stepper//*[contains(@class, 'progress')]");

    //************************************ Takeover **********************************************************************
    public static By takeoverDivBy = By.xpath("//div[@class=\"takeover-container-wrapper\"]");
    public static By takeoverHeaderBy = By.xpath("//*[contains(@id,'takeover-title')]");

    public static By takeoverExitButtonContainerBy = By.xpath("//*[contains(@id,'takeover-bottom-link')]");
    public static By takeoverPrimaryButtonContainerBy = By.xpath("//*[contains(@id,'takeover-primary-button')]");
    public static By takeoverEditButtonContainerBy = By.xpath("//*[contains(@id,'takeover-secondary-button')]");
    public static By takeoverConfirmCancellationStayButtonContainerBy = By.xpath("//*[contains(@id,'takeover-banner-secondary-button')]");
    public static By takeoverConfirmCancellationLeaveButtonContainerBy = By.xpath("//*[contains(@id,'takeover-banner-primary-button')]");

    public static By takeoverExitButtonBy = By.xpath("//fdc-button[@id='takeover-bottom-link']//button");
    public static By takeoverPrimaryButtonBy = By.xpath("//fdc-button[@id='takeover-primary-button']//button");
    public static By takeoverEditButtonBy = By.xpath("(//*[contains(@id,'takeover-secondary-button')])");

    // These can not be chained elements as this is part of an overlay div instead
    public static By takeoverConfirmCancellationHeaderBy = By.xpath("//fdc-overlay-banner//*[contains(@class, 'dismiss-message')]//h2");
    public static By takeoverConfirmCancellationInstructionsBy = By.xpath("//fdc-overlay-banner//*[contains(@class, 'dismiss-body')]");
    public static By takeoverConfirmCancellationStayButtonBy = By.xpath("//fdc-button[contains(@id, 'banner-secondary-button')]//span[contains(@class, 'content-span')]");
    public static By takeoverConfirmCancellationLeaveButtonBy = By.xpath("//fdc-button[contains(@id, 'banner-primary-button')]//span[contains(@class, 'content-span')]");

    //************************************ Error Page - Direct Access **************************************************
    public static By errorPage = By.xpath("//fdc-in-page-error");
    public static By errorPageTitle = By.xpath("//div[@class='grid col-66 md-col-100']");
    public static By errorPageBody = By.xpath("//div[@class='error-message']");
    public static By errorPageBtn = By.xpath("//fdc-button[@color='primary']");

    // ******************************* In page Navigation Error *******************************************************
    public static By inPageNavigation = By.id("bmo-tabs-undefined-wrap");
    public static By tab0 = By.id("undefined-tab-0");
    public static By tab1 = By.id("undefined-tab-1");
    public static By tab2 = By.id("undefined-tab-2");
    public static By tab3 = By.id("undefined-tab-3");
    public static By tab4 = By.id("undefined-tab-4");
    public static By tab5 = By.id("undefined-tab-5");
    public static By tab6 = By.id("undefined-tab-6");
    public static By tab7 = By.id("undefined-tab-7");
    public static By tab8 = By.id("undefined-tab-8");
    public static By tab9 = By.id("undefined-tab-9");
    public static By tabPage = By.xpath("//*[@class='tab-panel active-tab-content']");
    public static By tabs = By.xpath("//ul[@class='tab-list']//li[@role='tab']");
    public static String tabPageTitle = "Tab 2 Content Title"; // to be replaced with locale when is defined

    //************************************ IN LINE Errors **************************************************************
    public static By selectDropDownMenu2 = By.xpath("//select[@id='dd2']");
    public static By parentInputElement = By.xpath("//fdc-input[@id='inputSix']"); // used as parent to grab errors
    public static By inputElement = By.xpath(".//input[@id='inputSix-input']"); // used to enter text

    public static By parentInputElementForTab = By.xpath("//fdc-input[@id='inputFour']"); // used as parent to grab errors
    public static By inputElementTab = By.xpath(".//input[@id='inputFour-input']"); // used to enter text

    public static By parentInputElementWithHelper = By.xpath("//fdc-input[@id='inputOne']"); // used to enter text
    public static By inputElementWithHelper = By.xpath(".//input[@id='inputOne-input']"); // used to enter text
    public static By firstSiblingForHelper = By.xpath(String.format(".//span[contains(text(),'%s')]/preceding-sibling::fdc-inline-error", LocaleWeb.InLineErrors.helperMessageNumeric));
    public static String inputForSingleErrorText = "e"; // to be adapted based on data passed to element when is integrated with app
    public static String inputForMultiErrorText = "multiError"; // to be adapted based on data passed to element when is integrated with app
    public static By inLineErrors = By.xpath(".//fdc-inline-error//span");


    //************************************ Banners **************************************************************

    public static By bannerWindowSuccess = By.xpath("//fdc-notification-banner[@type='success']");
    public static By bannerWindowContent = By.xpath(".//div[@class='alert-message-wrap']");
    public static By bannerWindowCTA = By.xpath(".//fdc-link");
    public static By bannerWindowIconSuccess = By.xpath(".//div//span[@class='notification-icon icon medium success-green']");
    public static By bannerWindowError = By.xpath("//fdc-notification-banner[@type='danger']");
    public static By bannerWindowIconError = By.xpath(".//div//span[@class='notification-icon icon medium error-red']");
    public static By buttonError = By.xpath("//button[contains(text(),'Show error notification')]");
    public static By inlineErrorBannerXpath = By.xpath("//app-inline-error-summary");
    public static By inlineErrorBannerHeadingXpath = By.xpath(String.format("//div[contains(text(),\"%s\")]",LocaleWeb.OverLayBanner.errorInlineHeaderBanner));
    public static By inlineErrorBannerContentXpath = By.xpath(String.format("//p[contains(text(),\"%s\")]",LocaleWeb.OverLayBanner.inlineErrorMsgContent));

    //************************************ DatePicker **************************************************************
    public static By datePickerButton = By.xpath("//button[contains(@class, 'icon-button medium widget-trigger')]");
    public static By datePickerCloseBtn = By.xpath(".//button[contains(@class, 'icon-button medium close-btn')]");

    public static By datePickerShortMedTerm = By.xpath("//*[contains(@class, 'bmo-card hover calendar-widget short-term active')]");
    public static By leftArrowShortMedTerm = By.xpath(".//button[contains(@class, 'icon-button chvy-left medium')]");
    public static By rightArrowShortMedTerm = By.xpath(".//button[contains(@class, 'icon-button chvy-right medium')]");
    public static By selectableShortMedDate = By.xpath(".//div[@role='gridcell' and contains(@class,'selectable')]");
    public static String selectableShortMedAttribute = "data-date";

    public static By datePickerLongTerm = By.xpath("//*[contains(@class, 'calendar-widget-container long-term')]");
    public static By leftArrowLongTerm = By.xpath(".//button[contains(@class, 'icon-button medium chvy-left')]");
    public static By rightArrowLongTerm = By.xpath(".//button[contains(@class, 'icon-button medium chvy-right')]");
    public static By selectableLongTermDate = By.xpath(".//div[@role='gridcell' and @tabindex='0']");
    public static String selectableLongTermAttribute = "innerText";

    //*************************** table
    public static By table = By.xpath("//fdc-table");
    public static By tableList = By.xpath("//fdc-table-list");
    public static By tableHeader = By.xpath(".//thead//tr//th//span[contains(@class,'heading')]");
    public static By tableBody = By.xpath(".//tbody");
    public static By tableRows = By.xpath(".//tr");
    public static By tableData = By.xpath(".//td");
    public static By tableSortIconAttribute = By.xpath(".//span[starts-with(@class,'sorttable')]");
    public static By emptyTableSortIconAttribute = By.xpath(".//span[contains(@class,'sortIcon')]");
    public static By tableEmptyLocator = By.xpath("(//fdc-card//div[starts-with(@class,'showContent')])[3]");
    public static By tableSubTitleEmptyLocator = By.xpath("//fdc-card//div[contains(@class,'empty-container')]//p");
    public static By scrollButtonOnScreen = By.xpath("//fdc-back-to-top");

    public static By accordionLocator = By.xpath(String.format("//fdc-accordion-panel[contains(@label,'%s')]", LocaleWeb.Accordion.fundsOnHold));
    public static By accordionBody = By.xpath(".//*[@class='panel-content']");
    public static By button = By.xpath(".//button");

    //*************************** FILTERS ***************************
    public static By filterModal = By.xpath("//fdc-side-sheet-modal");
    public static By filter = By.xpath("//fdc-filter");

    public static By inPageErrorXpath = By.xpath("//fdc-in-page-error/main[@class='main-content']/div");
    public static By accountTransferIneligibleErrorPageXpath = By.xpath("//app-transfers-no-accounts//div[contains(@class,'container')]");
    public static By accountTransferIneligibleImageXpath = By.xpath(".//img[contains(@src,'Illustration_l_transfer-into-your-account.svg')]");
    public static By eTransferIneligibleErrorPageXpath = By.xpath("//app-emt//div[contains(@class,'main')]//div[contains(@class,'container')]");
    public static By eTransferIneligibleImageXpath = By.xpath(".//img[contains(@src,'assets/images/Illustration_l_amount-plant.svg')]");
    public static By billPaymentIneligibleErrorPageXpath = By.xpath("//app-bill-pay-empty-state//div[contains(@class,'container')]");
    public static By billPaymentIneligibleImageXpath = By.xpath(".//img[contains(@src,'assets/images/Illustration_l_amount-plant.svg')]");
    public static By openANewAccountButtonXpath = By.xpath(String.format(".//fdc-button[contains(@id,'bank-account-link-button-style')]//button//span[contains(text(),'%s')]", LocaleWeb.AccountTransfers.openNewAcctTxt));
    public static By backToAccountsLink = By.xpath(String.format("//fdc-link//*[contains(text(), '%s')]", LocaleWeb.Globals.backToAccountCTA));
    public static By tableEmptyImage = By.xpath("//app-bank-account-transactions//img[@src=\"assets/images/Illustration_s_empty-ledger.svg\"]");

    /**************************
     * **********METHODS********
     **************************/

    //Full Page ERROR
    @Override
    public void verifyErrorIcon() throws Exception {
        Logger.logAction(String.format("Checking error icon on in page error"));
        waitForElementToLoadBy(By.xpath(errorIconXpath), AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void verifyErrorHeader() throws Exception {
        Logger.logAction(String.format("Checking Header of In page error"));
        waitForElementToLoadBy(By.xpath(fullPageErrorHeader), AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void verifyErrorText() throws Exception {
        Logger.logAction(String.format("Checking Error description text of In page error"));
        waitForElementToLoadBy(By.xpath(fullPageErrorMessage), AutomationData.WAIT_TIME_30S);

    }

    @Override
    public void verifyErrorCodeText() throws Exception {
        Logger.logAction(String.format("Checking Error Code text In page error"));
        waitForElementToLoadBy(By.xpath(fullPageErrorCodeTextXpath), AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void clickOnButtonToLoadPage() throws Exception {
        Logger.logAction(String.format("Clicking A Button that requires a page refresh/load"));
        findElementAndClickByID(buttonToLoadPage);
    }

    @Override
    public void verifyPageLoading() throws Exception {
        Logger.logAction(String.format("Checking whether the page is loading"));
        waitForElementToLoadBy(By.xpath(loadingSpinnerOnButton), AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void verifyPageLoadingMessage() throws Exception {
        Logger.logAction(String.format("Checking Page Loading Text"));
        waitForElementToLoadBy(By.xpath(loadingPageMessageXpath), AutomationData.WAIT_TIME_3S);
    }

    @Override
    public void verifyPageNoLongerLoading() throws Exception {
        Logger.logAction(String.format("Checking To Ensure Page is No Longer Loading"));
        waitForElementToDisappearBy(By.xpath(loadingSpinnerOnButton), AutomationData.WAIT_TIME_3S);
    }

    @Override
    public void verifyPageDisplayed() throws Exception {
        Logger.logAction("Checking To Ensure Page is Displayed");
        throw new Exception("Not yet implemented for OLB Refresh");
    }

    @Override
    public void clickButtonToSubmitForm() throws Exception {
        Logger.logAction("Submitting Form");
        findElementAndClickByID(buttonToLoadPage);
    }

    @Override
    public void verifyTickIsVisibleOnButton() throws Exception {
        Logger.logAction("Verifying Tick Is Visible On The Button Once Page Has Been Loaded");
        waitForElementToLoadBy(By.xpath(loadedTickOnButton), AutomationData.WAIT_TIME_3S);
    }

    public void verifyWarningMessageAndComponents(String warnXpath) throws Exception {
        waitForElementToLoadBy(By.xpath(warnXpath), AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(By.xpath(warningMessageTextXpath), AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(By.xpath(warningMessageBodyTextXpath), AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(By.xpath(warningMessageCTAXpath), AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(By.xpath(warningMessageXbuttonXpath), AutomationData.WAIT_TIME_30S);
    }

    public void clickCloseButtonWarningMessage() throws Exception {
        scrollToFindElement(warningMessageXbuttonXpath);
        clickElementByXPath(warningMessageXbuttonXpath);
    }

    @Override
    public void clickCTALinkAndVerifyLocation(String linkXpath, String confirmHeader) throws Exception {
        clickElementByXPath(linkXpath);
        waitForElementToLoadBy(By.xpath(String.format("//*[text()='%s']", confirmHeader)), AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void waitForPageAfterLoginToLoad() throws Exception {
        findDisplayedElementFromElementsByAndTime(By.xpath(GlobalsWeb.leftRailItemsXpath), AutomationData.WAIT_TIME_30S);
        // waitForElementToLoadBy(By.xpath(GlobalsWeb.leftRailItemsXpath), AutomationData.WAIT_TIME_30S);
    }


    @Override
    public void scrollInWebPage() throws Exception {
        Logger.logAction(String.format("Scroll in Web Page"));
        WebElement el = findElementBy(By.xpath(footerXpath));
        scrollToElement(el);
    }

    //Header methods
    public void verifyHeaderComponents() throws Exception {
        waitForElementToLoadBy(By.id(headerFindUsID), AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(By.id(headerContactUsID), AutomationData.WAIT_TIME_30S);
        waitForElementToLoadBy(By.id(headerLanguageID), AutomationData.WAIT_TIME_30S);
    }


    public void verifyBMOLogo() throws Exception {
        waitForElementToLoadBy(By.className(headerLogoBMOclass), AutomationData.WAIT_TIME_30S);
    }

    public void toggleSystemLanguage() throws Exception {
        try {
            Logger.logAction("Verifying toggle from one language to another");
            waitForElementToLoadBy(By.id(headerLanguageID), AutomationData.WAIT_TIME_30S);
            String initialLang = getElementText(languageTextXpath);
            findElementAndClickByID(headerLanguageID);
            String opposite_lang = getElementText(languageTextXpath);
            Assert.assertNotEquals(opposite_lang, initialLang);
        } catch (Exception e) {
            throw new Exception("Language is not defined or toggle language did not work!!");
        }
    }

    @Override
    public void verifyStepperTitle(String expectedStepperTitle) throws Exception {
        String actualStepperTitle = getWebElementText(stepperTitleXpath);
        Assert.assertEquals(expectedStepperTitle, actualStepperTitle, String.format(
                "Actual stepper title '%s' does not match expected stepper title '%s'", actualStepperTitle, expectedStepperTitle));
    }

    @Override
    public void verifyStepperStepOfTotalSteps(String currentStep, String totalSteps) throws Exception {
        String expectedCurrentStepOfTotalSteps = LocaleWeb.Stepper.step + " " + currentStep + " " + LocaleWeb.Stepper.of + " " + totalSteps + "- ";
        String actualCurrentStepOfTotalSteps = getWebElementText(stepperCurrentStepOfOverallStepsXpath);

        Assert.assertEquals(expectedCurrentStepOfTotalSteps, actualCurrentStepOfTotalSteps,
                String.format("Actual step no. '%s' (of format Step x Of y) does not match expected step no. '%s'",
                        actualCurrentStepOfTotalSteps, expectedCurrentStepOfTotalSteps));
    }

    @Override
    public void verifyCurrentStepperStep(String currentStep) throws Exception {
        String expectedCurrentStep = LocaleWeb.Stepper.step + " " + currentStep;
        String actualCurrentStep = getWebElementText(stepperCurrentStepXpath);
        Assert.assertEquals(expectedCurrentStep, actualCurrentStep,
                String.format("Actual step no. '%s' does not match expected step no. '%s'",
                        actualCurrentStep, expectedCurrentStep));
    }


    public void clickLinkByLinkText(String linkText) throws Exception {
        Logger.logAction(String.format("Clicking on '%s' link", linkText));
        waitForElementToLoadBy(By.xpath("//a[contains(text(), '" + linkText + "')]"), AutomationData.WAIT_TIME_30S);
        WebElement fLink = findElementBy(By.xpath("//a[contains(text(), '" + linkText + "')]"));
        fLink.click();
    }

    public void verifyHelpCentreLinkNavigationPostSignIn() throws Exception {
        Logger.logAction(String.format("Verify navigated URL for Help Centre footer link "));
        verifyLinkNavigation(LocaleWeb.Footer.footerPostSignInHelpCentreNavigationURLText);
    }

    /*************************************************************************
     * Components in isolation
     *************************************************************************
     */

    @Override
    public void selectModal() throws Exception {
        WebElement modal = findElementByAndTime(modalBtn, AutomationData.WAIT_TIME_20S);
        modal.click();
    }

    @Override
    public void verifyModalIsOpen() throws Exception {
        Modal modalWin = new Modal(modalWindow);
        Boolean isVisible = modalWin.isModalOpen(AutomationData.WAIT_TIME_20S);
        assertTrue(isVisible, "Check modal window is present on screen");
    }

    @Override
    public void userSelectModalCloseBtn() throws Exception {
        Modal modalWin = new Modal(modalWindow);
        modalWin.clickOnModalCloseBtn(modalWindowCloseBtn, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyModalIsClosed() throws Exception {
        Modal modalWin = new Modal(modalWindow);
        Boolean isVisible = modalWin.verifyModalIsClosed(AutomationData.WAIT_TIME_20S);
        assertFalse(isVisible, "Check modal window is closed on screen");
    }

    @Override
    public void clickOutsideModal() throws Exception {
        Modal modalWin = new Modal(modalWindow);
        modalWin.clickOutsideModal(modalWindowCloseBtn, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyTitleAndBodyForModal() throws Exception {
        Modal modalWin = new Modal(modalWindow);
        String titleText = modalWin.getModalTileOrBodyText(modalWindowTitle, AutomationData.WAIT_TIME_20S);
        String bodyText = modalWin.getModalTileOrBodyText(modalWindowBody, AutomationData.WAIT_TIME_20S);
        Logger.logWarning(String.format("Title - %s and body - %s", titleText, bodyText));
        modalWin.clickOnModalCloseBtn(modalWindowCloseBtn, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyErrorPageIsDisplayed() {
        Boolean isDisplayed = false;
        try {
            isDisplayed = isElementExistsOnScreenBy(errorPage, AutomationData.WAIT_TIME_20S);
        } catch (Exception e) {
            e.printStackTrace();
        }
        assertTrue(isDisplayed, "Check Error window is present on screen");
    }

    @Override
    public void verifyErrorPageTitleIsDisplayed() {
        WebElement pageTitle = null;
        try {
            pageTitle = getElementChainedByAndTime(errorPageTitle, errorPage, AutomationData.WAIT_TIME_20S);
        } catch (Exception e) {
            Logger.logAction(String.format("Exception : ", e.getMessage()));
        }
        assertNotNull(pageTitle, "Check Error window title is present on screen");
    }

    @Override
    public void verifyErrorPageBodyIsDisplayed() {
        WebElement pageBody = null;
        try {
            pageBody = getElementChainedByAndTime(errorPageBody, errorPage, AutomationData.WAIT_TIME_20S);
        } catch (Exception e) {
            Logger.logAction(String.format("Exception : ", e.getMessage()));
        }
        assertNotNull(pageBody, "Check Error window body is present on screen");
    }

    @Override
    public void verifyErrorPageButtonIsDisplayed() {
        WebElement pageButton = null;
        try {
            pageButton = getElementChainedByAndTime(errorPageBtn, errorPage, AutomationData.WAIT_TIME_20S);
        } catch (Exception e) {
            Logger.logAction(String.format("Exception : ", e.getMessage()));
        }
        assertNotNull(pageButton, "Check Error window button is present on screen");
    }

    @Override
    public void selectErrorPageButton() {
        try {
            WebElement pageErrorBtn = getElementChainedByAndTime(errorPageBtn, errorPage, AutomationData.WAIT_TIME_20S);
            pageErrorBtn.click();
        } catch (Exception e) {
            Logger.logAction(String.format("Exception : ", e.getMessage()));
            e.printStackTrace();
        }
    }

    @Override
    public void verifyPreviousPageMenu() {
        Boolean isPresent = isElementExistsOnScreenBy(errorPage, AutomationData.WAIT_TIME_20S);
        assertFalse(isPresent, "Check error page is not present on screen");
    }

    @Override
    public void checkAccordion() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String accountWithTrx = "";
        accountWithTrx = AutomationData.getDataFromExcel("actSummary", "Chequing");
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(accountWithTrx));

        Accordion acc = new Accordion(accordionLocator, accordionBody, button);
        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
        Boolean isExpanded = acc.isExpanded(AutomationData.WAIT_TIME_10S);
        if (!isExpanded) {
            assertFalse(acc.isExpanded(AutomationData.WAIT_TIME_10S), "Accordion is Expanded ?");
            acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
        }

        String accBody = acc.getAccordionContent(AutomationData.WAIT_TIME_10S);
        assertTrue(accBody.contains("funds-on-hold works!"));
        acc.verifyAccordionContainsTxtByPassedText("funds-on-hold works!", AutomationData.WAIT_TIME_5S);
        assertTrue(acc.isExpanded(AutomationData.WAIT_TIME_5S), "Accordion is Expanded");
    }

    @Override
    public void checkAcctDropDownList() throws Exception {
        List<String> acctList = new ArrayList<>();

        acctList = common.getAcctListDropDown(AutomationData.ACCT_DROPDOWN_LIST.PAYBILL);
        Logger.logAction(acctList.toString());

        acctList = common.getAcctListDropDown(AutomationData.ACCT_DROPDOWN_LIST.TRANSFERFROM);
        Logger.logAction(acctList.toString());

        acctList = common.getAcctListDropDown(AutomationData.ACCT_DROPDOWN_LIST.TRANSFERTO);
        Logger.logAction(acctList.toString());
    }

    @Override
    public void validateEmptyDefaultTable() throws Exception {
        String emptyTableText = findElementBy(tableEmptyLocator).getAttribute("innerText");
        assertEquals(emptyTableText,LocaleWeb.Table.emptyTitleDefault,
                String.format("Expected text '%s' not seen in actual '%s'", LocaleWeb.Table.emptyTitleDefault, emptyTableText));

        String tableSubTitle = findElementBy(tableSubTitleEmptyLocator).getAttribute("innerText");
        assertEquals(tableSubTitle, LocaleWeb.Table.emptySubTitleFiltering, "Check if empty subtitle is the one expected");

        assertTrue(isElementExists(tableEmptyImage),"Check if empty image is NOT there");
    }


    @Override
    public void navigateToMessageCentre() throws Exception {
        HeaderFooter header = new HeaderFooter(GlobalsWeb.appHeader);
        header.navigateToMessageCentre();
    }

    @Override
    public void validateAccountTransferInEligibleErrorPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(accountTransferIneligibleErrorPageXpath, AutomationData.WAIT_TIME_20S);
        common.checkImageElementOnScreen(new ByChained(accountTransferIneligibleErrorPageXpath, accountTransferIneligibleImageXpath));
        waitForElementToPresentAndDisplayed(new ByChained(accountTransferIneligibleErrorPageXpath, openANewAccountButtonXpath), AutomationData.WAIT_TIME_10S);
        String errorPageTxt = findElementBy(accountTransferIneligibleErrorPageXpath).getAttribute("innerText");
        Assert.assertTrue(errorPageTxt.contains(LocaleWeb.Globals.sorryCreditCardLoginWontWork),
                String.format("Expected text '%s' not seen in actual '%s'", LocaleWeb.Globals.sorryCreditCardLoginWontWork, errorPageTxt));
        Assert.assertTrue(errorPageTxt.contains(LocaleWeb.Globals.useDebitForMoveMoney),
                String.format("Expected text '%s' not seen in actual '%s'", LocaleWeb.Globals.useDebitForMoveMoney, errorPageTxt));
    }

    @Override
    public void validateETransferInEligibleErrorPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(eTransferIneligibleErrorPageXpath, AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(new ByChained(eTransferIneligibleErrorPageXpath, eTransferIneligibleImageXpath), AutomationData.WAIT_TIME_10S);
        waitForElementToPresentAndDisplayed(new ByChained(eTransferIneligibleErrorPageXpath, openANewAccountButtonXpath), AutomationData.WAIT_TIME_10S);
        String errorPageTxt = findElementBy(eTransferIneligibleErrorPageXpath).getAttribute("innerText");
        Assert.assertTrue(errorPageTxt.contains(LocaleWeb.Globals.sorryCreditCardLoginWontWork),
                String.format("Expected text '%s' not seen in actual '%s'", LocaleWeb.Globals.sorryCreditCardLoginWontWork, errorPageTxt));
        Assert.assertTrue(errorPageTxt.contains(LocaleWeb.Globals.useDebitForMoveMoney),
                String.format("Expected text '%s' not seen in actual '%s'", LocaleWeb.Globals.useDebitForMoveMoney, errorPageTxt));
    }

    @Override
    public void validateBillPaymentInEligibleErrorPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(billPaymentIneligibleErrorPageXpath, AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(new ByChained(billPaymentIneligibleErrorPageXpath, billPaymentIneligibleImageXpath), AutomationData.WAIT_TIME_10S);
        waitForElementToPresentAndDisplayed(new ByChained(billPaymentIneligibleErrorPageXpath, openANewAccountButtonXpath), AutomationData.WAIT_TIME_10S);
        String errorPageTxt = findElementBy(billPaymentIneligibleErrorPageXpath).getAttribute("innerText");
        Assert.assertTrue(errorPageTxt.contains(LocaleWeb.Globals.sorryCreditCardLoginWontWork),
                String.format("Expected text '%s' not seen in actual '%s'", LocaleWeb.Globals.sorryCreditCardLoginWontWork, errorPageTxt));
        Assert.assertTrue(errorPageTxt.contains(LocaleWeb.Globals.useDebitForMoveMoney),
                String.format("Expected text '%s' not seen in actual '%s'", LocaleWeb.Globals.useDebitForMoveMoney, errorPageTxt));
    }

    @Override
    public void clickBackToAccountsLink() throws Exception {
        common.scrollAndClickElement(backToAccountsLink);
    }

    @Override
    public boolean isTableList() throws Exception {
        return isElementExistsOnScreenBy(new ByChained(table, tableList), AutomationData.WAIT_TIME_1S);
    }
}