package com.quantum.steps.ui.moreMenu;

import com.quantum.interfaces.MoreMenuInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;

import java.util.*;

public class MoreMenuMWeb extends PageObject_Base implements MoreMenuInterface {

    private static TreeMap<String, List<String>> helpAndSupportOptions = new TreeMap<>();
    private static TreeMap<String, List<String>> browseHelpArticlesOptions = new TreeMap<>();
    private static TreeMap<String, List<String>> yourTransactionsOptions = new TreeMap<>();
    private static TreeMap<String, List<String>> yourSettingsOptions = new TreeMap<>();
    private static TreeMap<String, List<String>> addSomethingNewOptions = new TreeMap<>();
    private static ThreadLocal<LinkedHashMap<String, String>> failedMoreMenuLinks = ThreadLocal.withInitial(LinkedHashMap :: new);

    private static String errorPageLocator = "//inscreen-error[@class='ng-star-inserted']";
    private static String errorPageOkButtonLocator = "//round-button[@ng-reflect-analytics='OKAY']";
    private static String externalLinkDialogLocator = "//confirmation-dialog[@class='ng-star-inserted']";
    private static String goAheadButtonLocator = "//round-button[@ng-reflect-analytics='KEY.ANA.CONFIRM']";
    private static String stayInAppButtonLocator = "//round-button[@ng-reflect-analytics='KEY.ANA.STAY']";
    private static String backButtonLocator = "//*[contains(@class, 'icon-back')]";

    public MoreMenuMWeb() {
        helpAndSupportOptions.put(LocaleMobile.MoreMenuTab.helpSection, new ArrayList<>());
        helpAndSupportOptions.get(LocaleMobile.MoreMenuTab.helpSection).add(LocaleMobile.MoreMenuTab.trySupportSection);
        helpAndSupportOptions.get(LocaleMobile.MoreMenuTab.helpSection).add(LocaleMobile.MoreMenuTab.searchFaqSection);
        helpAndSupportOptions.get(LocaleMobile.MoreMenuTab.helpSection).add(LocaleMobile.MoreMenuTab.browseHelpSection);
        helpAndSupportOptions.get(LocaleMobile.MoreMenuTab.helpSection).add(LocaleMobile.MoreMenuTab.viewDemosSection);
        helpAndSupportOptions.get(LocaleMobile.MoreMenuTab.helpSection).add(LocaleMobile.MoreMenuTab.contactUsSection);
        helpAndSupportOptions.get(LocaleMobile.MoreMenuTab.helpSection).add(LocaleMobile.MoreMenuTab.findBranchSection);
        helpAndSupportOptions.get(LocaleMobile.MoreMenuTab.helpSection).add(LocaleMobile.MoreMenuTab.bookAppointmentSection);

        browseHelpArticlesOptions.put(LocaleMobile.MoreMenuTab.browseHelpSection, new ArrayList<>());
        browseHelpArticlesOptions.get(LocaleMobile.MoreMenuTab.browseHelpSection).add(LocaleMobile.MoreMenuTab.depositMoneySubsection);
        browseHelpArticlesOptions.get(LocaleMobile.MoreMenuTab.browseHelpSection).add(LocaleMobile.MoreMenuTab.sendMoneyHelpSubsection);
        browseHelpArticlesOptions.get(LocaleMobile.MoreMenuTab.browseHelpSection).add(LocaleMobile.MoreMenuTab.payBillsSubsection);
        browseHelpArticlesOptions.get(LocaleMobile.MoreMenuTab.browseHelpSection).add(LocaleMobile.MoreMenuTab.transferMoneySubsection);
        browseHelpArticlesOptions.get(LocaleMobile.MoreMenuTab.browseHelpSection).add(LocaleMobile.MoreMenuTab.requestMoneyHelpSubsection);
        browseHelpArticlesOptions.get(LocaleMobile.MoreMenuTab.browseHelpSection).add(LocaleMobile.MoreMenuTab.craDirectDepositSubsection);
        browseHelpArticlesOptions.get(LocaleMobile.MoreMenuTab.browseHelpSection).add(LocaleMobile.MoreMenuTab.overdraftProtectionSubsection);
        browseHelpArticlesOptions.get(LocaleMobile.MoreMenuTab.browseHelpSection).add(LocaleMobile.MoreMenuTab.bmoAlertsSubsection);

        yourTransactionsOptions.put(LocaleMobile.MoreMenuTab.billPaymentSection, new ArrayList<>());
        yourTransactionsOptions.get(LocaleMobile.MoreMenuTab.billPaymentSection).add(LocaleMobile.MoreMenuTab.reviewBillPaymentSubsection);
        yourTransactionsOptions.get(LocaleMobile.MoreMenuTab.billPaymentSection).add(LocaleMobile.MoreMenuTab.managePayeesSubsection);
        yourTransactionsOptions.put(LocaleMobile.MoreMenuTab.transfersSection, new ArrayList<>());
        yourTransactionsOptions.put(LocaleMobile.MoreMenuTab.interacSection, new ArrayList<>());
//        yourTransactionsOptions.put(LocaleMobile.MoreMenuTab.gloablMoneyTransferSection, new ArrayList<>());
        //yourTransactionsOptions.put(LocaleMobile.MoreMenuTab.depositChequeSection, new ArrayList<String>());
        yourTransactionsOptions.put(LocaleMobile.MoreMenuTab.dailyDebitCardLimitsSection, new ArrayList<>());
        yourTransactionsOptions.get(LocaleMobile.MoreMenuTab.dailyDebitCardLimitsSection).add(LocaleMobile.MoreMenuTab.makingDepositsSubsection);
        yourTransactionsOptions.get(LocaleMobile.MoreMenuTab.dailyDebitCardLimitsSection).add(LocaleMobile.MoreMenuTab.receivingMoneySubsection);
        yourTransactionsOptions.get(LocaleMobile.MoreMenuTab.dailyDebitCardLimitsSection).add(LocaleMobile.MoreMenuTab.withdrawingCashSubsection);
        yourTransactionsOptions.get(LocaleMobile.MoreMenuTab.dailyDebitCardLimitsSection).add(LocaleMobile.MoreMenuTab.payingInStoresSubsection);
        yourTransactionsOptions.get(LocaleMobile.MoreMenuTab.dailyDebitCardLimitsSection).add(LocaleMobile.MoreMenuTab.billsAndSendMoneySubsection);

        yourSettingsOptions.put(LocaleMobile.MoreMenuTab.manageCardsSection, new ArrayList<>());
        //yourSettingsOptions.put(LocaleMobile.MoreMenuTab.statementOptionsSection, new ArrayList<String>());
        yourSettingsOptions.put(LocaleMobile.MoreMenuTab.alertsSection, new ArrayList<>());
        yourSettingsOptions.put(LocaleMobile.MoreMenuTab.myCreditScoreSection, new ArrayList<>());
        yourSettingsOptions.put(LocaleMobile.MoreMenuTab.aboutTheAppSection, new ArrayList<>());
        yourSettingsOptions.get(LocaleMobile.MoreMenuTab.aboutTheAppSection).add(LocaleMobile.MoreMenuTab.versionSubsection);
        yourSettingsOptions.put(LocaleMobile.MoreMenuTab.securityAndPrivacySection, new ArrayList<>());
        yourSettingsOptions.get(LocaleMobile.MoreMenuTab.securityAndPrivacySection).add(LocaleMobile.MoreMenuTab.securitySubsection);
        yourSettingsOptions.get(LocaleMobile.MoreMenuTab.securityAndPrivacySection).add(LocaleMobile.MoreMenuTab.privacySubsection);
        yourSettingsOptions.get(LocaleMobile.MoreMenuTab.securityAndPrivacySection).add(LocaleMobile.MoreMenuTab.legalSubsection);

        addSomethingNewOptions.put(LocaleMobile.MoreMenuTab.openBankAccountSection, new ArrayList<>());
        addSomethingNewOptions.put(LocaleMobile.MoreMenuTab.applyForCreditCardSection, new ArrayList<>());
        addSomethingNewOptions.put(LocaleMobile.MoreMenuTab.applyForLineOfCreditSection, new ArrayList<>());
    }

    private By payAndTransferOptionLocator(String option) {
        return By.xpath(String.format("//li[@ng-reflect-analytics='%s']", escapeSingleQuotes(option)));
    }

    private By moreSectionOptionLocator(String option) {
        return By.xpath(String.format("//*[@data-ana='%s']", escapeSingleQuotes(option)));
    }

    private String escapeSingleQuotes(String string) {
        return string.replaceAll("'", "\'\'");
    }

    private void validateSections(TreeMap<String, List<String>> group) {
        for (Map.Entry<String, List<String>> section : group.entrySet()) {
            try {
                Logger.logComment(String.format("Verifying More Menu Section: %s", section.getKey()));
                common.waitForLoadingIndicatorToDisappear();
                scrollAndFindElement(moreSectionOptionLocator(section.getKey())).click();
                common.waitForLoadingIndicatorToDisappear();
                if (isErrorPage()) {
                    logErrorPageAndContinue(section.getKey());
                    failedMoreMenuLinks.get().put(section.getKey(), "Error");
                }
                else if (isExternalLink()) {
                    logExternalLinkAndContinue(section.getKey());
                }
                else if (isSubsectionPage()) {
                    validateSubSections(section.getValue(), section.getKey());
                    common.selectBack();
                    common.waitForLoadingIndicatorToDisappear();
                }
                else {
                    common.selectClose();
                    try {
                        common.selectYes();
                    } catch (Exception ex) {
                        Logger.logComment("No 'Yes' button on section close: " + section.getKey());
                    }
                }

            } catch (Exception ex) {
                Logger.logWarning(String.format("Could not find section '%s'.", section.getKey()));
                failedMoreMenuLinks.get().put(section.getKey(), "Not Found");
            }
        }
    }

    private void validateSubSections(List<String> section, String sectionName) {
        for (String subSection : section) {
            try {
                Logger.logComment(String.format("Verifying More Menu Sub Section: %s", subSection));
                common.waitForLoadingIndicatorToDisappear();
                scrollAndFindElement(moreSectionOptionLocator(subSection)).click();
                common.waitForLoadingIndicatorToDisappear();
                if (isErrorPage()) {
                    logErrorPageAndContinue(sectionName + ": " + subSection);
                    failedMoreMenuLinks.get().put(sectionName + ": " + subSection, "Error");
                    scrollAndFindElement(moreSectionOptionLocator(sectionName)).click();
                }
                else if (isExternalLink()) logExternalLinkAndContinue(sectionName + ": " + subSection);
                else if (isSubsectionPage()) {
                    common.selectBack();
                    common.waitForLoadingIndicatorToDisappear();
                }
                else common.selectClose();
            } catch (Exception ex) {
                Logger.logWarning(String.format("Could not find subsection '%s': '%s'.", sectionName, subSection));
                failedMoreMenuLinks.get().put(String.format("%s : %s", sectionName, subSection), "Not Found");
            }
        }
    }

    private boolean isErrorPage() throws Exception {
        return isElementExistsOnScreenByXpath(errorPageLocator);
    }

    private void logErrorPageAndContinue(String pageName) throws Exception {
        Logger.logWarning(String.format("Error page detected for: '%s'.", pageName));
        clickElementByXPath(errorPageOkButtonLocator);
        common.selectTabBarMoreMenu();
    }

    private boolean isExternalLink() throws Exception {
        return isElementExistsOnScreenByXpath(externalLinkDialogLocator);
    }

    private void logExternalLinkAndContinue(String pageName) throws Exception {
        Logger.logComment(String.format("External link detected for: '%s'.", pageName));
        clickElementByXPath(goAheadButtonLocator);
        waitForElementToDisappearByLocator(externalLinkDialogLocator, AutomationData.WAIT_TIME_30_MS);
        Set<String> tabSet = getDriver().getWindowHandles();
        for (String tab : tabSet) getDriver().switchTo().window(tab);
        String currentURL = getDriver().getCurrentUrl();
        Logger.logComment(String.format("External link URL: '%s'.", currentURL));
        getDriver().close();
        tabSet = getDriver().getWindowHandles();
        for (String tab : tabSet) getDriver().switchTo().window(tab);
        //clickElementByXPath(stayInAppButtonLocator);
        //waitForElementToDisappearByLocator(externalLinkDialogLocator, AutomationData.WAIT_TIME_30_MS);
    }

    private boolean isSubsectionPage() throws Exception {
        return isElementExistsOnScreenByXpath(backButtonLocator);
    }

    @Override
    public void validateMenuOptions() throws Exception {
        //Help and Support section cannot be verified in lanes
        if (!AutomationData.Environments.isMWebPROD()) {
            Logger.logAction("Validating Sections from Get in Touch group");
            validateSections(helpAndSupportOptions);

            Logger.logAction("Validating Sections from Browse Help Articles group");
            scrollAndFindElement(moreSectionOptionLocator(LocaleMobile.MoreMenuTab.helpSection)).click();
            common.waitForLoadingIndicatorToDisappear();
            validateSections(browseHelpArticlesOptions);
            common.selectBack();
        }
        Logger.logAction("Validating Sections from Your Transactions group");
        validateSections(yourTransactionsOptions);
        Logger.logAction("Validating Sections from Your Settings group");
        validateSections(yourSettingsOptions);
        Logger.logAction("Validating Sections from Add Something New group");
        validateSections(addSomethingNewOptions);

        // Checking and publishing any failed More Menu sections
        if (!failedMoreMenuLinks.get().isEmpty()) {
            Logger.logWarning(String.format("Issues with these More menu options: %s", failedMoreMenuLinks.get()));
            throw new Exception(String.format("Issues with these More menu options: %s", failedMoreMenuLinks.get()));
        }
    }

    @Override
    public void clickPayAndTransferOption(String menuOption) throws Exception {
        Logger.logAction(String.format("Clicking on Pay & Transfer Option for: '%s'.", menuOption));
        common.waitForLoadingIndicatorToDisappear();
        common.selectTabBarPayAndTransfer();
        waitForElementToPresentAndDisplayed(payAndTransferOptionLocator(menuOption), AutomationData.WAIT_TIME_20S);
        findElementBy(payAndTransferOptionLocator(menuOption)).click();
        common.waitForLoadingIndicatorToDisappear();
    }

    @Override
    public void clickMenuOption(String menuOption) throws Exception {
        Logger.logAction(String.format("Clicking on Menu Option for: '%s'.", menuOption));
        findElementBy(moreSectionOptionLocator(menuOption)).click();
        common.waitForLoadingIndicatorToDisappear();
    }

    @Override
    public void followExternalLink(String externalLink) throws Exception {
        clickMenuOption(externalLink);
        Logger.logAction(String.format("Choosing to follow external link for: '%s'.", externalLink));
        clickElementByXPath(goAheadButtonLocator);
        waitForElementToDisappearByLocator(externalLinkDialogLocator, AutomationData.WAIT_TIME_30_MS);
        Set<String> tabSet = getDriver().getWindowHandles();
        for (String tab : tabSet) getDriver().switchTo().window(tab);
    }
}
