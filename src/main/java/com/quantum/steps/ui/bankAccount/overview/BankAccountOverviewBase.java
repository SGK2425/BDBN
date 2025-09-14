package com.quantum.steps.ui.bankAccount.overview;

import com.quantum.interfaces.BankAccountOverviewInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.accountDetails.AccountDetailsWeb;
import com.quantum.steps.ui.globals.freddy.*;
import com.quantum.utils.PerfectoExecutionDownloader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

import static com.quantum.locale.LocaleBase.isFrench;
import static com.quantum.steps.AutomationData.*;
import static com.quantum.steps.ui.overviewPage.OverviewPageMobile.transactionTab;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.testng.Assert.*;

public abstract class BankAccountOverviewBase extends PageObject_Base implements BankAccountOverviewInterface {

    public static By accountTypeHeaderLoc = By.xpath("//*[contains(@class,'page-title head')]");
    public static By accountNameAndNumberHeaderLoc = By.xpath(String.format("//h1/span[contains(@class,'fdc-heading2')]"));
    public static String regexToVerifyAccountNameAndNumber = "^(\\d{5}\\s)(\\d{4}-\\d{3})$";
    public static String regexToVerifyAlternativeHeader = "^(\\d{5}\\s)(\\d{4}-\\d{3})$";
    private static By quickLinkXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.quicklinks));

    public static By cardImageTextLoc = By.xpath(String.format("//*[@class='bank-card blue']//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.cardImageText));
    public static By cardNumberFromImageLoc = By.xpath(String.format("//*[@id='ba-masked-account-number']"));
    public static String regexToVerifyCardNumber = ".... [0-9]{4}";
    public static By accountBalanceLabelLoc = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.availableBalanceLabelText));
    public static By currentBalanceLabelLoc = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingCurrentBalance));
    public static By moneyOnHoldLabelLoc = By.xpath(String.format("//*[contains(@class,'disclaimer')][contains(text(),'%s')]", LocaleWeb.OverviewPage.moneyOnHoldLabelText));
    public static By balanceBlockAmtLoc = By.xpath("//*[contains(@class,'balance') and contains(text(),'$')]");
    public static String regexToVerifyAmountFormat = String.format("^(%s)|(%s)$", LocaleWeb.OverviewPage.valueCurrency, LocaleWeb.OverviewPage.valueUnavailable);
    public static By popoverMoneyAvailableBodyContentToolTipLoc = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.OverviewPage.popoverBodyMoneyAvailableTxt));
    public static By popoverMoneyAvailableCloseBtnId = By.xpath("//*[@icon='close']//button");

    /* Locators for Account Info Accordion Panel on Overview page */
    public static By accountInfoAccLoc = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.accountInfoAccordionTitle));
    public static By accountInfoAccExpandedViewLoc = By.xpath(String.format("//*[contains(@class,'accordion-trigger') and @aria-expanded='true']//span[text()='%s']", LocaleWeb.OverviewPage.accountInfoAccordionTitle));
    public static By accountInfoAccCollapsedViewLoc = By.xpath(String.format("//button//span[text()='%s']", LocaleWeb.OverviewPage.accountInfoAccordionTitle));
    public static By popoverPlanLeadAccountToolTipIcon = By.xpath("//*[@id='bank-account-lead-account-popover']//fdc-button//*[@type='button']");
    public static By popoverPlanLeadAccountBodyContentToolTipLoc = By.xpath(String.format("//*[contains(text(),'%s')]",LocaleWeb.OverviewPage.popoverBodyPlanLeadAccount));
    public static By popoverPlanLeadAccountCloseBtnId = By.xpath("//*[@icon='close']//button");
    public static By accountInfoAccountNumberLabel = By.xpath(String.format("//*[contains(text(), '%s')]",LocaleWeb.OverviewPage.accountInfoAccAccountNumberLabel));
    public static By fundsOnHoldValue = By.xpath(String.format("//*[contains(text(), '%s')]/parent::div/parent::div/child::div[2]",LocaleWeb.OverviewPage.fundsOnHoldLabelTxt));
    public static By accountInfoBankPlanNameLabel = By.xpath(String.format("//*[contains(text(), '%s')]",LocaleWeb.OverviewPage.accountInfoAccBankPlanNameLabel));
    public static By accountInfoPlanNameValue = By.xpath(String.format("(//*[starts-with(@id,'fdcap-ba-account-info')]//*[contains(@class,'accordion-panel expanded overflow-visible')]//*[contains(@class,'fdc-body2 slate')])[2]"));
    public static By accountInfoFinancialInstitutionNumberLabel = By.xpath(String.format("//*[contains(text(), '%s')]",LocaleWeb.OverviewPage.accountInfoAccFinancialInsNumberLabel));
    public static By accountInfoFinancialInstitutionNumberValue = By.xpath(String.format("//*[contains(text(), '%s')]/parent::div/parent::div/child::div[2]",LocaleWeb.OverviewPage.accountInfoAccFinancialInsNumberLabel));
    public static String regexToVerifyFinancialInstitutionNumberValue = "^(\\d{3})$";
    public static By accountInfoPlanLeadAccountLabel = By.xpath(String.format("//*[contains(text(), '%s')]",LocaleWeb.OverviewPage.accountInfoAccPlanLeadAccountLabel));
    public static String regexToVerifyPlanLeadAccountValue = String.format("^(\\d{5}\\s)(\\d{4}-\\d{3})|(%s)$", LocaleWeb.OverviewPage.valueUnavailable);
    public static By accountInfoBankTransitNumberLabel = By.xpath(String.format("//*[contains(text(), '%s')]",LocaleWeb.OverviewPage.accountInfoAccBankTransitNumberLabel));
    public static By fundsOnHoldLabel = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.fundsOnHoldLabelTxt));
    public static By accountInfoBankTransitNumberValue = By.xpath(String.format("//*[contains(text(), '%s')]/parent::div/parent::div/child::div[2]",LocaleWeb.OverviewPage.accountInfoAccBankTransitNumberLabel));
    public static String regexToVerifyBankTransitNumberValue = "^(\\d{5})$";

    public static By allTransactionsInUS = By.xpath(String.format("//app-bank-account-details//span[contains(text(), '%s')]",LocaleWeb.AccountSummary.bankAccountCurrency));
    public static By bankAccountTransactionTable = By.xpath("//*[@class='ng-star-inserted ion-page can-go-back']//app-bank-account-transactions//fdc-table");
    public static By appAccountTransactionTable = By.xpath("//app-bank-account-transactions");
    public static By appAccountFundsOnHoldTable = By.xpath("//app-funds-on-hold");


    // locators for fields in transaction row
    public static By transactionLinkDescription = By.xpath("//tr[contains(@class,'table-row')]//fdc-link");
    public static By transactionData = By.xpath(".//td");
    public static By transactionModal = By.xpath("//fdc-modal");

    public static By transactionDetailsParentLoc = By.xpath(String.format("//app-bank-account-transaction-details"));
    public static By transactionDetailsBreadCrumbLoc = By.xpath(String.format(".//fdc-breadcrumb//fdc-link//a"));
    public static By transactionDetailsTitleLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.transactionDetailsModal));
    public static By transactionDetailsContentLoc = By.xpath(String.format(".//*[@slot='content']//*[contains(@class,'slate')]"));

    public static By transactionSectionHeaderBankAccountLoc = By.xpath("//app-bank-account-transactions//*[@icon='download']//a");

    // Download Transactions Link and Modal
    public static By downloadYourTransactionsLink = By.xpath("//app-bank-account-transactions//*[starts-with(@id,'download-link')]");
    public static By downloadYourTransactionsBtnOnModalPage = By.id("ba-tx-download-submit");
    public static By cancelDownloadYourTransactionsBtnOnModalPage = By.id("ba-tx-download-cancel");
    private static By datePickerShortMedTermFrXpath = By.xpath("//*[@class='bmo-card hover calendar-widget short-term active fr']");
    private static By dateFromFormControlXpath = By.xpath("//*[@formcontrolname='downloadFrom']");
    private static By dateToFormControlXpath = By.xpath("//*[@formcontrolname='downloadTo']");
    private static By dateInputXpath = By.xpath(".//input[@type='text']");
    private static By dateFromInputXpath = By.xpath("//*[@formcontrolname='downloadFrom']//input[@type='text']");
    private static By dateToInputXpath = By.xpath("//*[@formcontrolname='downloadTo']//input[@type='text']");
    private static By calendarButtonFrom = By.xpath("//*[@id='ba-txn-download-from']//*[contains(@class,'icon blue medium calendar')]");
    private static By calendarButtonTo = By.xpath("//*[@id='ba-txn-download-to']//*[contains(@class,'icon blue medium calendar')]");
    private static By format = By.xpath("//*[@id='ba-dl-format']//select");
    public static By downloadYourTransactionsModal = By.id("ba-transaction-details-modal");
    public static By downloadTransactionsModalTitle = By.id("ba-transaction-details-modal-title");
    private static By downloadTransactionsModalListOfAccounts = By.xpath(String.format("//ul//*[contains(@class,'checkbox-layout')]"));
    private static By listOfBankAccountsOnSummaryPage = By.xpath(String.format("//*[@id='accounts-container-BANK_ACCOUNTS']//*[contains(@class,'slate body')]"));
    public List<String> accountListFromAccountSummary = new ArrayList<>();
    private static By downloadStatementInLineErrors = By.xpath(String.format("//*[contains(@class,'error-message error has-error')]"));
    private static String transactionFile = "statement.csv";


    // Funds On Hold
    public static By allFundsOnHoldLoc = By.xpath(String.format("//*[contains(@class,'disclaimer')][contains(text(),'%s')]", LocaleWeb.OverviewPage.allFundsOnHoldLabelText));

    public String moneyOnHoldAmount = "";
    public static By moneyOnHoldAmountLoc = By.xpath("//*[@id='fdcap-ba-holds']//button/span");

    /* Locators for Hold Details Tool tip on Overview page */
    public static By popoverHoldDetailsToolTipLoc = By.xpath("//*[@id='hold-details-0-popover-ariaDescribedby-btn']/ancestor::fdc-popover");
    public static By popoverHoldDetailsBodyContentToolTipLoc = By.id("hold-details-0-popover-popover-content");
    public static By popoverHoldDetailsCloseBtnId = By.id("hold-details-0-popover-popover-close-btn");

    //Money on Hold accordion
    public static By moneyOnHoldAccordionLocatorByID = By.id("fdcap-ba-holds");
    public static By moneyOnHoldAccordionBody = By.xpath(".//*[contains(@id,'accordion-panel')]");
    public static By moneyOnHoldAccordionButton = By.xpath(".//button");

    //*************************** FILTERS ***************************
    public static By filterModal = By.xpath("//fdc-side-sheet-modal");
    public static By filter = By.xpath("//fdc-filter");
    private static By quickLinksPayBillLocator = By.xpath(String.format("//app-bill-pay-quick-link//*[contains(text(), '%s')]", LocaleWeb.BillPayments.labelPayBill));
    private static By quickLinksInteracLocator = By.xpath(String.format("//app-etransfer-quick-link//*[contains(text(), '%s')]", LocaleWeb.SubHeader.labelInteracETransfer));
    private static By quickLinksTransferLocator = By.xpath(String.format("//app-transfer-quick-link//*[contains(text(), '%s')]", LocaleWeb.AccountTransfers.transfersLink));
    private static By quickLinksManageLocator = By.xpath(String.format("//app-manage-card-quick-link//*[contains(text(), '%s')]", LocaleWeb.OverviewPage.quickLinksManageTxt));
    public static By tableEmptyLocator = By.xpath(String.format("//fdc-card//div[contains(@class,'showContent')]//span[contains(text(),'%s')]",LocaleWeb.Table.emptyTitleDefault));
    public static By tableSubTitleEmptyLocator = By.xpath(String.format("//fdc-card//div[contains(@class,'showContent')]//p[contains(text(),'%s')]",LocaleWeb.Table.emptySubTitleDefault));


    @Override
    public void verifyAllLabelsOfBalanceBlockSection() throws Exception {
        Logger.logAction("Verifying each Label under Interest Rate Accordion Panel of Overview Tab on Account Details page");
         waitForElementToLoadBy(accountBalanceLabelLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(currentBalanceLabelLoc, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void checkAccountInfoAccordionExpanded() throws Exception {
        try {
            WebElement elm = findDisplayedElementFromElementsByAndTime(accountInfoAccExpandedViewLoc, AutomationData.WAIT_TIME_10S);
            scrollToElement(elm);
            if (elm.isDisplayed()) {
                Logger.logComment("Account Info Accordion is Expanded");
            }
        } catch (Exception elementNotFound) {
            Logger.logWarning("Element not found");
            throw new Exception("Element  not found");
        }
    }

    @Override
    public void verifyPlanLeadAccountPopOverToolTip() throws Exception {
        Logger.logAction("Validating Plan Lead Account Popover tooltip with all tooltip scenarios");
        scrollToElement(accountInfoPlanLeadAccountLabel);
        WebElement elm = findDisplayedElementFromElementsByAndTime(accountInfoPlanLeadAccountLabel, WAIT_TIME_10S);
        //Workaround to remove scroll into accordion
        elm.click();
        Tooltip myTooltip = new Tooltip(popoverPlanLeadAccountToolTipIcon);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverPlanLeadAccountBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.popoverBodyPlanLeadAccount), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverPlanLeadAccountBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Tooltip popover link is open and verified the content.");
        myTooltip.clickOnTooltipCloseBtn(popoverPlanLeadAccountCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverPlanLeadAccountBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Tooltip popover link is closed");
    }

    @Override
    public void verifyCardNumberFormatOnCardImage() throws Exception {
        Logger.logAction("Validating the Card Number format on Card Image based on provided pattern");
        WebElement elm = findDisplayedElementFromElementsByAndTime(cardNumberFromImageLoc, AutomationData.WAIT_TIME_10S);
        String cardNumber = replaceNBSP(elm.getText());
        Boolean isCardNumber = isPatternMatches(cardNumber, regexToVerifyCardNumber);
        if (isCardNumber) {
            Logger.logComment(String.format("Card Number '%s' on Card Image is as per Data Dictionary on Overview page", cardNumber));
        } else {
            Logger.logComment(String.format("Card Number '%s' on Card Image is not as per Data Dictionary on Overview page", cardNumber));
            Assert.fail();
        }
    }

    @Override
    public void clickOnAccountInfoAccordion() throws Exception {
        Logger.logComment("Clicking on Account Info tile on Overview page");
        WebElement elm = findDisplayedElementFromElementsByAndTime(accountInfoAccLoc, AutomationData.WAIT_TIME_10S);
        scrollToElement(elm);
        elm.click();
    }

    @Override
    public void checkAccountInfoAccordionCollapsed() throws Exception {
        try {
            WebElement elm = findElementBy(accountInfoAccCollapsedViewLoc);
            scrollToElement(elm);
            if (elm.isDisplayed()) {
                Logger.logComment("Account Info Accordion is Collapsed");
            }
        } catch (Exception elementNotFound) {
            Logger.logWarning("Element not found");
            throw new Exception("Element  not found");
        }
    }

    @Override
    public void verifyAllLabelsAndValuesOfAccountInfoAccordionPanel() throws Exception {
        verifyAccountNumberLabel();
        verifyPlanNameLabel();
        verifyFinancialInstitutionNumberLabel();
        verifyPlanLeadAccountLabel();
        verifyBankTransitNumberLabel();
        verifyAccountNumberValue();
        verifyFinancialInstitutionNumberValue();
        verifyPlanLeadAccountValue();
        verifyBankTransitNumberValue();
        verifyFundsOnHoldLabel();
        verifyFundsOnHoldValue();
    }

    @Override
    public void verifyAccountNumberLabel() throws Exception {
        verifyElementText(accountInfoAccountNumberLabel, LocaleWeb.OverviewPage.accountInfoAccAccountNumberLabel);
    }

    @Override
    public void verifyPlanNameLabel() throws Exception {
        verifyElementText(accountInfoBankPlanNameLabel, LocaleWeb.OverviewPage.accountInfoAccBankPlanNameLabel);
    }

    @Override
    public void verifyFinancialInstitutionNumberLabel() throws Exception {
        verifyElementText(accountInfoFinancialInstitutionNumberLabel, LocaleWeb.OverviewPage.accountInfoAccFinancialInsNumberLabel);
    }

    @Override
    public void verifyPlanLeadAccountLabel() throws Exception {
        verifyElementText(accountInfoPlanLeadAccountLabel, LocaleWeb.OverviewPage.accountInfoAccPlanLeadAccountLabel);
    }

    @Override
    public void verifyBankTransitNumberLabel() throws Exception {
        scrollToElement(accountInfoBankTransitNumberLabel);
        verifyElementText(accountInfoBankTransitNumberLabel, LocaleWeb.OverviewPage.accountInfoAccBankTransitNumberLabel);
    }

    @Override
    public void verifyFinancialInstitutionNumberValue() throws Exception {
        verifyValueByExpectedLocatorAndRegex(accountInfoFinancialInstitutionNumberValue, regexToVerifyFinancialInstitutionNumberValue);
    }

    @Override
    public void verifyBankTransitNumberValue() throws Exception {
        WebElement elm = findElementBy(accountInfoBankTransitNumberValue);
        scrollToElement(elm);
        String sActualString = replaceNBSP(elm.getText());
        Boolean isPatternMatches = isPatternMatches(sActualString, regexToVerifyBankTransitNumberValue);
        if (isPatternMatches) {
            Logger.logComment(String.format("Value '%s' matched with Regex pattern", sActualString));
        } else if (elm.getText().equals("Unavailable")) {
            Logger.logComment(String.format("Value '%s' is not as per specifications", elm.getText()));
        } else {
            Logger.logComment(String.format("Value '%s' is not as per specifications", sActualString));
            Assert.fail(String.format("Value '%s' is not as per specifications", sActualString));
        }
        verifyValueByExpectedLocatorAndRegex(accountInfoBankTransitNumberValue, regexToVerifyBankTransitNumberValue);
    }

    public void verifyFundsOnHoldLabel() throws Exception {
        scrollToElement(fundsOnHoldLabel);
        verifyElementText(fundsOnHoldLabel, LocaleWeb.OverviewPage.fundsOnHoldLabelTxt);
    }

    public void verifyFundsOnHoldValue() throws Exception {
        verifyElementExist(fundsOnHoldValue);
    }

    @Override
    public void verifyAmountFormatOnBalanceBlock() throws Exception {
        Logger.logAction("Verifying Amount field value on Balance Block under Overview Tab");
        List<WebElement> ls = new ArrayList<>();
        ls.addAll(findDisplayedElementsFromElementsByAndTime(balanceBlockAmtLoc, WAIT_TIME_20S));
        overviewPage.verifyAmountFormat(ls);
    }

    @Override
    public void verifyAlternativeHeader() throws Exception {
        Logger.logAction("Validating the Alternative Header format based on provided pattern");
        WebElement elm = findDisplayedElementFromElementsByAndTime(accountNameAndNumberHeaderLoc, AutomationData.WAIT_TIME_10S);
        String accountNameAndNumber = replaceNBSP(elm.getText()).replaceAll("[a-zA-Z]", "").trim();
        Boolean isAccountNameAndNumber = isPatternMatches(accountNameAndNumber, regexToVerifyAlternativeHeader);
        if (isAccountNameAndNumber) {
            Logger.logComment(String.format("Alternative Header '%s' is as per Data Dictionary on Overview page", accountNameAndNumber));
        } else {
            Logger.logWarning(String.format("Alternative Header '%s' is not as per Data Dictionary on Overview page", accountNameAndNumber));
            Assert.fail("Alternative Header is not as per Data Dictionary on Overview page");
        }
    }

    @Override
    public void checkCardImageAlternativeTextNotPresent() throws Exception {
        try {
            WebElement elm = findDisplayedElementFromElementsByAndTime(cardImageTextLoc, AutomationData.WAIT_TIME_10S);
            scrollToElement(elm);
            if (elm.isDisplayed()) {
                Logger.logWarning("Card Image text is present");
                Assert.fail("Card Image text is present");
            }
        } catch (Exception e) {
            Logger.logComment("Card Image text is not present");
        }
    }

    @Override
    public void checkCardImageAccountNumberNotPresent() throws Exception {
        try {
            WebElement elm = findDisplayedElementFromElementsByAndTime(cardNumberFromImageLoc, AutomationData.WAIT_TIME_10S);
            scrollToElement(elm);
            if (elm.isDisplayed()) {
                Logger.logWarning("Card Image Account Number is present");
                Assert.fail("Card Image Account Number is present");
            }
        } catch (Exception e) {
            Logger.logComment("Card Image Account Number is not present ");
        }
    }

    @Override
    public void verifyAmountContainsUSD() throws Exception {
        List<WebElement> ls = findDisplayedElementsFromElementsByAndTime(balanceBlockAmtLoc, AutomationData.WAIT_TIME_10S);
        if (ls.size() > 0) {
            Logger.logComment(String.format("One or more Amount fields are available"));
            for (int i = 0; i < ls.size(); i++) {
                String amount = replaceNBSP(ls.get(i).getText());
                String formattedAmount = amount.replaceAll("[0-9.,$]", "").trim();
                boolean isAmountFormat = isPatternMatches(formattedAmount, regexToVerifyAmountFormat);
                if (isAmountFormat) {
                    Logger.logComment(String.format("Amount Format '%s' is as per Data Dictionary on Overview page", formattedAmount));
                } else {
                    Logger.logComment(String.format("Amount Format '%s' is not as per Data Dictionary on Overview page", formattedAmount));
                    Assert.fail();
                }
            }
        }
    }

    @Override
    public void verifyColumnsOfBankAccountsTransactionTable() throws Exception {
        Table table = new Table.Builder(bankAccountTransactionTable)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        // check table header
        List<String> expectedHeader = Arrays.asList(new String[]{LocaleWeb.Table.dateHeaderLabel,
                LocaleWeb.Table.descriptionHeaderLabel, LocaleWeb.Table.amountHeaderLabel, LocaleWeb.Table.accountBalanceHeaderLabel});
        assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_3S));
    }

    @Override
    public void clickOnBankAccountWithNoTransactions() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String card = AutomationData.getDataFromExcel("actSummary", "usdPremiumRateSavings");
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(card));
    }

    @Override
    public void validateEmptyBankAccountTransactionTable() throws Exception {
//        findElementBy(transactionTab).click();
        javaScriptClick(findElementBy(transactionTab));
        String emptyTableText = findElementBy(tableEmptyLocator).getAttribute("innerText");
        assertEquals(emptyTableText,LocaleWeb.Table.emptyTitleDefault,
                String.format("Expected text '%s' not seen in actual '%s'", LocaleWeb.Table.emptyTitleDefault, emptyTableText));
        String tableSubTitle = findElementBy(tableSubTitleEmptyLocator).getAttribute("innerText");
        assertEquals(tableSubTitle, LocaleWeb.Table.emptySubTitleDefault, "Check if empty subtitle is the one expected");
    }

    @Override
    public void userSelectUSBankAccount() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String card = AutomationData.getDataFromExcel("actSummary", "usdPrimaryChequingAccount");
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(card));
    }

    @Override
    public void selectChequingAccount() throws Exception {
        //save list of Bank Accounts
        List<WebElement> ls = findElementsBy(listOfBankAccountsOnSummaryPage);
        ls.forEach(account -> accountListFromAccountSummary.add(account.getText().replaceAll(" ", " ").replaceAll(" ", " ").trim().replace(" ", "")));
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String card = getChequingAccount();
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(card));
    }

    @Override
    public void goToDownloadStatementScreenFromBankAccounts() throws Exception {
        Logger.logAction("Click on Download Link under Transactions Section");
        scrollToElement(transactionSectionHeaderBankAccountLoc);
        //WebElement elm = findElementByAndTime(transactionSectionHeaderBankAccountLoc, AutomationData.WAIT_TIME_20S);
        WebElement downloadLastStatementBtn = findElementByAndTime(downloadYourTransactionsLink, AutomationData.WAIT_TIME_20S);
        downloadLastStatementBtn.click();
    }

    @Override
    public void verifyUserIsInDownloadStatementScreenFromBankAccounts() throws Exception {
        Logger.logAction("Verifying user is on download your statement page");
        Modal downloadStatementPageModal = new Modal(downloadYourTransactionsModal);
        String downloadStatTitle = downloadStatementPageModal.getModalTileOrBodyText(downloadTransactionsModalTitle, AutomationData.WAIT_TIME_10S);
        assertTrue(downloadStatTitle.trim().equals(LocaleWeb.OverviewPage.downloadYourStatTitle), " Check if Download Your Statement window title is the proper one!");
    }

    @Override
    public void verifyLabelsOnDownloadTransactionModal() throws Exception {
        Logger.logAction("Verifying all the labels on download your statement page");
        Modal downloadStatementPageModal = new Modal(downloadYourTransactionsModal);
        WebElement elem = downloadStatementPageModal.getElementByInnerText(LocaleWeb.OverviewPage.downloadYourTransactionBodyDesc,true);
        Assert.assertTrue(elem.isDisplayed(),String.format("Expected Element '%s' not seen on the page",LocaleWeb.OverviewPage.downloadYourTransactionBodyDesc));
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadYourStatTitle, AutomationData.WAIT_TIME_5S);
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadYourTransactionWhichAccountLabelTxt, AutomationData.WAIT_TIME_5S);
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadYourTransactionAllAccountsLabelTxt, AutomationData.WAIT_TIME_5S);
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadYourTransactionWhichTransactionsLabelTxt, AutomationData.WAIT_TIME_5S);
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadYourTransactionAllTrxTxt, AutomationData.WAIT_TIME_5S);
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadYourTransactionCustomDateTxt, AutomationData.WAIT_TIME_5S);
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadYourTransactionFromLabelTxt, AutomationData.WAIT_TIME_5S);
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadYourTransactionToLabelTxt, AutomationData.WAIT_TIME_5S);
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadDownloadFormatLabelTxt, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyListOfAccountsOnDownloadTransactionModalMatchesWithAccountSummary() throws Exception {
        Logger.logAction("Compare list of Accounts on Download Transaction Modal and Account summary page");
        Modal downloadStatementPageModal = new Modal(downloadYourTransactionsModal);
        List<WebElement> ls = downloadStatementPageModal.getElementsFromModal(downloadTransactionsModalListOfAccounts, AutomationData.WAIT_TIME_10S);
        List<String> accountListFromModal = new ArrayList<>();
        ls.forEach(account -> accountListFromModal.add(account.getText().replaceAll(" ", " ").replaceAll(" ", " ").trim().replace(" ", "")));

        for (String expectedString : accountListFromAccountSummary) {
            boolean found = false;
            for (String actualString : accountListFromModal) {
                if (actualString.contains(expectedString)) {
                    found = true;
                    break;
                }
            }
            System.out.println(expectedString + " " + found);
            Assert.assertTrue(found);
        }
    }

    @Override
    public void clickDownloadTransactionButton() throws Exception {
        By radioButtonLoc = By.xpath("//fdc-radio-button-group//*[@value='userSelected']/following-sibling::label");
        WebElement elmRadioBtn = findElementBy(radioButtonLoc);
        elmRadioBtn.click();

        Logger.logAction("Click to download the transactions on Download statement page");
        Modal downloadStatementPageModal = new Modal(downloadYourTransactionsModal);
        WebElement elm = downloadStatementPageModal.getElementFromModal(downloadYourTransactionsBtnOnModalPage, AutomationData.WAIT_TIME_10S);
        scrollToElement(elm);
        elm.click();
    }

    @Override
    public void selectDownloadTransactionsInCSVFormatOfBankAccounts() throws Exception {
        Logger.logAction("Select the transaction in csv format on download your statement page");
        WebElement myFormatDropDown = findElementByAndTime(format, AutomationData.WAIT_TIME_5S);
        Select selectFormatMenu = new Select(myFormatDropDown);
        selectFormatMenu.selectByVisibleText(LocaleWeb.OverviewPage.downloadFormatOfStatement);
    }

    @Override
    public void selectTodayDate() throws Exception {
        TimeZone.setDefault(DefaultTimeZone);
        Calendar c = Calendar.getInstance();
        Logger.logComment(String.format("Selecting the '%s' Date", c.getTime()));
        selectAnyPassedDate(c.getTime());
    }

    @Override
    public void selectAnyPassedDate(Date sDate) throws Exception {
        DatePicker datepicker = new DatePicker(GlobalsWeb.datePickerShortMedTerm, GlobalsWeb.leftArrowShortMedTerm, GlobalsWeb.rightArrowShortMedTerm,
                GlobalsWeb.selectableShortMedDate, GlobalsWeb.selectableShortMedAttribute, GlobalsWeb.datePickerCloseBtn, WAIT_TIME_5S);
        LocalDate lDate = sDate.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
        datepicker.shortMediumSelectDate(lDate);
    }

    @Override
    public void verifyRequiredFieldValidationOnDownloadStatementModal() throws Exception {
        Modal downloadStatementPageModal = new Modal(downloadYourTransactionsModal);
        List<WebElement> ls = downloadStatementPageModal.getElementsFromModal(downloadStatementInLineErrors, AutomationData.WAIT_TIME_10S);
        List<String> actualText = new ArrayList<>();
        ls.forEach(text -> actualText.add(text.getText()));
        List<String> expectedText = new ArrayList<>();
        expectedText.add(LocaleWeb.OverviewPage.selectStartDateError);
        expectedText.add(LocaleWeb.OverviewPage.selectEndDateError);
        expectedText.add(LocaleWeb.OverviewPage.selectSoftwareFormatError);
        assertEquals(actualText, expectedText, "Required field validation is missing");
    }

    @Override
    public void clickOnFromCalendarButton() throws Exception {
        Logger.logComment(String.format("Clicking on %s on Lost/Stolen Takeover", "Calendar"));
        waitForAnElementPresenceToBeLocatedBy(calendarButtonFrom, AutomationData.WAIT_TIME_20S);
        scrollToElement(calendarButtonFrom);
        waitForElementToLoadBy(calendarButtonFrom, AutomationData.WAIT_TIME_20S);
        findElementBy(calendarButtonFrom).click();
    }
    @Override
    public void clickOnToCalendarButton() throws Exception {
        Logger.logComment(String.format("Clicking on %s on Lost/Stolen Takeover", "Calendar"));
        waitForAnElementPresenceToBeLocatedBy(calendarButtonTo, AutomationData.WAIT_TIME_20S);
        scrollToElement(calendarButtonTo);
        waitForElementToLoadBy(calendarButtonTo, AutomationData.WAIT_TIME_20S);
        findElementBy(calendarButtonTo).click();
    }

    @Override
    public void verifyLastSelectableDateInRangeByDays() throws Exception {
        String sLastSelectableDate = manageCard.getLastSelectableDate();
        LocalDate lastDate;
        if (LocaleWeb.isFrench()) {
            lastDate = LocalDate.parse(sLastSelectableDate, DateTimeFormatter.ofPattern("d/M/yyyy").withLocale(Locale.CANADA_FRENCH));
        } else {
            lastDate = LocalDate.parse(sLastSelectableDate, DateTimeFormatter.ofPattern("M/d/yyyy").withLocale(Locale.CANADA));
        }
        LocalDate currentDate = LocalDate.now(ZoneId.of("America/New_York"));
        long differenceInDays = ChronoUnit.DAYS.between(lastDate, currentDate);
        Logger.logComment(String.format("Check the Last Selectable Date '%s' was 90 Days before today: ", sLastSelectableDate));
        Assert.assertEquals(differenceInDays, 90, String.format(
                "Actual Days Difference '%s' does not match expected Difference '%s'", differenceInDays, 90));
    }

    @Override
    public void enterAndVerifyInvalidDatesFromOnDownloadTransactionModal() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(dateFromFormControlXpath);
        ArrayList<String> invalidValues = new ArrayList<>(Arrays.asList("ABCDEFGH", "!@#$%^&*"));
        //Verify All possible invalid values
        for (String inputVal : invalidValues) {
            input.sendTextToInput(dateInputXpath, inputVal, AutomationData.WAIT_TIME_20S);
            input.sendTab(dateInputXpath, WAIT_TIME_5S);
            List<String> errorTabText = new ArrayList<>(Arrays.asList(LocaleWeb.ManageCard.invalidDateErrTxt));
            input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
            WebElement inputBox = findElementBy(dateFromInputXpath);
            inputBox.click();
            inputBox.clear();
            input.sendTab(dateInputXpath, WAIT_TIME_60S);
        }
    }

    @Override
    public void enterAndVerifyInvalidDatesToOnDownloadTransactionModal() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(dateToFormControlXpath);
        ArrayList<String> invalidValues = new ArrayList<>(Arrays.asList("ABCDEFGH", "!@#$%^&*"));
        //Verify All possible invalid values
        for (String inputVal : invalidValues) {
            input.sendTextToInput(dateInputXpath, inputVal, AutomationData.WAIT_TIME_20S);
            input.sendTab(dateInputXpath, WAIT_TIME_5S);
            List<String> errorTabText = new ArrayList<>(Arrays.asList(LocaleWeb.ManageCard.invalidDateErrTxt));
            input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                    String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
            WebElement inputBox = findElementBy(dateToInputXpath);
            inputBox.click();
            inputBox.clear();
            input.sendTab(dateInputXpath, WAIT_TIME_60S);
        }
    }

    @Override
    public void enterFutureDateFromAndErrorOnDownloadTransactionModal() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(dateFromFormControlXpath);
        input.sendTextToInput(dateInputXpath, "12/12/2300", AutomationData.WAIT_TIME_20S);
        input.sendTab(dateInputXpath, WAIT_TIME_60S);
        List<String> errorTabText = new ArrayList<>(Arrays.asList(LocaleWeb.OverviewPage.futureDateError));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        input.wipeOutText(dateInputXpath, WAIT_TIME_60S);
    }

    @Override
    public void enterFutureDateToAndErrorOnDownloadTransactionModal() throws Exception {
        ElementInLineErrors input = new ElementInLineErrors(dateToFormControlXpath);
        input.sendTextToInput(dateInputXpath, "12/12/2300", AutomationData.WAIT_TIME_20S);
        input.sendTab(dateInputXpath, WAIT_TIME_60S);
        List<String> errorTabText = new ArrayList<>(Arrays.asList(LocaleWeb.OverviewPage.futureDateError));
        input.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        input.wipeOutText(dateInputXpath, WAIT_TIME_60S);
    }

    @Override
    public void clickAndCloseDownloadTransactionModalPage() throws Exception {
        Logger.logAction("Closing the download your statement page");
        Modal downloadStatementPageModal = new Modal(downloadYourTransactionsModal);
        Boolean isVisible = downloadStatementPageModal.verifyModalIsClosed(AutomationData.WAIT_TIME_20S);
        if (isVisible) {
            downloadStatementPageModal.clickOnModalCloseBtn(cancelDownloadYourTransactionsBtnOnModalPage, AutomationData.WAIT_TIME_10S);
        }
    }

    @Override
    public void verifyDownloadTransactionModalPageIsClosed() throws Exception {
        Logger.logAction("Verifying download your statement page is closed");
        Modal downloadStatementPageModal = new Modal(downloadYourTransactionsModal);
        Boolean isVisible = downloadStatementPageModal.verifyModalIsClosed(AutomationData.WAIT_TIME_20S);
        if (isVisible) {
            Assert.fail("Download Transaction Modal page failed to Close");
        }
    }

    @Override
    public void  verifyBankAccountsDownloadedTrxFile() throws Exception {
        Logger.logAction("Download transaction file from Perfecto and validate csv transaction header");

        String firstColHeaderString = LocaleWeb.TransactionsCSVHeader.bankAccountsHeader[0];
        List<String> expectedResults = Arrays.asList(LocaleWeb.TransactionsCSVHeader.bankAccountsHeader);

        PerfectoExecutionDownloader.getPerfectoExecutionFile(true, transactionFile);
        List<String> bankAccountsHeader = PerfectoExecutionDownloader.getTransactionsHeader(firstColHeaderString, transactionFile);
        assertThat(expectedResults, is(equalTo(bankAccountsHeader)));
    }

    @Override
    public void userSelectPrimaryChequingBankAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getPrimaryChequingAccount());
        WebElement primaryChequingAccount = findElementBy(By.xpath(String.format("//*[@id='accounts-container-BANK_ACCOUNTS']//*[contains(text(),'%s')]",cardPartialTxt)));
        primaryChequingAccount.click();
    }

    @Override
    public void userSelectUSDPrimaryChequingBankAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getUSDChequingAccount());
        WebElement usdPrimaryChequingAccount = findElementBy(By.xpath(String.format("//*[@id='accounts-container-BANK_ACCOUNTS']//*[contains(text(),'%s')]",cardPartialTxt)));
        usdPrimaryChequingAccount.click();
    }

    @Override
    public void userSelectOther3BankAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getOtherAccount3());
        WebElement other3Account = findElementBy(By.xpath(String.format("//*[@id='accounts-container-BANK_ACCOUNTS']//*[contains(text(),'%s')]",cardPartialTxt)));
        other3Account.click();
    }

    @Override
    public void verifyFullFundsOnHold() throws Exception {
        Logger.logAction("Verifying the Balance Block section when full funds are on hold");
        WebElement elm = findDisplayedElementFromElementsByAndTime(allFundsOnHoldLoc, AutomationData.WAIT_TIME_10S);
        assertTrue(elm.getAttribute("innerText").contains(LocaleWeb.OverviewPage.allFundsOnHoldLabelText),
                "check if " + LocaleWeb.OverviewPage.allFundsOnHoldLabelText + " is present ");
    }

    @Override
    public void verifyMoneyOnHoldAccordion() throws Exception {
        Logger.logAction("Verify Money on Hold accordion on Bank Accounts details page");
        this.moneyOnHoldAmount = findDisplayedElementFromElementsByAndTime(moneyOnHoldAmountLoc, WAIT_TIME_20S).getText();

        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm = getElementChainedByAndTime(moneyOnHoldAccordionLocatorByID, moneyOnHoldAccordionButton, AutomationData.WAIT_TIME_5S);
        String actualText = replaceNBSP(elm.getText());
        String expectedText = LocaleWeb.Accordion.moneyOnHold + this.moneyOnHoldAmount.replace(LocaleWeb.Accordion.moneyOnHold,"");
        assertEquals(actualText, expectedText, "Accordion title is not same as expected title");


        Accordion acc = new Accordion(moneyOnHoldAccordionLocatorByID, moneyOnHoldAccordionBody, moneyOnHoldAccordionButton);
        Boolean isExpanded = acc.isExpanded(AutomationData.WAIT_TIME_10S);
        if (!isExpanded) {
            assertFalse(acc.isExpanded(AutomationData.WAIT_TIME_10S), "Accordion is not Expanded ?");
            acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
        }

        // verify temp. hold text
        Logger.logComment("verifying the temp. hold text for accordion");
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.tempFundOnHoldMsgText, AutomationData.WAIT_TIME_3S);

        //verify footer label of accordion
        Logger.logComment("verifying the footer text under Money on Hold Accordion");
        String expectedAccFooterText = LocaleWeb.Accordion.moneyOnHoldFooter + this.moneyOnHoldAmount.replace(LocaleWeb.Accordion.moneyOnHold,"");
        acc.verifyAccordionContainsTxtByPassedText(expectedAccFooterText, WAIT_TIME_3S);
    }

    @Override
    public void validateMoneyOnHoldTransactionTable() throws Exception {
        Logger.logAction("Verify Money on Hold Transaction table for US account");
        Table table = new Table.Builder(this.appAccountFundsOnHoldTable)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        // check table header
        Logger.logComment("verifying the header/ title of Money on Hold Accordion");
        List<String> expectedHeader = Arrays.asList(new String[]{LocaleWeb.Table.onHoldSinceLabel, LocaleWeb.Table.moneyAvailableLabel,
                LocaleWeb.Table.descriptionHeaderLabel, LocaleWeb.Table.amountHeaderLabel});
        assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_3S));
    }

    @Override
    public void verifyAllTypesOfSortingMoneyOnHoldTable() throws Exception {
        Logger.logAction("Verify All types of sorting, date formatting, amount formatting and tool tips for holds");
        String currencyPattern = null;
        if (isFrench()) {
            currencyPattern = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})$";
        } else {
            currencyPattern = "^\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}$";
        }

        Table table = new Table.Builder(this.appAccountFundsOnHoldTable)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        // check table header
        Logger.logComment("Checking table headers for Money on hold accordion");
        List<String> expectedHeader = Arrays.asList(new String[]{LocaleWeb.Table.onHoldSinceLabel, LocaleWeb.Table.moneyAvailableLabel,
                LocaleWeb.Table.descriptionHeaderLabel, LocaleWeb.Table.amountHeaderLabel});
        assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_3S));

        //Check Hold details tooltip
        Logger.logComment("Checking the tool tip functionality for Bank holds");
        Tooltip myTooltip = new Tooltip(popoverHoldDetailsToolTipLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverHoldDetailsBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.holdDetailsPopOverBodyContent), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverHoldDetailsBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverHoldDetailsCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverHoldDetailsBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");

        // verify Date formatting
        Logger.logComment("Verifying the date formatting");
        List<String> ls = table.getTableColumnValuesOLD(LocaleWeb.Table.onHoldSinceLabel, Table.WhatTypeSort.DEFAULT, AutomationData.WAIT_TIME_60S);
        for (int i = 0; i < ls.size(); i++) {
            Boolean isDate = isPatternMatchesForDate(ls.get(i));
            if (!isDate) {
                Logger.logWarning("Date format failed to match with Data Dictionary");
                Assert.fail(String.format("Date format is not valid as specified pattern '%s'", ls.get(i)));
            }
        }

        //verify Amount formatting
        Logger.logComment("Verifying the amount formatting");
        List<String> lsAmount = table.getTableColumnValuesOLD(LocaleWeb.Table.amountHeaderLabel, Table.WhatTypeSort.DEFAULT, AutomationData.WAIT_TIME_60S);
        for (int i = 0; i < lsAmount.size(); i++) {
            Boolean isAmount = isPatternMatches(lsAmount.get(i), currencyPattern);
            if (!isAmount) {
                Logger.logWarning("Amount format failed to match with Data Dictionary");
                Assert.fail(String.format("Amount format is not valid as specified pattern '%s'", lsAmount.get(i)));
            }
        }
    }

    @Override
    public void verifyTableHeadersAndInvestmentHoldToolTip() throws Exception {

        Table table = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        // check table header
        List<String> expectedHeader = Arrays.asList(new String[]{LocaleWeb.Table.holdDetailsLabel, LocaleWeb.Table.onHoldSinceLabel,
                LocaleWeb.Table.moneyAvailableLabel, LocaleWeb.Table.amountHeaderLabel});
        assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_3S));

        //Check Hold details tooltip
        Tooltip myTooltip = new Tooltip(popoverHoldDetailsToolTipLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverHoldDetailsBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.investmentHoldPopOverBodyContent), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverHoldDetailsBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverHoldDetailsCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverHoldDetailsBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");
    }

    @Override
    public void validateBATransactionTableWithFilter() throws Exception {
        Table t = new Table.Builder(AccountDetailsWeb.transactionTable)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        Modal m = new Modal(filterModal);
        String accountWithTrx = AutomationData.getChequingAccount();
        Filter f = new Filter(accountWithTrx, filter, m, AutomationData.WAIT_TIME_10S);

        //Applying custom filter with search 'keyword' and 'To', 'From' dates
        Logger.logComment("Starting with custom filter for Bank Accounts transactions");
        String expectedFilter = f.applyCustomDateBAFilter();

        //Open transaction details
        Logger.logComment("Opening up the Transaction Detail page");
        clickOnBankAccountTransactionHyperlink();

        //verify filter is retained after returning from Transaction Detail page
        Logger.logComment("Starting to verify whether filter values are retained after returning from Transaction detail page");
        f.validateFilterSelection(expectedFilter);
    }

    @Override
    public void isQuickLinksExists() throws Exception {
        Logger.logComment("Investment Account Links are available on Account Summary page");

        SoftAssert softAssertion = new SoftAssert();
        List<WebElement> quickLinksList1 = findElementsBy(quickLinksTransferLocator);
        if (quickLinksList1.size() != 0) {
            String quickLinks1 = getElementText(quickLinksTransferLocator).trim();
            softAssertion.assertEquals(LocaleWeb.AccountTransfers.transfersLink, quickLinks1);
            Logger.logComment(String.format(" '%s' indicates show up at this time.", quickLinks1));
        }

        List<WebElement> quickLinksList2 = findElementsBy(quickLinksPayBillLocator);
        if (quickLinksList2.size() != 0) {
            String quickLinks2 = getElementText(quickLinksPayBillLocator).trim();
            softAssertion.assertEquals(LocaleWeb.BillPayments.labelPayBill, quickLinks2);
            Logger.logComment(String.format(" '%s' indicates show up at this time.", quickLinks2));
        }

        List<WebElement> quickLinksList3 = findElementsBy(quickLinksInteracLocator);
        if (quickLinksList3.size() != 0) {
            String quickLinks3 = getElementText(quickLinksInteracLocator).trim();
            softAssertion.assertTrue(quickLinks3.contains(LocaleWeb.SubHeader.labelInteracETransfer),"not valid");
            Logger.logComment(String.format(" '%s' indicates show up at this time.", quickLinks3));
        }

        List<WebElement> quickLinksList4 = findElementsBy(quickLinksManageLocator);
        if (quickLinksList4.size() != 0) {
            String quickLinks4 = getElementText(quickLinksManageLocator).trim();
            softAssertion.assertEquals(LocaleWeb.OverviewPage.quickLinksManageTxt, quickLinks4);
            Logger.logComment(String.format(" '%s' indicates show up at this time.", quickLinks4));
        }

        else if (quickLinksList1.size() == 0 && quickLinksList2.size() == 0 && quickLinksList3.size() == 0 && quickLinksList4.size() == 0){
            Logger.logComment("Quick Links List is not available");
        }
        softAssertion.assertAll();
    }
}