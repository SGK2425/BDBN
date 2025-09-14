package com.quantum.steps.ui.globals.freddy;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.qmetry.qaf.automation.step.QAFTestStepProvider;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.testng.Assert.*;


@QAFTestStepProvider
public class GlobalsSteps extends PageObject_Base {
    /**
     * Verify user is on Globals Page.
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("In Page Error is shown")
    public void verifyInPageError() throws Exception {
        globalsNavigation.verifyErrorIcon();
    }

    /**
     * Verify user can view Illustration Title, text error code and associated copy
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Inspect In Page Illustration, Title, Text And Error Code")
    public void verifyErrorContent() throws Exception {
        globalsNavigation.verifyErrorHeader();
        globalsNavigation.verifyErrorText();
        globalsNavigation.verifyErrorCodeText();
    }

    /************************************************************
     * Page Loading Notifications
     ***********************************************************/

    /**
     * Click a button that requires a page load/refresh
     *
     * @throws Exception
     */
    @QAFTestStep
    @Given("User Selects a Button that Requires a Page Load or Refresh")
    public void userClicksOnButtonPageLoads() throws Exception {
        globalsNavigation.clickOnButtonToLoadPage();
    }

    /**
     * Verify Page is Loading
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Indicate to the User that the Page is Loading")
    public void verifyPageIsLoading() throws Exception {
        globalsNavigation.verifyPageLoading();
        globalsNavigation.verifyPageLoadingMessage();
    }

    /**
     * Verify page is loaded, i.e, loading spinner is no longer visible
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Page is Loaded and Ready to be Displayed")
    public void verifyPageLoaded() throws Exception {
        globalsNavigation.verifyPageNoLongerLoading();
    }

    /**
     * Verify Page is Displayed
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Display the Loaded Page")
    public void verifyPageDisplayed() throws Exception {
        globalsNavigation.verifyPageDisplayed();
    }

    /**
     * Submit a Form that Would Require A Page Load
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("User Submits a Form")
    public void submitAForm() throws Exception {
        globalsNavigation.clickButtonToSubmitForm();
    }

    /**
     * Verify User has been Notified that the Page has been Loaded
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Indicate Load Completion To The User")
    public void verifyNotificationOfLoadedPage() throws Exception {
        globalsNavigation.verifyTickIsVisibleOnButton();
    }

    @QAFTestStep
    @Then("^Display the left rail in the following order Accounts, Offers, Money Movement, Help and Support$")
    public void displayLeftRailInTheProperOrder() throws Exception {
        //globalsNavigation.validateLeftRail();
        SoftAssert softAssertion = new SoftAssert();
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems, GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        //create expected result
        String bankingExpected = LocaleWeb.Banking.labelPayBill + LocaleWeb.Banking.labelAcctTransfers +
                LocaleWeb.Banking.labelEMT + LocaleWeb.Banking.labelWU_MS;
        String helpSupportExpected = LocaleWeb.HelpSupport.labelQuestion + LocaleWeb.HelpSupport.labelAppointment +
                LocaleWeb.HelpSupport.labelBranch + LocaleWeb.HelpSupport.labelMessage;

        // get elements from App
        List<String> leftMenuFromApp = lr.getLeftRailGroupsText(AutomationData.WAIT_TIME_20S);

        softAssertion.assertEquals(leftMenuFromApp.size(), 4, "Check number of groups");
        softAssertion.assertTrue(leftMenuFromApp.get(0).contains(LocaleWeb.AccountSummary.headerLabel.replace(" ", "")), "check group Account Summary");
        softAssertion.assertTrue(leftMenuFromApp.get(1).contains(LocaleWeb.Offers.labelOffers.replace(" ", "")), "check group Offers");
        // remove special characters "©↵"
        softAssertion.assertEquals(leftMenuFromApp.get(2), bankingExpected.replaceAll("[^\\p{IsDigit}\\p{IsAlphabetic}]", ""), "check group Banking");
        softAssertion.assertEquals(leftMenuFromApp.get(3), helpSupportExpected.replaceAll("[^\\p{IsDigit}\\p{IsAlphabetic}]", ""), "check group Help Support");
        softAssertion.assertAll();
    }

    @QAFTestStep
    @Then("^Indicate which left navigation menu item the user is in$")
    public void indicateWhichLeftNavigationMenuItemTheUserIsIn() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String userOnTxt = lr.getItemTextUserIsOn(GlobalsWeb.leftRailItemUserIsOn, AutomationData.WAIT_TIME_5S);
        assertTrue(userOnTxt.equals(LocaleWeb.AccountSummary.headerLabel), "check if user is parked on proper item");
    }

    @QAFTestStep
    @When("^User scrolls$")
    public void userScrolls() throws Exception {
        globalsNavigation.scrollInWebPage();
    }

    @QAFTestStep
    @Then("^Scroll the menu with the in page content and menu is not sticky$")
    public void scrollTheMenuWithTheInPageContentAndMenuIsNotSticky() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        lr.verifyLeftMenuIsNotSticky(AutomationData.WAIT_TIME_20S, GlobalsWeb.footer);
    }

    @QAFTestStep
    @When("^User load the page$")
    public void userLoadThePage() throws Exception {
        globalsNavigation.waitForPageAfterLoginToLoad();
    }

    @QAFTestStep
    @Then("^Indicate to user that focus is on for the menu item$")
    public void indicateToUserThatFocusIsOnForTheMenuItemClicked() throws Exception {
        Logger.logAction("Check focus for LeftRail menu Items");
        SoftAssert softAssertion = new SoftAssert();
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String focusResult = lr.getFocusForItems(AutomationData.WAIT_TIME_20S);
        softAssertion.assertTrue("".equals(focusResult), String.format("check focus on Menu Items. Result is: %s", focusResult));
        softAssertion.assertAll();
    }

    @QAFTestStep
    @When("^User focus and selects the menu item page focus is present$")
    public void userFocusAndSelectsTheMenuItem() throws Exception {
        SoftAssert softAssertion = new SoftAssert();
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String pageFocusAfterItemIsClicked = lr.getFocusPageForItemClicked(AutomationData.WAIT_TIME_20S);
        softAssertion.assertTrue("".equals(pageFocusAfterItemIsClicked),
                String.format("Check focus after user click on LeftRail Menu. result %s", pageFocusAfterItemIsClicked));
        softAssertion.assertAll();
    }

    @QAFTestStep
    @Then("^User focus on item and selects page component item focus is lost$")
    public void userFocusAndSelectsPageComponentItemFocusIsLost() throws Exception {
        Logger.logAction(String.format("Check  Menu Item focus after user clicked on page component "));
        SoftAssert softAssertion = new SoftAssert();
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String focusItemsLost = lr.getLostFocusForItems(AutomationData.WAIT_TIME_20S, GlobalsWeb.appHeaderIcon);
        softAssertion.assertTrue("".equals(focusItemsLost),
                String.format("check if focus items is lost when clicking on context page. result %s", focusItemsLost));
        softAssertion.assertAll();
    }

    @QAFTestStep
    @Then("^Verify that no white spaces between items$")
    public void verifyThatNoWhiteSpacesBetweenItems() throws Exception {
        SoftAssert softAssertion = new SoftAssert();
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String itemsHeightMessage = lr.leftItemsHeight(AutomationData.WAIT_TIME_20S, GlobalsWeb.leftRailItemsDivider);
        softAssertion.assertTrue("".equals(itemsHeightMessage),
                String.format("check if items height is the same. result %s", itemsHeightMessage));
        softAssertion.assertAll();
    }

    @QAFTestStep
    @Then("^Verify that menu width doesn't extend outside of the left nav bar$")
    public void verifyThatMenuWidthDoesnTExtendOutsideOfTheLeftNavBar() throws Exception {
        SoftAssert softAssertion = new SoftAssert();
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String itemsWidthMessage = lr.leftItemsWidth(AutomationData.WAIT_TIME_20S, GlobalsWeb.leftMenuWidth);
        softAssertion.assertTrue("".equals(itemsWidthMessage),
                String.format("check if items width is the same. result %s", itemsWidthMessage));
        softAssertion.assertAll();
    }

    @QAFTestStep
    @Then("^Display the left rail Money Movement in the following order Pay Bill, Transfer, EMT, WU/MS$")
    public void displayTheLeftRailMoneyMovementInProeprOrder() throws Exception {
        Boolean isInInOrder = false;
        //create expected result
        String expectedLabels = LocaleWeb.Banking.labelPayBill + LocaleWeb.Banking.labelAcctTransfers +
                LocaleWeb.Banking.labelEMT + LocaleWeb.Banking.labelWU_MS;

        SoftAssert softAssertion = new SoftAssert();
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);

        // get elements from App
        List<String> leftMenuFromApp = lr.getLeftRailGroupsText(AutomationData.WAIT_TIME_20S);

        for (String el : leftMenuFromApp) {
            // remove special characters "©↵"
            if (el.equals(expectedLabels.replaceAll("[^\\p{IsDigit}\\p{IsAlphabetic}]", "")))
                isInInOrder = true;
        }
        softAssertion.assertEquals(leftMenuFromApp.size(), 4, "Check number of groups");
        softAssertion.assertTrue(isInInOrder, "check if banking elements are in order");
        softAssertion.assertAll();
    }

    @QAFTestStep
    @And("^User click on Offers Item and validate Offers page$")
    public void userClickOnOffersItem() throws Exception {
        Logger.logAction(String.format("Click on Left Rail item '%s'", LocaleWeb.Offers.labelOffers));
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, LocaleWeb.Offers.labelOffers);
        lr.verifyNavigationFromMenuItem(LocaleWeb.Offers.offersURLtext);
    }


    @QAFTestStep
    @Then("^Check Banking Links$")
    public void userClickOnPayBillItem() throws Exception {
        Logger.logAction(String.format("Click on Left Rail item '%s'", LocaleWeb.Banking.labelPayBill));

        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);

        lr.clickLeftItemByText(AutomationData.WAIT_TIME_5S, LocaleWeb.Banking.labelPayBill);
        lr.verifyNavigationFromMenuItem(LocaleWeb.Banking.payBillURLText);

        lr.clickLeftItemByText(AutomationData.WAIT_TIME_5S, LocaleWeb.Banking.labelAcctTransfers);
        lr.verifyNavigationFromMenuItem(LocaleWeb.Banking.acctTransferURLText);

        lr.clickLeftItemByText(AutomationData.WAIT_TIME_5S, LocaleWeb.Banking.labelWU_MS);
        lr.verifyNavigationFromMenuItem(LocaleWeb.Banking.wumsURLText);

        lr.clickLeftItemByText(AutomationData.WAIT_TIME_5S, LocaleWeb.Banking.labelEMT);
        lr.verifyNavigationFromMenuItem(LocaleWeb.Banking.emtURLText);

    }

    /*********************************
     * Warning notifications
     ***********************************
     **/

    /**
     * Verify user can view Warning Message content and components
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Verify Warning Message Components are loading")
    public void verifyWarningMessage() throws Exception {
        String warnXpathLocator = "//*[@class='alert-notification alert-warning']"; //temporary until UI is given
        globalsNavigation.verifyWarningMessageAndComponents(warnXpathLocator);
    }

    /**
     * Verify user can close warning message.
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Warning Message Close button works to hide warning message")
    public void closeWarningNotification() throws Exception {
        globalsNavigation.clickCloseButtonWarningMessage();
    }

    /**
     * Verify user jump to CTA.
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Link jumping Page to is Correct from CTA")
    public void warningMessageJumpToCTA(String header) throws Exception {
        String linkXpath = "TODO: Implement in PODS";
        globalsNavigation.clickCTALinkAndVerifyLocation(linkXpath, header);
    }

    /**
     * Verify navigated Page is Correct from Help centre footer link when user is logged in OLB
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Post-SignIn Verify Help centre Footer Link Navigation$")
    public void verifyPostSignInHelpCentreFooterLinkNavigation() throws Exception {
        globalsNavigation.verifyHelpCentreLinkNavigationPostSignIn();
    }


    /*************************************************************************
     * Components in isolation
     *************************************************************************
     */

    // to be deleted when components are integrated in app - just temp step to test tooltips locally
    @QAFTestStep
    @Given("^User loaded components page$")
    public void userLoadedComponentsPage() throws Exception {
        //getDriver().get("https://10.193.42.32/banking/resources/components?freddy=");
        launchAppByName("comp");
        waitForPageToLoad();
        waitForElementToLoadBy(GlobalsWeb.appHeaderIcon, AutomationData.WAIT_TIME_60S);
        //globalsNavigation.verifyIconIsPresent();
    }

    /**
     * Verify BMO Logo on pre-login home page.
     *
     * @throws Exception
     */
    @QAFTestStep
    @When("Home Page logo loads")
    public void verifyHomePageLogoLoads() throws Exception {
        globalsNavigation.verifyBMOLogo();
    }

    /**
     * Verify BMO all 3 header buttons on on pre-login home page.
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("Verify Components Load on Header: Find Us, Contact Us and Language")
    public void verifyHeaderLinksLoad() throws Exception {
        globalsNavigation.verifyHeaderComponents();
    }

    /**
     * Toggle language and return current language
     *
     * @throws Exception
     */
    @QAFTestStep
    @And("Verify Toggle language from Header")
    public void toggleLanguage() throws Exception {
        Logger.logAction("Toggle to French");
        globalsNavigation.toggleSystemLanguage();
        Logger.logAction("Toggle again to English");
        globalsNavigation.toggleSystemLanguage();
    }

    @QAFTestStep
    @Given("^User has signed on$")
    public void userHasSignedOn() throws Exception {
        findDisplayedElementFromElementsByAndTime(GlobalsWeb.appHeaderInbox, AutomationData.WAIT_TIME_20S);
        //waitForElementToLoadBy(GlobalsWeb.appHeaderInbox, AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @When("^Modal is selected$")
    public void modalIsSelected() throws Exception {
        globalsNavigation.selectModal();
    }

    @QAFTestStep
    @And("^Verify modal is open$")
    public void verifyModalIsOpen() throws Exception {
        globalsNavigation.verifyModalIsOpen();
    }

    @QAFTestStep
    @And("^User selects modal close button$")
    public void userSelectsModalCloseButton() throws Exception {
        globalsNavigation.userSelectModalCloseBtn();
    }

    @QAFTestStep
    @Then("^Verify modal is closed$")
    public void verifyModalIsClosed() throws Exception {
        globalsNavigation.verifyModalIsClosed();
    }

    @QAFTestStep
    @When("^User refresh browser$")
    public void userRefreshBrowser() throws Exception {
        common.refreshBrowser();
        acceptBrowserAlert();
    }

    @QAFTestStep
    @When("^User press ESC key$")
    public void userPressESC() throws Exception {
        common.pressKey(Keys.ESCAPE);
    }

    @QAFTestStep
    @When("^User click outside modal$")
    public void userClickOutsideModal() throws Exception {
        globalsNavigation.clickOutsideModal();
    }

    @Then("^Modal Title and Body should be displayed$")
    public void modalTitleAndBodyShouldBeDisplayed() throws Exception {
        globalsNavigation.verifyTitleAndBodyForModal();
    }

    @QAFTestStep
    @And("^User select Show More Accounts$")
    public void userSelectShowMoreItems() throws Exception {
        //globalsNavigation.clickOnShowMoreAccounts();
        if (isElementExistsOnScreenBy(GlobalsWeb.showMoreDropDown, AutomationData.WAIT_TIME_20S)) {
            WebElement chevron = findElementBy(GlobalsWeb.showMoreDropDown);
            chevron.click();
        }
    }

//    @Then("^User select on Show Less Accounts$")
//    public void userClickOnShowLessAccounts() throws Exception {
//        globalsNavigation.clickOnShowLessAccounts();
//    }

    @QAFTestStep
    @When("^Error page is displayed$")
    public void errorPageIsDisplayed() throws Exception {
        globalsNavigation.verifyErrorPageIsDisplayed();
    }

    @QAFTestStep
    @Then("^Page Title is displayed$")
    public void pageTitleIsDisplayed() {
        globalsNavigation.verifyErrorPageTitleIsDisplayed();
    }

    @QAFTestStep
    @And("^Page body is displayed$")
    public void pageBodyIsDisplayed() {
        globalsNavigation.verifyErrorPageBodyIsDisplayed();
    }

    @QAFTestStep
    @And("^Page button is displayed$")
    public void pageButtonIsDisplayed() {
        globalsNavigation.verifyErrorPageButtonIsDisplayed();
    }

    @QAFTestStep
    @When("^User selects Error Page Button$")
    public void userSelectsErrorPageButton() {
        globalsNavigation.selectErrorPageButton();
    }

    @QAFTestStep
    @Then("^Navigate the user to the Menu they attempted accessing$")
    public void navigateTheUserToTheMenuTheyAttemptedAccessingErrorPage() {
        globalsNavigation.verifyPreviousPageMenu();
    }

    @QAFTestStep
    @When("^User has loaded page with in page navigation$")
    public void userHasLoadedPageWithInPageNavigation() {
        InPageNavigation ipn = new InPageNavigation(GlobalsWeb.inPageNavigation);
        ipn.isPagePresent(AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @And("^User selects tab from the in page navigation and tab is highlighted$")
    public void userSelectsTabFromTheInPageNavigation() throws Exception {
        InPageNavigation ipn = new InPageNavigation(GlobalsWeb.inPageNavigation);
        ipn.assertAttributeIsPresentAfterClick(GlobalsWeb.tab0, "aria-selected", "true",
                "Check if tab user is on is highlighted", AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @Then("^User selects tab from the in page navigation and page for tab is selected$")
    public void userSelectsTabFromTheInPageNavigationAndPageForTabIsSelected() throws Exception {
        InPageNavigation ipn = new InPageNavigation(GlobalsWeb.inPageNavigation);
        ipn.assertIsPresentAfterClick(GlobalsWeb.tab1, GlobalsWeb.tabPage, GlobalsWeb.tabPageTitle,
                "Check if tabPage title is present", AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @Then("^Only maximum six tabs should to be displayed$")
    public void onlyMaximumSixTabsNeedsToBeDisplayed() throws Exception {
        InPageNavigation ipn = new InPageNavigation(GlobalsWeb.inPageNavigation);
        ipn.assertNumberOfTabsDisplayed(GlobalsWeb.tabs, 6, AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @Then("^Tab is focused if user shift focus on tab$")
    public void tabIsFocusedWhenUserShiftFocusOnTab() throws Exception {
        Logger.logAction("Check focus on tabs");
        InPageNavigation ipn = new InPageNavigation(GlobalsWeb.inPageNavigation);
        ipn.assertFocusOnTabs(GlobalsWeb.tabs, AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @Then("^Tab titles with more than twenty characters EN and twenty five characters FR should have ellipsis$")
    public void tabTitlesShouldNotBeLongerThanTwentyCharactersENAndTwentyFiveCharactersFR() throws Exception {
        Logger.logAction("Check elipsis on tabs name");
        InPageNavigation ipn = new InPageNavigation(GlobalsWeb.inPageNavigation);
        ipn.assertTabNamesLengthWithEllipsis(GlobalsWeb.tabs, AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @Then("^User selects an option from select dropdown and option is selected$")
    public void userSelectsAnOptionFromSelectDropdownAndOptionIsSelected() throws Exception {
        common.selectMenuAndClickOnOption(GlobalsWeb.selectDropDownMenu2, 2, "Yes", AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @Then("^Banner is displayed with header content and hyperlink$")
    public void bannerIsDisplayedWithHeaderContentAndHyperlink() throws Exception {
        Banner banner = new Banner(GlobalsWeb.bannerWindowSuccess);
        // check title and context
        String bannerContent = banner.getBannerTitleOrContent(GlobalsWeb.bannerWindowContent, AutomationData.WAIT_TIME_20S);
        assertTrue(bannerContent.contains(LocaleWeb.Banner.bannerTitleSuccess), "Check if content banner contains title");
        assertTrue(bannerContent.contains(LocaleWeb.Banner.bannerMessageSuccess), "Check if content banner contains body");

        Logger.logWarning(bannerContent);
        // check CTA Link
        WebElement bannerLink = banner.getElementFromBanner(GlobalsWeb.bannerWindowCTA, AutomationData.WAIT_TIME_20S);
        assertTrue(bannerLink instanceof WebElement, "Check if content banner contains CTA LINK");
        assertTrue(bannerLink.getText().contains(LocaleWeb.Banner.bannerLink), "Check if content banner contains body");

        Boolean isSuccess = banner.isBannerType(GlobalsWeb.bannerWindowIconSuccess, "class",
                "success-green", AutomationData.WAIT_TIME_20S);
        assertTrue(isSuccess, "Check if banner is a success banner");

        // BANNER Error
        WebElement button = findElementByAndTime(GlobalsWeb.buttonError, AutomationData.WAIT_TIME_20S);
        button.click();
        banner = new Banner(GlobalsWeb.bannerWindowError);
        // check title and context
        bannerContent = banner.getBannerTitleOrContent(GlobalsWeb.bannerWindowContent, AutomationData.WAIT_TIME_20S);
        Logger.logWarning(bannerContent);
        assertTrue(bannerContent.contains(LocaleWeb.Banner.bannerTitleError), "Check if content banner contains title");
        assertTrue(bannerContent.contains(LocaleWeb.Banner.bannerMessageError), "Check if content banner contains body");

        Logger.logWarning(bannerContent);
        // check CTA Link
        bannerLink = banner.getElementFromBanner(GlobalsWeb.bannerWindowContent, AutomationData.WAIT_TIME_20S);
        assertTrue(bannerLink instanceof WebElement, "Check if content banner contains CTA LINK");
        assertTrue(bannerLink.getText().contains(LocaleWeb.Banner.bannerLink), "Check if content banner contains body");

        Boolean isError = banner.isBannerType(GlobalsWeb.bannerWindowIconError, "class",
                "error-red", AutomationData.WAIT_TIME_20S);
        assertTrue(isError, "Check if banner is an error banner");
    }

    @QAFTestStep
    @Then("^Open tooltip and check title body closing from button$")
    public void openTooltipAndCheckTitleBodyClosingFromButton() throws Exception {
        // tooltip with link
        Tooltip tooltip = new Tooltip(GlobalsWeb.tooltipWithLinkId);
        tooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String titleText = tooltip.getTextElementByInTooTip(GlobalsWeb.tooltipWithLinkTitleId, AutomationData.WAIT_TIME_20S);
        String bodyText = tooltip.getTextElementByInTooTip(GlobalsWeb.tooltipWithLinkContentId, AutomationData.WAIT_TIME_20S);
        String linkText = tooltip.getTextElementByInTooTip(GlobalsWeb.tooltipWithLinkLinkId, AutomationData.WAIT_TIME_20S);
        assertTrue(titleText.equalsIgnoreCase(LocaleWeb.Tooltips.tooltipWithLinkTitle), "Check title on tooltip with link");
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.Tooltips.tooltipWithLinkBody), "Check body on tooltip with link");
        assertTrue(linkText.equalsIgnoreCase(LocaleWeb.Tooltips.toolTipWithLinkTextLink), "Check link text on tooltip with link");
        tooltip.assertTooltipElementContainsTxtByPassedText(GlobalsWeb.tooltipWithLinkTitleId, LocaleWeb.Tooltips.tooltipWithLinkTitle, AutomationData.WAIT_TIME_20S);
        tooltip.assertTooltipElementContainsTxtByPassedText(GlobalsWeb.tooltipWithLinkContentId, LocaleWeb.Tooltips.tooltipWithLinkBody, AutomationData.WAIT_TIME_20S);
        tooltip.assertTooltipElementContainsTxtByPassedText(GlobalsWeb.tooltipWithLinkLinkId, LocaleWeb.Tooltips.toolTipWithLinkTextLink, AutomationData.WAIT_TIME_20S);
        assertTrue(tooltip.isTooltipOpen(GlobalsWeb.tooltipWithLinkTitleId, AutomationData.WAIT_TIME_20S), "Check if tooltip with link is open");
        tooltip.clickOnTooltipCloseBtn(GlobalsWeb.tooltipWithLinkCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(tooltip.isTooltipOpen(GlobalsWeb.tooltipWithLinkTitleId, AutomationData.WAIT_TIME_20S), "Check if tooltip with link is closed");

        // tooltip with no Link
        tooltip = new Tooltip(GlobalsWeb.tooltipNoLinkId);
        tooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        titleText = tooltip.getTextElementByInTooTip(GlobalsWeb.tooltipNoLinkTitleId, AutomationData.WAIT_TIME_20S);
        bodyText = tooltip.getTextElementByInTooTip(GlobalsWeb.tooltipNoLinkContentId, AutomationData.WAIT_TIME_20S);
        assertTrue(titleText.equalsIgnoreCase(LocaleWeb.Tooltips.tooltipNoLinkTitle), "Check title on tooltip no link");
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.Tooltips.tooltipNoLinkBody), "Check body on tooltip no link");
        tooltip.assertTooltipElementContainsTxtByPassedText(GlobalsWeb.tooltipNoLinkTitleId, LocaleWeb.Tooltips.tooltipNoLinkTitle, AutomationData.WAIT_TIME_20S);
        tooltip.assertTooltipElementContainsTxtByPassedText(GlobalsWeb.tooltipNoLinkContentId, LocaleWeb.Tooltips.tooltipNoLinkBody, AutomationData.WAIT_TIME_20S);
        bodyText = tooltip.getElementFromTooltip(GlobalsWeb.tooltipNoLinkContentId, AutomationData.WAIT_TIME_20S).getText();
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.Tooltips.tooltipNoLinkBody), "Check body on tooltip no link");
        assertTrue(tooltip.isTooltipOpen(GlobalsWeb.tooltipNoLinkTitleId, AutomationData.WAIT_TIME_20S), "Check if tooltip no link is open");
        tooltip.clickOnTooltipCloseBtn(GlobalsWeb.tooltipNoLinkCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(tooltip.isTooltipOpen(GlobalsWeb.tooltipNoLinkTitleId, AutomationData.WAIT_TIME_20S), "Check if tooltip no link is closed");

        //popover
        tooltip = new Tooltip(GlobalsWeb.popoverId);
        tooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        titleText = tooltip.getTextElementByInTooTip(GlobalsWeb.popoverTitleId, AutomationData.WAIT_TIME_20S);
        bodyText = tooltip.getTextElementByInTooTip(GlobalsWeb.popoverContentId, AutomationData.WAIT_TIME_20S);
        assertTrue(titleText.equalsIgnoreCase(LocaleWeb.Tooltips.popoverTitle), "Check title on popover no link");
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.Tooltips.popoverBody), "Check body on popover no link");
        tooltip.assertTooltipElementContainsTxtByPassedText(GlobalsWeb.popoverTitleId, LocaleWeb.Tooltips.popoverTitle, AutomationData.WAIT_TIME_20S);
        tooltip.assertTooltipElementContainsTxtByPassedText(GlobalsWeb.popoverContentId, LocaleWeb.Tooltips.popoverBody, AutomationData.WAIT_TIME_20S);
        assertTrue(tooltip.isTooltipOpen(GlobalsWeb.popoverTitleId, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        tooltip.clickOnTooltipCloseBtn(GlobalsWeb.popoverCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(tooltip.isTooltipOpen(GlobalsWeb.popoverContentId, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");
    }

    @QAFTestStep
    @And("^Open tooltip and move cursor check if it is anchored click outside from tooltip and allow only one tooltip to be displayed$")
    public void openTooltipAndMoveCursorCheckIfItIsAnchoredClickOutsideFromTooltipAndAllowOnlyOneTooltipToBeDisplayed() throws Exception {
        // tooltip with Link
        Tooltip tooltip = new Tooltip(GlobalsWeb.tooltipWithLinkId);
        tooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        tooltip.moveCursorInToolTipToTooltipElement(GlobalsWeb.tooltipWithLinkCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertTrue(tooltip.isTooltipOpen(GlobalsWeb.tooltipWithLinkTitleId,
                AutomationData.WAIT_TIME_20S), "Check if tooltip with link is open");
        common.assertOnlyOneElementIsDisplayed(GlobalsWeb.tooltipWithLinkTitleId, GlobalsWeb.tooltipNoLinkTitleId,
                "tooltipWithLink");
        tooltip.assertPopoverIsAnchoredToToolTip(GlobalsWeb.tooltipWithLinkTitleId, AutomationData.WAIT_TIME_20S);
        tooltip.scrollFromToolTip(GlobalsWeb.footerLinkHelpAndSupportXpath, AutomationData.WAIT_TIME_20S);
        tooltip.assertPopoverIsAnchoredToToolTip(GlobalsWeb.tooltipWithLinkTitleId, AutomationData.WAIT_TIME_20S);
        tooltip.clickOutsideTooltip(GlobalsWeb.tooltipWithLinkCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(tooltip.isTooltipOpen(GlobalsWeb.tooltipWithLinkTitleId, AutomationData.WAIT_TIME_20S),
                "Check if tooltip with link is closed");

        // tooltip with No Link
        tooltip = new Tooltip(GlobalsWeb.tooltipNoLinkId);
        tooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        tooltip.moveCursorInToolTipToTooltipElement(GlobalsWeb.tooltipNoLinkCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertTrue(tooltip.isTooltipOpen(GlobalsWeb.tooltipNoLinkTitleId, AutomationData.WAIT_TIME_20S),
                "Check if tooltip with link is open");
        common.assertOnlyOneElementIsDisplayed(GlobalsWeb.tooltipWithLinkTitleId, GlobalsWeb.tooltipNoLinkTitleId,
                "tooltipNoLink");
        tooltip.assertPopoverIsAnchoredToToolTip(GlobalsWeb.tooltipNoLinkTitleId, AutomationData.WAIT_TIME_20S);
        tooltip.scrollFromToolTip(GlobalsWeb.footerLinkHelpAndSupportXpath, AutomationData.WAIT_TIME_20S);
        tooltip.assertPopoverIsAnchoredToToolTip(GlobalsWeb.tooltipNoLinkTitleId, AutomationData.WAIT_TIME_20S);
        tooltip.clickOutsideTooltip(GlobalsWeb.tooltipNoLinkCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(tooltip.isTooltipOpen(GlobalsWeb.tooltipNoLinkTitleId, AutomationData.WAIT_TIME_20S),
                "Check if tooltip with link is closed");

        // popOver
        tooltip = new Tooltip(GlobalsWeb.popoverId);
        tooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        tooltip.moveCursorInToolTipToTooltipElement(GlobalsWeb.popoverCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertTrue(tooltip.isTooltipOpen(GlobalsWeb.popoverTitleId, AutomationData.WAIT_TIME_20S),
                "Check if tooltip with link is open");
        common.assertOnlyOneElementIsDisplayed(GlobalsWeb.tooltipWithLinkTitleId, GlobalsWeb.popoverTitleId,
                "popover No Link");
        tooltip.assertPopoverIsAnchoredToToolTip(GlobalsWeb.popoverTitleId, AutomationData.WAIT_TIME_20S);
        tooltip.scrollFromToolTip(GlobalsWeb.footerLinkHelpAndSupportXpath, AutomationData.WAIT_TIME_20S);
        tooltip.assertPopoverIsAnchoredToToolTip(GlobalsWeb.popoverTitleId, AutomationData.WAIT_TIME_20S);
        tooltip.clickOutsideTooltip(GlobalsWeb.popoverCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(tooltip.isTooltipOpen(GlobalsWeb.popoverTitleId, AutomationData.WAIT_TIME_20S),
                "Check if tooltip with link is closed");
    }

    @QAFTestStep
    @And("^User enter wrong info and errors are displayed as single, double or no Errors due to revalidation and helper text is under inline error$")
    public void checkInLIneErrors() throws Exception {
        // one error line - after tab - BDBN-1837
        ElementInLineErrors input = new ElementInLineErrors(GlobalsWeb.parentInputElementForTab);
        input.sendTextToInput(GlobalsWeb.inputElementTab, GlobalsWeb.inputForSingleErrorText, AutomationData.WAIT_TIME_20S);
        List<String> errorTabText = new ArrayList<>();
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 0, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 0, errorTabText));
        input.wipeOutText(GlobalsWeb.inputElementTab, AutomationData.WAIT_TIME_20S);
        input.sendTab(GlobalsWeb.inputElementTab, AutomationData.WAIT_TIME_20S);
        errorTabText = new ArrayList<>(Arrays.asList(LocaleWeb.InLineErrors.errorMandatory));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate if errors lines are '%s' and text expected '%s'", 1, errorTabText));

        // one error line
        input = new ElementInLineErrors(GlobalsWeb.parentInputElement);
        input.sendTextToInput(GlobalsWeb.inputElement, GlobalsWeb.inputForSingleErrorText, AutomationData.WAIT_TIME_20S);
        List<String> errorText = new ArrayList<>(Arrays.asList(LocaleWeb.InLineErrors.errorPatternNoMatch));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorText, AutomationData.WAIT_TIME_20S,
                String.format("Validate if errors lines are '%s' and text expected '%s'", 1, errorText));

        // double error line
        input.sendTextToInput(GlobalsWeb.inputElement, GlobalsWeb.inputForMultiErrorText, AutomationData.WAIT_TIME_20S);
        errorText = new ArrayList<>(Arrays.asList(LocaleWeb.InLineErrors.errorPatternNoMatch, LocaleWeb.InLineErrors.errorToLong));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 2, errorText, AutomationData.WAIT_TIME_20S,
                String.format("Validate if errors lines are '%s' and text expected '%s'", 2, errorText));

        // no error line
        input.wipeOutText(GlobalsWeb.inputElement, AutomationData.WAIT_TIME_20S);
        errorText = new ArrayList<>();
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 0, errorText, AutomationData.WAIT_TIME_20S,
                String.format("Validate if errors lines are '%s' and text expected '%s'", 0, errorText));

        // helper text is anchored
        input = new ElementInLineErrors(GlobalsWeb.parentInputElementWithHelper);
        input.sendTextToInput(GlobalsWeb.inputElementWithHelper, GlobalsWeb.inputForSingleErrorText, AutomationData.WAIT_TIME_20S);
        input.assertHelperUnderInline(GlobalsWeb.firstSiblingForHelper, LocaleWeb.InLineErrors.errorValueRequired, AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @Then("^BMO header Elements should be present on header and also in proper order$")
    public void bmoHeaderElementsShouldBePresentOnHeaderAndAlsoInProperOrder() throws Exception {
        //Header
        HeaderFooter headerContainer = new HeaderFooter(GlobalsWeb.appHeader);
        headerContainer.assertAttrElementIsPresentInHeaderFooter(GlobalsWeb.appHeaderIcon, "title", LocaleWeb.Header.headerLogoLabel,
                AutomationData.WAIT_TIME_20S, String.format("Check if Logo element is present on header with attribute title ='%s", LocaleWeb.Header.headerLogoLabel));

        headerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appHeaderHelp, LocaleWeb.Header.headerHelp, AutomationData.WAIT_TIME_20S,
                String.format("Check if Help element is present on header with text ='%s", LocaleWeb.Header.headerHelp));

        headerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appHeaderInbox, LocaleWeb.Header.headerInbox, AutomationData.WAIT_TIME_20S,
                String.format("Check if Inbox element is present on header with text ='%s", LocaleWeb.Header.headerInbox));

        headerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appHeaderProfile, LocaleWeb.Header.headerProfile, AutomationData.WAIT_TIME_20S,
                String.format("Check if Profile element is present on header with text ='%s", LocaleWeb.Header.headerProfile));

        headerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appHeaderSignOut, LocaleWeb.Header.headerSignOut, AutomationData.WAIT_TIME_20S,
                String.format("Check if SignOut element is present on header with text ='%s", LocaleWeb.Header.headerSignOut));


        List<By> headerLocators = new ArrayList<>();
        List<String> expectedText = new ArrayList<>();
        List<String> screenText = new ArrayList<>();
        Collections.addAll(headerLocators, GlobalsWeb.appHeaderIcon, GlobalsWeb.appHeaderHelp, GlobalsWeb.appHeaderInbox,
                GlobalsWeb.appHeaderProfile, GlobalsWeb.appHeaderSignOut);
        Collections.addAll(expectedText, LocaleWeb.Header.headerLogoLabel, LocaleWeb.Header.headerHelp,
                LocaleWeb.Header.headerInbox, LocaleWeb.Header.headerProfile, LocaleWeb.Header.headerSignOut);
        List<WebElement> headerElements = headerContainer.getAllByFromHeaderFooter(headerLocators, AutomationData.WAIT_TIME_20S);
        for (int i = 0; i < headerElements.size(); i++) {
            if (i == 0) {
                screenText.add(headerElements.get(i).getAttribute("title").trim());
            } else {
                screenText.add(headerElements.get(i).getAttribute("innerText").trim());
            }
        }
        assertEquals(screenText, expectedText, "Check if elements are present in proper order on header");
    }

    @QAFTestStep
    @And("^User can navigate to header link pages$")
    public void userCanNavigateToHeaderLinkPages() throws Exception {
        //Header - just showing the focus instead of clicking cause is not working
        // TODO implement all checks for header links pages href when pages are done
        HeaderFooter headerContainer = new HeaderFooter(GlobalsWeb.appHeader);
        assertTrue(headerContainer.isDisplayed(AutomationData.WAIT_TIME_20S), "Header is present");
        JavascriptExecutor exec = (JavascriptExecutor) getDriver();
        WebElement el = headerContainer.getElementFromHeaderFooter(GlobalsWeb.appHeaderHelp, AutomationData.WAIT_TIME_20S);
        exec.executeScript("arguments[0].focus();", el);
        el = headerContainer.getElementFromHeaderFooter(GlobalsWeb.appHeaderInbox, AutomationData.WAIT_TIME_20S);
        exec.executeScript("arguments[0].focus();", el);
        el = headerContainer.getElementFromHeaderFooter(GlobalsWeb.appHeaderProfile, AutomationData.WAIT_TIME_20S);
        exec.executeScript("arguments[0].focus();", el);
        el = headerContainer.getElementFromHeaderFooter(GlobalsWeb.appHeaderSignOut, AutomationData.WAIT_TIME_20S);
        exec.executeScript("arguments[0].focus();", el);

        headerContainer.assertAttrElementIsPresentInHeaderFooter(GlobalsWeb.appHeaderIcon, "title", LocaleWeb.Header.headerLogoLabel,
                AutomationData.WAIT_TIME_20S, String.format("Check if text '%s is present in header element", LocaleWeb.Header.headerLogoLabel));

        headerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appHeaderHelp, LocaleWeb.Header.headerHelp,
                AutomationData.WAIT_TIME_20S, String.format("Check if text '%s is present in header element", LocaleWeb.Header.headerHelp));

        headerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appHeaderInbox, LocaleWeb.Header.headerInbox,
                AutomationData.WAIT_TIME_20S, String.format("Check if text '%s is present in header element", LocaleWeb.Header.headerInbox));

        headerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appHeaderProfile, LocaleWeb.Header.headerProfile,
                AutomationData.WAIT_TIME_20S, String.format("Check if text '%s is present in header element", LocaleWeb.Header.headerProfile));

        headerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appHeaderSignOut, LocaleWeb.Header.headerSignOut,
                AutomationData.WAIT_TIME_20S, String.format("Check if text '%s is present in header element", LocaleWeb.Header.headerSignOut));

        headerContainer.clickOnElementFromHeaderFooter(GlobalsWeb.appHeaderIcon, AutomationData.WAIT_TIME_20S);
        headerContainer.verifyLinksNavigationFromHeaderFooter(LocaleWeb.Header.headerLogoURLText);

        headerContainer.clickOnElementFromHeaderFooter(GlobalsWeb.appHeaderInbox, AutomationData.WAIT_TIME_20S);
        headerContainer.verifyLinksNavigationFromHeaderFooter(LocaleWeb.Header.headerInboxURLText);

        headerContainer.clickOnElementFromHeaderFooter(GlobalsWeb.appHeaderProfile, AutomationData.WAIT_TIME_20S);
        headerContainer.verifyLinksNavigationFromHeaderFooter(LocaleWeb.Header.headerProfileURLText);

        headerContainer.clickOnElementFromHeaderFooter(GlobalsWeb.appHeaderSignOut, AutomationData.WAIT_TIME_20S);
        headerContainer.verifyLinksNavigationFromHeaderFooter(LocaleWeb.Header.headerSignOutURLText);

        WebElement loginPage = findElementBy(GlobalsWeb.loginPageTitle);
        assertTrue(loginPage.getText().equals(LocaleWeb.HomePage.headerTitle), "Check sign out is going to login page");
    }

    @QAFTestStep
    @Then("^Click on all Links from footer and verify links pages navigation$")
    public void clickOnAllLinksFromFooterAndVerifyLinksPagesNavigation() throws Exception {
        if (isWeb()) {
            //Footer
            String mainAppWin = getDriver().getWindowHandle();
            HeaderFooter footerContainer = new HeaderFooter(GlobalsWeb.appFooter);
            assertTrue(footerContainer.isDisplayed(AutomationData.WAIT_TIME_20S), "Footer is present");
            JavascriptExecutor exec = (JavascriptExecutor) getDriver();
            /* CHanged the locators  calling from Helpcenter to Accessibility*/
            WebElement el = footerContainer.getElementFromHeaderFooter(GlobalsWeb.appFooterAccessibility, AutomationData.WAIT_TIME_20S);
            exec.executeScript("arguments[0].focus();", el);
            footerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appFooterAccessibility, LocaleWeb.Footer.footerAccessibilityText,
                    AutomationData.WAIT_TIME_20S, String.format("Check if text '%s' is present in footer element", LocaleWeb.Footer.footerAccessibilityText));
            el = footerContainer.getElementFromHeaderFooter(GlobalsWeb.appFooterLegal, AutomationData.WAIT_TIME_20S);
            exec.executeScript("arguments[0].focus();", el);
            footerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appFooterLegal, LocaleWeb.Footer.footerLegalText,
                    AutomationData.WAIT_TIME_20S, String.format("Check if text '%s' is present in footer element", LocaleWeb.Footer.footerLegalText));
            el = footerContainer.getElementFromHeaderFooter(GlobalsWeb.appFooterPrivacy, AutomationData.WAIT_TIME_20S);
            exec.executeScript("arguments[0].focus();", el);
            footerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appFooterLegal, LocaleWeb.Footer.footerLegalText,
                    AutomationData.WAIT_TIME_20S, String.format("Check if text '%s' is present in footer element", LocaleWeb.Footer.footerLegalText));
            el = footerContainer.getElementFromHeaderFooter(GlobalsWeb.appFooterSecurity, AutomationData.WAIT_TIME_20S);
            exec.executeScript("arguments[0].focus();", el);
            footerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appFooterSecurity, LocaleWeb.Footer.footerSecurityText,
                    AutomationData.WAIT_TIME_20S, String.format("Check if text '%s' is present in footer element", LocaleWeb.Footer.footerSecurityText));
            el = footerContainer.getElementFromHeaderFooter(GlobalsWeb.appFooterCDICMember, AutomationData.WAIT_TIME_20S);
            exec.executeScript("arguments[0].focus();", el);
            footerContainer.assertTextElementIsPresentInHeaderFooter(GlobalsWeb.appFooterCDICMember, LocaleWeb.Footer.footerCDICText,
                    AutomationData.WAIT_TIME_20S, String.format("Check if text '%s' is present in footer element", LocaleWeb.Footer.footerCDICText));
            el = footerContainer.getElementFromHeaderFooter(GlobalsWeb.appFooterCDICLogo, AutomationData.WAIT_TIME_20S);
            exec.executeScript("arguments[0].focus();", el);

            /* CHanged the locators calling from Helpcenter to Accessibility*/

            footerContainer.clickOnElementFromHeaderFooter(GlobalsWeb.appFooterAccessibility, AutomationData.WAIT_TIME_20S);
            footerContainer.verifyLinksNavigationFromHeaderFooter(LocaleWeb.Footer.footerHelpCentreNavigationURLText);

            footerContainer.clickOnElementFromHeaderFooter(GlobalsWeb.appFooterPrivacy, AutomationData.WAIT_TIME_20S);
            footerContainer.verifyLinksNavigationNewWindowFromHeaderFooter(LocaleWeb.Footer.footerPrivacyNavigationURLText);

            footerContainer.clickOnElementFromHeaderFooter(GlobalsWeb.appFooterSecurity, AutomationData.WAIT_TIME_20S);
            footerContainer.verifyLinksNavigationNewWindowFromHeaderFooter(LocaleWeb.Footer.footerSecurityNavigationURLText);

            footerContainer.clickOnElementFromHeaderFooter(GlobalsWeb.appFooterCDICMember, AutomationData.WAIT_TIME_20S);
            footerContainer.verifyLinksNavigationNewWindowFromHeaderFooter(LocaleWeb.Footer.footerCDICNavigationURLText);

            footerContainer.clickOnElementFromHeaderFooter(GlobalsWeb.appFooterCDICLogo, AutomationData.WAIT_TIME_20S);
            footerContainer.verifyLinksNavigationNewWindowFromHeaderFooter(LocaleWeb.Footer.footerCIDCLogoNavigationURLText);

            footerContainer.clickOnElementFromHeaderFooter(GlobalsWeb.appFooterLegal, AutomationData.WAIT_TIME_20S);
            footerContainer.verifyLinksNavigationNewWindowFromHeaderFooter(LocaleWeb.Footer.footerLegalNavigationURLText);
        }
    }

    @QAFTestStep
    @Then("^Check DatePicker Class$")
    public void checkDatePickerClass() throws Exception {
        //shortMediumTerm
        findElementsBy(GlobalsWeb.datePickerButton).get(4).click();
        DatePicker dp = new DatePicker(GlobalsWeb.datePickerShortMedTerm, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);

        String date = dp.lastSelectableDate("left");

        findElementsBy(GlobalsWeb.datePickerButton).get(4).click();
        date = dp.lastSelectableDate("right");

        findElementsBy(GlobalsWeb.datePickerButton).get(4).click();
        dp.shortMediumSelectDate("03/09/2022");

        findElementsBy(GlobalsWeb.datePickerButton).get(4).click();
        dp.shortMediumSelectDate("03/13/2021");

        findElementsBy(GlobalsWeb.datePickerButton).get(4).click();
        dp.shortMediumSelectDate("03/13/2020");

        findElementsBy(GlobalsWeb.datePickerButton).get(4).click();
        dp.shortMediumSelectDate("11/11/2020");

        findElementsBy(GlobalsWeb.datePickerButton).get(4).click();
        dp.shortMediumSelectDate("03/12/2022");


        //longTerm with year recursively
        findElementsBy(GlobalsWeb.datePickerButton).get(1).click();
        dp = new DatePicker(GlobalsWeb.datePickerLongTerm, GlobalsWeb.leftArrowLongTerm, GlobalsWeb.rightArrowLongTerm,
                GlobalsWeb.selectableLongTermDate, GlobalsWeb.selectableLongTermAttribute, GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);

        dp.longTermSelectDate("11/11/1945");

        findElementsBy(GlobalsWeb.datePickerButton).get(1).click();
        dp.longTermSelectDate("03/13/2021");

        findElementsBy(GlobalsWeb.datePickerButton).get(1).click();
        dp.longTermSelectDate("03/12/2022");

        findElementsBy(GlobalsWeb.datePickerButton).get(1).click();
        dp.longTermSelectDate("03/13/2020");

        findElementsBy(GlobalsWeb.datePickerButton).get(1).click();
        dp.longTermSelectDate("03/12/2062");

        //longTerm only month and year - use constructor fir month year only
        findElementsBy(GlobalsWeb.datePickerButton).get(5).click();
        dp = new DatePicker(GlobalsWeb.datePickerLongTerm, GlobalsWeb.selectableLongTermDate, GlobalsWeb.selectableLongTermAttribute,
                GlobalsWeb.datePickerCloseBtn, AutomationData.WAIT_TIME_5S);

        dp.longTermMonthYear("11/11/2014");

        findElementsBy(GlobalsWeb.datePickerButton).get(5).click();
        dp.longTermMonthYear("12/31/2021");

        findElementsBy(GlobalsWeb.datePickerButton).get(5).click();
        dp.longTermMonthYear("12/31/2022");

        findElementsBy(GlobalsWeb.datePickerButton).get(5).click();
        dp.longTermMonthYear("12/31/2012");
    }

    @QAFTestStep
    @Then("^Check table is present$")
    public void checkTableIsPresent() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        Boolean b = t.isEmptyTable(false, AutomationData.WAIT_TIME_20S);
        assertFalse(b, "Check if Table is Visible");

    }

    @QAFTestStep
    @And("^Go to account with table$")
    public void goToAccountWithTable() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String accountWithTrx = "";
        accountWithTrx = AutomationData.getDataFromExcel("actSummary", "masterCard1");
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(accountWithTrx));

    }

    @QAFTestStep
    @And("^Default Sorting$")
    public void defaultSorting() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        t.assertDefaultSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);

    }

    @QAFTestStep
    @And("^Initial Sorting$")
    public void initialSorting() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();


        t.assertInitialSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_30S);
        t.assertInitialSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_30S);
        t.assertInitialSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_30S);

    }

    @QAFTestStep
    @And("^Column Sorting$")
    public void columnSorting() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();


        t.assertColumnSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 20, AutomationData.WAIT_TIME_30S);
        t.assertColumnSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 50, AutomationData.WAIT_TIME_20S);
        t.assertColumnSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 100, AutomationData.WAIT_TIME_20S);

        t.assertColumnSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 20, AutomationData.WAIT_TIME_30S);
        t.assertColumnSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 50, AutomationData.WAIT_TIME_30S);

        t.assertColumnSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 100, AutomationData.WAIT_TIME_20S);


    }

    @QAFTestStep
    @And("^Check Scroll button$")
    public void checkScrollButton() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        boolean checkScroll = t.checkScrollUpButton(GlobalsWeb.scrollButtonOnScreen, "false", 20, AutomationData.WAIT_TIME_20S);
        assertTrue(checkScroll, "Check if Scroll Button is Visible");
    }

    @QAFTestStep
    @And("^Scroll to top$")
    public void scrollToTop() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        t.scrollToTopOfTable(GlobalsWeb.scrollButtonOnScreen, "false", 20, AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @And("^Go to empty table$")
    public void goToEmptyTable() throws Exception {

        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);

        String accountWithNoTrx = AutomationData.getDataFromExcel("actSummary", "Chequing");
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(accountWithNoTrx));
    }

    @QAFTestStep
    @And("^Check button on bottom$")
    public void checkButtonOnBottom() throws Exception {
        Table t = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.checkScrollUpButton(GlobalsWeb.scrollButtonOnScreen, "false", 20, AutomationData.WAIT_TIME_20S);
    }

    @QAFTestStep
    @Then("^Verify Accordion features$")
    public void verifyAccordionFeatures() throws Exception {
        globalsNavigation.checkAccordion();
    }

    @Then("^Check AcctListDropDown$")
    public void checkAcctListDropDown() throws Exception {
        globalsNavigation.checkAcctDropDownList();
    }

    @And("^Validate Empty Default Table$")
    public void validateEmptyDefaultTable() throws Exception {
        globalsNavigation.validateEmptyDefaultTable();
    }

    @Then("^User Navigate to Message Centre from Header$")
    public void userNavigateToMessageCentreFromHeader() throws Exception {
        globalsNavigation.navigateToMessageCentre();
    }

    @Then("^Validate the Account Transfer Ineligible account Error page$")
    public void validateAccountTransferIneligibleAccountErrorPage() throws Exception {
        globalsNavigation.validateAccountTransferInEligibleErrorPage();
    }

    @Then("^Validate the Bill Payment Ineligible account Error page$")
    public void validateBillPaymentIneligibleAccountErrorPage() throws Exception {
        globalsNavigation.validateBillPaymentInEligibleErrorPage();
    }

    @Then("^Validate the E-Transfer Ineligible account Error page$")
    public void validateETransferIneligibleAccountErrorPage() throws Exception {
        globalsNavigation.validateETransferInEligibleErrorPage();
    }

    @Then("^Click Back to Accounts link$")
    public void clickBackToAccountsLink() throws Exception {
        globalsNavigation.clickBackToAccountsLink();
    }
}