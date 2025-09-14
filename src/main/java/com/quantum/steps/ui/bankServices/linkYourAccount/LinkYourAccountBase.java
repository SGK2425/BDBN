/**
 * Overview Tab WEB methods to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.bankServices.linkYourAccount;

import com.quantum.interfaces.LinkYourAccountInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.bankServices.BOS_GetLinkedAccounts;
import com.quantum.steps.api.bos.bankServices.BOS_GetLinkedWealthAccounts;
import com.quantum.steps.ui.globals.freddy.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.*;

import static org.testng.Assert.*;


public abstract class LinkYourAccountBase extends PageObject_Base implements LinkYourAccountInterface {

    private static final By bankServicesMainContentBy = By.id("mainContent");
    private static final By linkAccountsToYourProfileCardHeaderInBankServicesBy = By.xpath(String.format(".//*[contains(text(),'%s')]",
            LocaleWeb.LinkYourProfile.linkAccountsToYourProfileCardHeaderInBankServicesText));
    private static final By bankServicesMainTitleBy = By.xpath(".//*[@class='mt-32p fdc-heading1 bold mb-8p']");
    private static By linkedAccountsLoc = By.xpath(String.format("//app-linked-account"));
    private static By yourAccountTabLoc = By.id("la-retail-tab-list-item");
    private static By yourAccountTabSelectionLoc = By.xpath(String.format("//*[@id='la-retail-tab-list-item' and @aria-selected='true']"));
    private static By investmentAccountTabSelectionLoc = By.xpath(String.format("//*[@id='la-wealth-tab-list-item' and @aria-selected='true']"));
    private static By investmentAccountTabLoc = By.id("la-wealth-tab-list-item");
    private static By bankingServicesBreadCrumbLoc = By.xpath(String.format("//fdc-subheader-link//*[contains(text(),'%s')]/ancestor::a",LocaleWeb.LinkYourAccounts.bankingServicesBreadCrumbText));
    private static By bankingServicePageLoc = By.xpath("//app-banking-services");
    private static String sfCategory = "SMARTFOLIO";
    private static String nbCategory = "NESBITT_BURNS";
    private static String allAccountsLinkedLoc = "//app-link-card//div[contains(@class,'card-disabled')]";
    private static By linkInvestmentAccountLoc = By.xpath(String.format("//app-linked-wealth-accounts//*[contains(text(),'%s')]/ancestor::button",LocaleWeb.LinkYourAccounts.linkInvestmentAccountTileText));
    private static By linkedInvestmentAccountModalLoc = By.id("global-modal");
    private static By linkedInvestmentAccountModalTitleLoc = By.id("global-modal-title");
    private static By accountNumberInputLoc = By.xpath("//app-add-wealth-accounts//fdc-input[@formcontrolname='accountNumber']//input");
    private static By passwordInputLoc = By.xpath("//app-add-wealth-accounts//fdc-input[@formcontrolname='password']//input");
    private static By submitButtonLoc = By.xpath("//app-add-wealth-accounts//fdc-button//button[@type='submit']");
    private static By investmentAccountInlineErrorLoc = By.xpath("//app-add-wealth-accounts//fdc-dropdown");
    private static By accountNumberInlineErrorLoc = By.xpath("//app-add-wealth-accounts//fdc-input[@formcontrolname='accountNumber']");
    private static By passwordInlineErrorLoc = By.xpath("//app-add-wealth-accounts//fdc-input[@formcontrolname='password']");
    private static By termsAndConditionsLinkLoc = By.xpath("//app-add-wealth-accounts//fdc-link//a");

    private static By popoverAccountNumberToolTipLoc = By.xpath("//*[contains(@id,'popover-ariaDescribedby-btn')]/ancestor::fdc-popover");
    private static By popoverAccountNumberBodyContentToolTipLoc = By.xpath("//div[@aria-hidden='false']//*[contains(@id,'popover-popover-content')]");
    private static By popoverAccountNumberCloseBtnId = By.xpath("//*[contains(@id,'popover-popover-close-btn')]");

    private static By showPasswordLocator = By.xpath(String.format("//fdc-input[@formcontrolname='password']//div//div//*[contains(@aria-label,'%s')]",LocaleWeb.investmentAccountModalText.showPasswordText));
    private static By hidePasswordLocator = By.xpath(String.format("//fdc-input[@formcontrolname='password']//div//div//*[contains(@aria-label,'%s')]",LocaleWeb.investmentAccountModalText.hidePasswordText));

    private static By closeIconBy = By.xpath("//fdc-button//*[@id='global-modal-close-button']");


    Modal investmentAccountModal = new Modal(linkedInvestmentAccountModalLoc);

    @Override
    public void verifyLinkedAccountsRetail() throws Exception {

        // Get linked Accounts using BOS API
        List<Map> linkedAccounts = BOS_GetLinkedAccounts.getLinkedAccounts();

        waitForElementToLoadBy(yourAccountTabLoc, AutomationData.WAIT_TIME_20S);

        Modal modal = new Modal(linkedAccountsLoc);
        String modalContent = modal.getContent();

        //Verify title of Your Link Account page
        modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkYourAccountPageTitleText, true, AutomationData.WAIT_TIME_30S);

        //Verify Your accounts tab is selected by default
        waitForAnElementPresenceToBeLocatedBy(yourAccountTabSelectionLoc, AutomationData.WAIT_TIME_5S);

        if (linkedAccounts.size() > 0) {
            //Verify table header description
            verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.LinkYourAccounts.yourAccountsDescriptionText);

            Table table = new Table.Builder(GlobalsWeb.table)
                    .withHeaderColumns(GlobalsWeb.tableHeader)
                    .withBody(GlobalsWeb.tableBody)
                    .withBodyRows(GlobalsWeb.tableRows)
                    .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                    .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                    .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                    .build();

            // check table header
            Logger.logComment("Checking table headers for Linked Accounts");
            List<String> expectedHeader = Arrays.asList(new String[]{LocaleWeb.LinkYourAccounts.accountTypeTableColumnText, LocaleWeb.LinkYourAccounts.debitCardTableColumnText,
                    LocaleWeb.LinkYourAccounts.nickNameTableColumnText});
            assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_3S));


            //verify AccountNumber, Position and Type on Linked Account page
            for (Map account : linkedAccounts) {
                Logger.logComment(String.format("Verifying Account Number '%s' on Page", (String) account.get(BOS_Base.Key.accountNumber)));
                verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, getLast4Characters((String) account.get(BOS_Base.Key.accountNumber)));
                Logger.logComment(String.format("Verifying Account Position '%s' on Page", (String) account.get(BOS_Base.Key.accountPosition)));
                verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, (String) account.get(BOS_Base.Key.accountPosition));
                Logger.logComment(String.format("Verifying Account Type '%s' on Page", (String) account.get(BOS_Base.Key.accountType)));
                verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, (String) account.get(BOS_Base.Key.accountType));
            }

            //Verify table footer description for Unlink Accounts
            verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.LinkYourAccounts.unlinkAccountDescriptionText);
        }

        //Verify Link Account page when No Account is Linked
        if (linkedAccounts.size() == 0) {

            Table table = new Table.Builder(GlobalsWeb.table)
                    .withHeaderColumns(GlobalsWeb.tableHeader)
                    .withBody(GlobalsWeb.tableBody)
                    .withBodyRows(GlobalsWeb.tableRows)
                    .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                    .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                    .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                    .build();

            // check table header
            Logger.logComment("Checking table headers for Linked Accounts");
            List<String> expectedHeader = Arrays.asList(new String[]{LocaleWeb.LinkYourAccounts.accountTypeTableColumnText, LocaleWeb.LinkYourAccounts.debitCardTableColumnText,
                    LocaleWeb.LinkYourAccounts.nickNameTableColumnText});
            assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_3S));

            //Verify copy text when No Account is linked
            verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.LinkYourAccounts.noAccountsLinkedRetailHeaderText);
            verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.LinkYourAccounts.noAccountsLinkedRetailDesText);
        }

        //Verify copy text for Link your bank accounts tile
        modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkYourBankAccountTileText, false, AutomationData.WAIT_TIME_5S);
        modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkYourBankAccountTileDesText, false, AutomationData.WAIT_TIME_5S);

        //Verify copy text for Link your bank accounts tile
        modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkAccountsToYourProfileTileText, false, AutomationData.WAIT_TIME_5S);
        modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkAccountsToYourProfileTileDesText, false, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void navigateToInvestmentAccountsTab() throws Exception {
        Logger.logAction("Clicking on Investment Account tab on Link Your Account page");
        clickElement(investmentAccountTabLoc);

        //Verify Investment accounts tab is selected after click
        waitForAnElementPresenceToBeLocatedBy(investmentAccountTabSelectionLoc, AutomationData.WAIT_TIME_5S);
    }

    public void navigateToBankServicesPageFromLinkYourAccount() throws Exception {
        Logger.logAction("Clicking on Banking Services breadcrumb link on Link Your Account page");
        WebElement bankService = findElementByAndTime(bankingServicesBreadCrumbLoc, AutomationData.WAIT_TIME_20S);
        bankService.click();

        //Verify Banking Services page opened after click
        waitForAnElementPresenceToBeLocatedBy(bankingServicePageLoc, AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void verifyLinkedAccountsWealth() throws Exception {

        // Get linked wealth Accounts using BOS API
        List<Map> linkedAccounts = BOS_GetLinkedWealthAccounts.getLinkedWealthAccounts();

        waitForElementToLoadBy(investmentAccountTabLoc, AutomationData.WAIT_TIME_20S);

        Modal modal = new Modal(linkedAccountsLoc);
        String modalContent = modal.getContent();

        //Verify title of Link Investment Account page
        modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkYourAccountPageTitleText, true, AutomationData.WAIT_TIME_30S);

        //Verify Your accounts tab is selected after click
        waitForAnElementPresenceToBeLocatedBy(investmentAccountTabSelectionLoc, AutomationData.WAIT_TIME_5S);

        if (linkedAccounts.size() > 0) {
            //Verify table header description
            verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.LinkYourAccounts.investmentAccountsDescriptionText);

            Table table = new Table.Builder(GlobalsWeb.table)
                    .withHeaderColumns(GlobalsWeb.tableHeader)
                    .withBody(GlobalsWeb.tableBody)
                    .withBodyRows(GlobalsWeb.tableRows)
                    .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                    .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                    .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                    .build();

            // check table header
            Logger.logComment("Checking table headers for Linked Wealth Accounts");
            List<String> expectedHeader = Arrays.asList(new String[]{LocaleWeb.LinkYourAccounts.accountTypeTableColumnText, LocaleWeb.LinkYourAccounts.idAccountNumberTableColumnText});
            assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_3S));

            //verify Account Type and Account Number on Linked Wealth Account page
            for (Map account : linkedAccounts) {
                String accountNum = (String) account.get(BOS_Base.Key.accountNumber);
                String accountName = (String) account.get(BOS_Base.Key.accountType);
                Logger.logComment(String.format("Verifying Account Number '%s' on Page", accountNum));
                verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, accountNum);

                if (accountName.equals(sfCategory)) {
                    Logger.logComment(String.format("Verifying Account Type '%s' on Page", accountName));
                    verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.LinkYourAccounts.sfProductName);
                }

                if (accountName.equals(nbCategory)) {
                    Logger.logComment(String.format("Verifying Account Type '%s' on Page", accountName));
                    verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.LinkYourAccounts.nbProductName);
                }
            }

            //Verify table footer description for Unlink investment Accounts
            Logger.logComment("Verifying footer description for Unlink Wealth Accounts");
            verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.LinkYourAccounts.unlinkInvestmentAccountDescriptionText);


            //Verify copy text for Link investment accounts tile
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkInvestmentAccountTileText, false, AutomationData.WAIT_TIME_5S);
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkInvestmentAccountTileDesText, false, AutomationData.WAIT_TIME_5S);

            //Verify copy text for Remove investment accounts tile
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.removeInvestmentAccountTileText, false, AutomationData.WAIT_TIME_5S);
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.removeInvestmentAccountTileDesText, false, AutomationData.WAIT_TIME_5S);
        }

        //Verify Investment Link Account page when No Account is Linked
        if (linkedAccounts.size() == 0) {

            Table table = new Table.Builder(GlobalsWeb.table)
                    .withHeaderColumns(GlobalsWeb.tableHeader)
                    .withBody(GlobalsWeb.tableBody)
                    .withBodyRows(GlobalsWeb.tableRows)
                    .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                    .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                    .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                    .build();

            // check table header
            Logger.logComment("Checking table headers for Wealth Linked Accounts");
            List<String> expectedHeader = Arrays.asList(new String[]{LocaleWeb.LinkYourAccounts.accountTypeTableColumnText, LocaleWeb.LinkYourAccounts.idAccountNumberTableColumnText});
            assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_3S));

            //Verify copy text when No Account is linked
            verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.LinkYourAccounts.noAccountsLinkedWealthHeaderText);
            verifyContentContainsExpectedTextWithSpacesRemoved(modalContent, LocaleWeb.LinkYourAccounts.noAccountsLinkedWealthDesText);

            //Verify copy text for Link investment accounts tile
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkInvestmentAccountTileText, false, AutomationData.WAIT_TIME_5S);
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkInvestmentAccountTileDesText, false, AutomationData.WAIT_TIME_5S);

            //Verify copy text for Remove investment accounts tile
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.removeInvestmentAccountTileText, false, AutomationData.WAIT_TIME_5S);
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.noAccountsLinkedRemoveInvestmentAccTileText, false, AutomationData.WAIT_TIME_5S);
        }
    }

    @Override
    public void verifyNoAccountsToLinkRetail() throws Exception {
        Logger.logAction("Verifying Link Your Accounts tile when all retail accounts are already linked");
        Modal modal = new Modal(linkedAccountsLoc);

        if(isElementExistsByXpath(allAccountsLinkedLoc,AutomationData.WAIT_TIME_5S)){

            //Verify copy text for Link investment accounts tile when all accounts are linked
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkYourBankAccountTileText, false, AutomationData.WAIT_TIME_5S);
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkAllYourBankAccountDesText, false, AutomationData.WAIT_TIME_5S);
            modal.getElementByInnerText(LocaleWeb.LinkYourAccounts.notAvailableText, false, AutomationData.WAIT_TIME_5S);
        }
        else{
            Assert.fail("Page failed to load or test data has changed");
        }
    }

    @Override
    public void clickLinkInvestmentAccountTile() throws Exception{
        //Click on link investment account tile
        clickElement(linkInvestmentAccountLoc);
    }

    @Override
    public void verifyLinkInvestmentAccountModalOpened() throws Exception {
        org.testng.Assert.assertTrue(investmentAccountModal.isModalOpen(AutomationData.WAIT_TIME_10S),
                "Link Investment Account model does not open."
        );
    }

    @Override
    public void verifyLinkInvestmentAccountModalForm() throws Exception{
        Logger.logAction("Verifying everything on Link Investment Account Modal Form");
        waitForElementToLoadBy(linkedInvestmentAccountModalLoc, AutomationData.WAIT_TIME_10S);

        String investmentAccountModalContent = investmentAccountModal.getContent();

        //Verify Modal title
        Logger.logComment(String.format("Verifying Modal Title: '%s'", LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalTitleText));
        String actualTitle = findElementBy(linkedInvestmentAccountModalTitleLoc).getText();
        assertEquals(LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalTitleText, actualTitle);

        //Verify Modal Description text
        Logger.logComment(String.format("Verifying Modal Description: '%s'", LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalDescText));
        verifyContentContainsExpectedTextWithSpacesRemoved(investmentAccountModalContent, LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalDescText);

        //Verify required field instructions text
        Logger.logComment(String.format("Verifying Required field instructions text on Modal: '%s'", LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalRequiredFieldText));
        investmentAccountModal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalRequiredFieldText, false, AutomationData.WAIT_TIME_5S);

        //Verify Investment account label
        Logger.logComment(String.format("Verifying Investment Account Label: '%s'", LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalInvestmentAccountLabelText));
        investmentAccountModal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalInvestmentAccountLabelText, false, AutomationData.WAIT_TIME_5S);

        //Verify Account Number label
        Logger.logComment(String.format("Verifying Account Number Label: '%s'", LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalAccountNumberLabelText));
        investmentAccountModal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalAccountNumberLabelText, false, AutomationData.WAIT_TIME_5S);

        //Verify Password label
        Logger.logComment(String.format("Verifying Password Label: '%s'", LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalPasswordLabelText));
        investmentAccountModal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalPasswordLabelText, false, AutomationData.WAIT_TIME_5S);

        //Verify Terms and Conditions footer text
        Logger.logComment("Verifying Terms and Conditions footer text");
        verifyContentContainsExpectedTextWithSpacesRemoved(investmentAccountModalContent, LocaleWeb.LinkYourAccounts.linkInvestmentAccountModalFooterText);

        //Verify Primary button text
        Logger.logComment(String.format("Verifying Primary button text: '%s'", LocaleWeb.LinkYourAccounts.linkAccountModalPrimaryButtonText));
        investmentAccountModal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkAccountModalPrimaryButtonText, false, AutomationData.WAIT_TIME_5S);

        //Verify Cancel button text
        Logger.logComment(String.format("Verifying Cancel button text: '%s'", LocaleWeb.LinkYourAccounts.linkAccountModalCancelButtonText));
        investmentAccountModal.getElementByInnerText(LocaleWeb.LinkYourAccounts.linkAccountModalCancelButtonText, false, AutomationData.WAIT_TIME_5S);

        //Clear account number text box
        Logger.logComment("Clear account Number Input filed to check required field validation");
        clearTextBox(accountNumberInputLoc, 25);

        //Clear password text box
        Logger.logComment("Clear password Input filed to check required field validation");
        clearTextBox(passwordInputLoc, 25);

        //Click on Submit button
        Logger.logComment("Click on Submit button");
        findElementBy(submitButtonLoc).click();

        Logger.logComment("Verify Required field Inline error for Investment Account");
        waitForElementToPresentAndDisplayed(investmentAccountInlineErrorLoc, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors dropDown = new ElementInLineErrors(investmentAccountInlineErrorLoc);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.LinkYourAccounts.linkInvestmentAccountInLineErrorText));
        List<String> errorTabTextInvestmentAccount = new ArrayList<>(Collections.singletonList(LocaleWeb.LinkYourAccounts.linkInvestmentAccountInLineErrorText));
        dropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextInvestmentAccount, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextInvestmentAccount));

        Logger.logComment("Verify Required field Inline error for accountNumber");
        waitForElementToPresentAndDisplayed(accountNumberInlineErrorLoc, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors inputAccountNumber = new ElementInLineErrors(accountNumberInlineErrorLoc);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.LinkYourAccounts.linkAccountNumberInLineErrorText));
        List<String> errorTabTextAccountNumber = new ArrayList<>(Collections.singletonList(LocaleWeb.LinkYourAccounts.linkAccountNumberInLineErrorText));
        inputAccountNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextAccountNumber, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextAccountNumber));

        Logger.logComment("Verify Required field Inline error for password");
        waitForElementToPresentAndDisplayed(passwordInlineErrorLoc, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors inputPassword = new ElementInLineErrors(passwordInlineErrorLoc);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.LinkYourAccounts.linkPasswordInLineErrorText));
        List<String> errorTabTextPassword = new ArrayList<>(Collections.singletonList(LocaleWeb.LinkYourAccounts.linkPasswordInLineErrorText));
        inputPassword.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextPassword, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextPassword));

        //Enter invalid input to account Number
        Logger.logComment("Enter Invalid account number to verify Inline error message");
        clearAndSendKeysToTextBox(accountNumberInputLoc, "1 1 1 1",25);

        Logger.logComment("Verify Inline error for accountNumber with Invalid input");
        ElementInLineErrors inputInvalidAccountNumber = new ElementInLineErrors(accountNumberInlineErrorLoc);
        Logger.logComment(String.format("Verifying '%s' Inline Error Msg", LocaleWeb.LinkYourAccounts.linkInvalidAccountNumberInLineErrorText));
        List<String> errorTabTextInvalidAccountNumber = new ArrayList<>(Collections.singletonList(LocaleWeb.LinkYourAccounts.linkInvalidAccountNumberInLineErrorText));
        inputInvalidAccountNumber.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabTextInvalidAccountNumber, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabTextInvalidAccountNumber));

        //Check Account Number tooltip
        Logger.logComment("Checking the tool tip functionality for Account number");
        Tooltip myTooltip = new Tooltip(popoverAccountNumberToolTipLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverAccountNumberBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.LinkYourAccounts.accountNumberPopOverBodyText), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverAccountNumberBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverAccountNumberCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverAccountNumberBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");

        //Verify Show and Hide password functionality
        Logger.logComment("Verify password mask and unmasked functionality");
        clearAndSendKeysToTextBox(passwordInputLoc,"test123",30);
        WebElement masked = investmentAccountModal.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_20S);
        masked.click();
        waitForElementToDisappearBy(hidePasswordLocator, AutomationData.WAIT_TIME_5S);
        WebElement maskedAgain = investmentAccountModal.getElementFromModal(showPasswordLocator, AutomationData.WAIT_TIME_5S);
        assertTrue(maskedAgain != null, "check if password is masked after 5 secs");

        //verify Terms and Conditions hyper Link
        Logger.logComment("Click and Verify Terms and Conditions Hyper link on Modal form ");
        clickElementBy(termsAndConditionsLinkLoc, AutomationData.WAIT_TIME_5S);
        verifyLinkOnNewWindow(LocaleWeb.LinkYourAccounts.termsAndConditionsLinkURL);
    }

    @Override
    public void userClickCloseIcon() throws Exception {
        clickElementBy(closeIconBy, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void userClickOnLinkYourAccountCard() throws Exception {
        WebElement linkAccountsCardElement = getElementChainedByAndTime(bankServicesMainContentBy, linkAccountsToYourProfileCardHeaderInBankServicesBy,
                AutomationData.WAIT_TIME_3S);
        linkAccountsCardElement.click();
    }

    @Override
    public void verifyUserIsInLinkAccountMainPage() throws Exception {
        WebElement continueButton = getElementChainedByAndTime(bankServicesMainContentBy, bankServicesMainTitleBy,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(continueButton, LocaleWeb.LinkYourProfile.linkAccountsToYourProfileCardHeaderInBankServicesText);
    }
}
