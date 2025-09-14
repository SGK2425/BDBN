package com.quantum.steps.ui.westernUnion.transferHistory;

import com.quantum.interfaces.WUTransferHistoryInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.westernUnion.*;
import com.quantum.steps.ui.globals.freddy.*;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.testng.Assert.assertTrue;

public abstract class WUTransferHistoryBase extends PageObject_Base implements WUTransferHistoryInterface {

    public static String wuConfirmationNumber, tempConfirmationNum;
    private static String textWithSpecialChars = "#$#$text@67^&";
    private static String cancelAccountSelected;
    private static String amountRefunded;
    private static String totalAmtDeducted;
    private static String dateTimeSent;
    private static String recipientName;
    private static String controlNumber;
    private static String newFirstName;
    private static String newLastName;
    private static String accountNumberDisplay;
    protected ThreadLocal<List<String>> acctList = new ThreadLocal<>();
    private static String filterSelected;
    private static final By wuTransferHistoryTab = By.xpath("//app-intl-remit-transfer-history-tab");
    private static final By filterBtn = By.xpath("//fdc-button[@icon='filter']//button");
    private static final By filterSideSheetModal = By.xpath("//fdc-side-sheet-modal");
    private static final By recipientNameInput = By.id("transfer-history-recipient-filter");
    private static final By filterCloseBtn = By.id("side-sheet-modal-close-icon");
    private static final By filterResetBtn = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.filterResetCTA));
    private static final By filterApplyBtn = By.xpath(String.format("//fdc-side-sheet-modal//fdc-button//span[contains(text(),'%s')]", LocaleWeb.WesternUnionMoneyTransfer.filterApplyCTA));
    private static final By defaultSelectedBtn = By.xpath(String.format("//fdc-radio-button-group//label[contains(text(),'%s')]//preceding-sibling::input[@type='radio']", LocaleWeb.WesternUnionMoneyTransfer.filterStatusAll));
    private static final By moneyTransferHistoryIntroMsgXpath = By.xpath("//app-intl-remit-transfer-history-tab//div[contains(@class,'fdc-body1')]");
    private static final By moneyTransferHistoryTableTitle = By.xpath("//app-intl-remit-transfer-history-tab//h2[contains(@class,'title-1')]");
    private static final By moneyTransferHistoryEmptyStateTxt1 = By.xpath("//app-intl-remit-transfer-history-tab//div[contains(@class,'fdc-subtitle1')]");
    private static final By moneyTransferHistoryEmptyStateTxt2 = By.xpath("//app-intl-remit-transfer-history-tab//div[contains(@class,'fdc-subtitle1')]//following-sibling::p");
    public static final By wuTransferHistoryTableXpath = By.xpath("//app-intl-remit-transfer-history-tab//table[contains(@id,'fdc-table')]");
    public static final By wuTransferHistoryPaginationSectionXpath = By.xpath("//app-intl-remit-transfer-history-tab//fdc-pagination");
    public static final By wufilteredStatusXpath = By.xpath("//fdc-filter//div[contains(@class,'filter-list')]");
    public static final By wuHistoryTableRowXpath = By.xpath("//app-intl-remit-transfer-history-tab//table[contains(@id,'fdc-table')]/tbody/tr");
    public static final By wuTransferStatus = By.xpath("//tbody//td[4]//span[contains(@class,'status-bullet')]//parent::span");
    public static final By wuMoneyTransferDetails = By.xpath("//app-intl-remit-transfer-details//fdc-details-page");

    //Money Transfer Details Page
    public static final By wuHistoryTotalAmtDeductedValue = By.xpath("//div[@id='intl-remit-transfer-details-to-label']//preceding-sibling::div[1]");
    public static final By wuHistoryFullNameValue = By.xpath("//div[@class='full-name']//div[contains(@class,'fdc-body1')]");
    public static final By wuHistoryStatusValue = By.xpath("//div[@id='intl-remit-transfer-details-status-value']//span[2]");
    public static final By wuHistoryStatusDesc = By.xpath("//div[@id='intl-remit-transfer-details-pending-transaction-text']//span");
    public static final By wuHistoryCancelCTA = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.WesternUnionMoneyTransfer.wuHistoryCancelCTA));
    public static final By wuHistoryEditRecipientCTA = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.WesternUnionMoneyTransfer.wuHistoryEditRecipientCTA));
    public static final By wuHistoryConfirmationNum = By.id("intl-remit-transfer-details-confirm-value");
    public static final By wuHistoryControlNum = By.id("intl-remit-transfer-details-wumoney-value");
    public static final By wuHistoryDestCountry = By.id("intl-remit-transfer-details-dest-country-value");
    public static final By wuHistoryCanadianAmt = By.id("intl-remit-transfer-details-sent-amount-value");
    public static final By wuHistoryForeignAmt = By.id("intl-remit-transfer-detailsdest-currency-value");
    public static final By wuHistoryExchangeRate = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.wuExchangeRateLabel));
    public static final By wuHistoryFee = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFeeLabel));
    public static final By wuHistoryPromoDiscount = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferPromoCodeDiscountLabel));
    public static final By wuHistoryDateTime = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.wuTransferDateTime));
    public static final By wuHistoryBreadcrumb = By.xpath("//fdc-breadcrumb//fdc-link//a");

    public static final By moneyHistoryCancelCTA = By.xpath(String.format("//fdc-button[@color='tertiary']//span[contains(text(),'%s')]", LocaleWeb.WesternUnionMoneyTransfer.wuHistoryCancelCTA));

    // Cancel Money Transfer

    private final By cancelWUBodyBy = By.xpath("//*[@class='takeover-body']");
    private final By cancelStep1AccountFDCSelectBy = By.xpath(".//fdc-dropdown[@id='intl-remit-cancel-money-from-account']");
    private final By cancelStep1AccountFDCSelectDropDownBy = By.xpath(".//select[contains(@class,'select')]");
    private final By cancelTransferTitle = By.id("intl-remit-cancel-money-takeover-title");
    public static final By amountRefundedValue = By.id("intl-remit-cancel-money-fee-val");
    private static final By totalAmountRefundedValue = By.id("intl-remit-cancel-money-discount-val");
    private static final By cancelMessage = By.xpath("//fdc-info-bar[@id='intl-remit-cancel-money-info-bar']//p");
    private static final By cancelDateTimeValue = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.wuTransferDateTime));
    private static final By cancelRecipientNameValue = By.xpath("//div[@id='intl-remit-cancel-money-to-account']//div[contains(@class,'fdc-body1')]");
    private static final By cancelConfirmValue =  By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.wuConfirmationNumLabel));
    private static final By cancelStep1ContinueBtn = By.xpath("//fdc-button[@id='intl-remit-cancel-money-takeover-primary-button']//button");
    private static final By cancelStep1CancelBtn = By.xpath("//fdc-button[@id='intl-remit-cancel-money-takeover-bottom-link']//button");
    private static final By cancelTransferTitleStep2 = By.id("intl-remit-cancel-money-inline-takeover-takeover-title");
    private static final By cancelDepositIntoAcct = By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]",LocaleWeb.WesternUnionMoneyTransfer.depositIntoAcctLabel));
    private static final By cancelTransferInfoAccordion = By.xpath(String.format("//fdc-accordion-panel//button//span[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.transferInfoHeading));
    private static final By cancelYourAddressAccordion = By.xpath(String.format("//fdc-accordion-panel//button//span[contains(text(),'%s')]",LocaleWeb.WesternUnionMoneyTransfer.yourAddressHeading));
    private static final By cancelControlNumValue =  By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.wuHistoryControlLabel));
    private static final By cancelDestCountryValue =  By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.wuCountryLabel));
    private static final By cancelDestAmountValue =  By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.wuForeignCurrencyLabel));
    private static final By cancelExchangeRateValue =  By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.wuExchangeRateLabel));
    private static final By cancelFeeValue =  By.xpath(String.format("//div[contains(text(),'%s')]//following-sibling::div[1]", LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFeeLabel));
    private static final By cancelSenderAddress = By.xpath(String.format("//button//span[contains(text(),'%s')]//parent::button//following-sibling::div",LocaleWeb.WesternUnionMoneyTransfer.yourAddressHeading));
    private static final By cancelInfoMsgXpath = By.xpath("//fdc-info-bar//span");
    private static final By cancelSuccessMsgXpath = By.id("intl-remit-cancel-money-step-3-text");
    private static final By cancelStep2ContinueBtn = By.xpath("//fdc-button[@id='intl-remit-cancel-money-inline-takeover-takeover-primary-button']//button");
    private static final By cancelStep2TermsAndCond = By.id("fraud-wu-consent");
    private static final By cancelStep3DoneBtn = By.id("intl-remit-cancel-money-step-3-takeover-takeover-primary-button");
    private static final By cancelStep3PrintLink = By.xpath("//app-cancel-money-wu-step3//fdc-print-button//fdc-link");

    //Change Recipient Name
    private static final By changeRecipientNameModal = By.xpath("//app-intl-remit-edit-recipient-modal//fdc-modal//div[@aria-labelledby='sb-modal-modal-title']");
    private static final By changeRecipientNameIntroMsg = By.xpath("//div[@aria-labelledby='sb-modal-modal-title']//p");
    private static final By recipientFirstNameTooltip = By.xpath("//fdc-popover[@id='wu-recipient-firstname-popover']//button[@aria-label='Popover tooltip']");
    private static final By recipientLastNameTooltip = By.xpath("//fdc-popover[@id='wu-recipient-lastname-popover']//button[@aria-label='Popover tooltip']");
    private static final By recipientFirstNameLabel = By.xpath("//fdc-input[@id='intl-remit-edit-recipient-firstname']//label");
    private static final By recipientLastNameLabel = By.xpath("//fdc-input[@id='intl-remit-edit-recipient-lastname']//label");
    private static final By firstNameTooltipContent = By.xpath("//fdc-popover[@id='wu-recipient-firstname-popover']//div[@popovercontent]");
    private static final By tooltipCloseBtn = By.xpath("//*[contains(@class,'close-order')]");
    private static final By lastNameTooltipContent = By.xpath("//fdc-popover[@id='wu-recipient-lastname-popover']//div[@popovercontent]");
    private static final By firstNameInput = By.xpath("//fdc-input[@id='intl-remit-edit-recipient-firstname']//input");
    private static final By lastNameInput = By.xpath("//fdc-input[@id='intl-remit-edit-recipient-lastname']//input");
    private static final By termsAndConditionsLink = By.xpath(String.format("//fdc-checkbox-refresh//a[@aria-label='%s']", LocaleWeb.WesternUnionMoneyTransfer.termsAndConditions));
    private static final By privacyPolicyLink = By.xpath(String.format("//fdc-checkbox-refresh//a[@aria-label='%s']", LocaleWeb.WesternUnionMoneyTransfer.privacyPolicy));
    private static final By termsAndConditionsCheckbx = By.id("update-agree-consent");
    private static final By updateRecipientNameBtn = By.xpath(String.format("//fdc-button//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.updateRecipientNameCTA));
    private static final By updateRecipientSuccessSnackbar = By.xpath("//fdc-snackbar//*[contains(@class,'trigger-inOutAnimation')and (@role='alert')]");
    private static final By changeRecipientTopNotifyFNameMissing = By.xpath(String.format("//app-inline-error-summary//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.recipientFirstNameMissingErr));
    private static final By changeRecipientTopNotifyFNameSplChar = By.xpath(String.format("//app-inline-error-summary//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.recipientFirstNameSplCharErr));
    private static final By changeRecipientTopNotifyLNameMissing = By.xpath(String.format("//app-inline-error-summary//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.recipientLastNameMissingErr));
    private static final By changeRecipientTopNotifyLNameSplChar = By.xpath(String.format("//app-inline-error-summary//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.recipientLastNameSplCharErr));
    private static final By changeRecipientTopNotifyTermsChkbxNotSelected = By.xpath(String.format("//app-inline-error-summary//fdc-link//span[contains(text(),\"%s\")]", LocaleWeb.WesternUnionMoneyTransfer.termsAndConditionsCheckboxErr));
    private static final By changeRecipientFirstNameErr = By.xpath("//fdc-input[@id='intl-remit-edit-recipient-firstname']//span");
    private static final By changeRecipientLastNameErr = By.xpath("//fdc-input[@id='intl-remit-edit-recipient-lastname']//span");
    private static final By changeRecipientCheckboxErr = By.xpath("//span[@id='wu-inline-error']");
    private static final By changeRecipientModalCloseBtn = By.id("sb-modal-modal-close-button");

    public enum WU_FILTER_STATUS{
        ALL("All"),
        PENDING("Pending"),
        EXPIRED("Expired"),
        REFUNDED("Refunded"),
        CANCELLED("Cancelled"),
        RECEIVED("Received"),
        READY_FOR_REFUND("READY_FOR_REFUND");

        private final String status;
        WU_FILTER_STATUS(String status) {
            this.status = status;
        }

        public String toString(){
            return status;
        }
    }

    /**
     * Get the list of eligible Accounts to be displayed in the Accounts dropdown
     * @return
     */
    public List<String> getAcctList() {
        Logger.logAction("Getting the list of accounts eligible to be displayed on Accounts dropdown");
        return acctList.get();
    }

    /**
     * Set the list of eligible Accounts to be displayed in the Accounts dropdown
     * @param eligibleAcctList
     */
    public void setAcctList(List<String> eligibleAcctList) {
        Logger.logAction("Setting the list of accounts eligible to be displayed on Accounts dropdown");
        acctList.set(eligibleAcctList);
    }

    /**
     * Verify User is on Western Union Transfer History Tab
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnWUTransferHistoryPage() throws Exception {
        Logger.logAction("Verifying user is on Western Union Transfer History tab");
        Assert.assertTrue(isElementExistsOnScreenBy(wuTransferHistoryTab, AutomationData.WAIT_TIME_60S),"Western Union Transfer History tab should be displayed.");
    }

    /**
     * Click on Filter button on Western Union Trnasfer History Tab
     * @throws Exception
     */
    @Override
    public void clickOnFilterButtonOnWUTransferHistoryPage() throws Exception {
        Logger.logAction("Clicking on Filter button and verifying Side sheet modal is displayed");
        clickElementBy(filterBtn, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(isElementExistsOnScreenBy(filterSideSheetModal, AutomationData.WAIT_TIME_30S), "Money Transfer History Side Modal should be displayed.");
    }

    /**
     * Verify the modal on Western Union Transfer History Tab
     * @throws Exception
     */
    @Override
    public void validateFilterModalOnWUTransferHistoryPage() throws Exception {
        Logger.logAction("Verifying Filter Modal on WU History page");
        Modal modal = new Modal(filterSideSheetModal);
        modal.verifyModalContainsTxtByPassedText(LocaleWeb.WesternUnionMoneyTransfer.filterModalHeader, AutomationData.WAIT_TIME_1S);
        modal.verifyModalContainsTxtByPassedText(LocaleWeb.WesternUnionMoneyTransfer.filterStatusLabel, AutomationData.WAIT_TIME_1S);
        modal.verifyModalContainsTxtByPassedText(LocaleWeb.WesternUnionMoneyTransfer.filterStatusAll, AutomationData.WAIT_TIME_1S);
        modal.verifyModalContainsTxtByPassedText(LocaleWeb.WesternUnionMoneyTransfer.filterStatusPending, AutomationData.WAIT_TIME_1S);
        modal.verifyModalContainsTxtByPassedText(LocaleWeb.WesternUnionMoneyTransfer.filterStatusExpired, AutomationData.WAIT_TIME_1S);
        modal.verifyModalContainsTxtByPassedText(LocaleWeb.WesternUnionMoneyTransfer.filterStatusRefunded, AutomationData.WAIT_TIME_1S);
        modal.verifyModalContainsTxtByPassedText(LocaleWeb.WesternUnionMoneyTransfer.filterStatusCancelled, AutomationData.WAIT_TIME_1S);
        modal.verifyModalContainsTxtByPassedText(LocaleWeb.WesternUnionMoneyTransfer.filterStatusReceived, AutomationData.WAIT_TIME_1S);
        modal.verifyModalContainsTxtByPassedText(LocaleWeb.WesternUnionMoneyTransfer.filterRecipient, AutomationData.WAIT_TIME_1S);
    }

    /**
     * Select the filter statu
     * @param status
     * @throws Exception
     */
    @Override
    public void selectFilterStatusWUTransferHistory(String status) throws Exception {
        Logger.logAction(String.format("Selecting filter status - %s",status));
        filterSelected = getElementText(String.format("//fdc-radio-button-group//input[@value='%s']//following-sibling::label",status)).trim();
        findElementByXpath(String.format("//fdc-radio-button-group//input[@value='%s']//following-sibling::label",status)).click();
    }

    /**
     * Verify Modal behavior when clicked outside the modal
     * @throws Exception
     */
    @Override
    public void clickOutsideModalOnWUTransferHistoryPage() throws Exception {
        Logger.logAction("Clicking outside the filter and modal to check the modal is dismissed");
        Modal modal = new Modal(filterSideSheetModal);
        modal.clickOutsideModal(filterSideSheetModal, AutomationData.WAIT_TIME_5S);
        Assert.assertFalse(isElementExistsOnScreenBy(filterSideSheetModal, AutomationData.WAIT_TIME_10S),"Filter Modal should not be displayed.");
    }

    /**
     * Verify Modal behavior when close button is clicked
     * @throws Exception
     */
    @Override
    public void clickCloseBtnOnWUTransferHistoryPage() throws Exception {
        Logger.logAction("Clicking close button to check the modal is dismissed");
        Modal modal = new Modal(filterSideSheetModal);
        modal.clickOnModalCloseBtn(filterCloseBtn, AutomationData.WAIT_TIME_10S);
        Assert.assertFalse(isElementExistsOnScreenBy(filterSideSheetModal, AutomationData.WAIT_TIME_10S),"Filter Modal should not be displayed.");
    }

    /**
     * Verify Filter modal is displayed
     * @throws Exception
     */
    @Override
    public void verifyFilterModalDisplayedWUTransferHistoryPage() throws Exception {
        Logger.logAction("Verifying Filter modal is displayed on Western Union Money Transfer History");
        Assert.assertTrue(isElementExistsOnScreenBy(filterSideSheetModal, AutomationData.WAIT_TIME_10S),"Filter Modal should be displayed.");
    }

    /**
     * Verify the Reset button behavior
     * @throws Exception
     */
    @Override
    public void verifyResetButtonWUTransferHistory() throws  Exception {
        Logger.logAction("Verifying the Reset button behavior to check if the default state is displayed.");
        clickElementBy(filterResetBtn, AutomationData.WAIT_TIME_10S);
        waitForAnElementPresenceToBeLocatedBy(defaultSelectedBtn, AutomationData.WAIT_TIME_30S);
        Assert.assertTrue(findElementBy(defaultSelectedBtn).isSelected(), "Default state not displayed.");
    }

    /**
     * Verify the content of the Money Transfer History page for Empty State
     * @throws Exception
     */
    @Override
    public void verifyTheEmptyMoneyTransferHistoryPage() throws Exception {
        Logger.logAction("Checking the Content of Money Transfer History Page in Empty State");
        waitForAnElementPresenceToBeLocatedBy(wuTransferHistoryTab,AutomationData.WAIT_TIME_20S);
        waitForAnElementPresenceToBeLocatedBy(moneyTransferHistoryEmptyStateTxt1,AutomationData.WAIT_TIME_20S);
        //Verifying the content of Money Transfer History Page in Empty state
        common.verifyTextByLocatorAndExpectedText(moneyTransferHistoryIntroMsgXpath,LocaleWeb.WesternUnionMoneyTransfer.moneyTransferHistoryIntroMsg);
        common.verifyTextByLocatorAndExpectedText(moneyTransferHistoryTableTitle,LocaleWeb.WesternUnionMoneyTransfer.historyTableTitle);
        common.verifyTextByLocatorAndExpectedText(moneyTransferHistoryEmptyStateTxt1,LocaleWeb.WesternUnionMoneyTransfer.moneyTransferHistoryEmptyStateTxt1);
        common.verifyTextByLocatorAndExpectedText(moneyTransferHistoryEmptyStateTxt2,LocaleWeb.WesternUnionMoneyTransfer.moneyTransferHistoryEmptyStateTxt2);
    }

    /**
     * Verify the Columns on Money Transfer History page
     * @throws Exception
     */
    @Override
    public void verifyWuColumnsTransferHistoryTable() throws Exception {
        Table t = new Table.Builder(wuTransferHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(wuTransferHistoryPaginationSectionXpath);
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.WesternUnionMoneyTransfer.dateColumn);
        columnsList.add(LocaleWeb.WesternUnionMoneyTransfer.recipientColumn);
        columnsList.add(LocaleWeb.WesternUnionMoneyTransfer.confirmationNumColumn);
        columnsList.add(LocaleWeb.WesternUnionMoneyTransfer.statusColumn);
        columnsList.add(LocaleWeb.WesternUnionMoneyTransfer.amountColumn);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Transfer History Table not found", column));
        }
    }

    /**
     * Verify the Money Transfer History results when filter is applied.
     * @throws Exception
     */
    @Override
    public void verifyWUFilterResults() throws Exception {
        List<String> displayStatusList = null;
        List<Map> wuTransactions = BOS_GetTransactionHistory.getListOfWUTransaction();
        Table t = new Table.Builder(wuTransferHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(wuTransferHistoryPaginationSectionXpath);
        //Checking if the filter result is empty
        if(isElementExistsOnScreenBy(wuTransferHistoryPaginationSectionXpath)) {
            Logger.logComment("Verifying the filtered result");
            displayStatusList = t.getTableColumnValues(LocaleWeb.WesternUnionMoneyTransfer.statusColumn, Table.WhatTypeSort.DEFAULT, 100, AutomationData.WAIT_TIME_60S);
            if(filterSelected.equalsIgnoreCase(LocaleWeb.WesternUnionMoneyTransfer.filterStatusAll))
            {
                Logger.logComment("Verifying all the transactions are displayed");
                Assert.assertTrue(wuTransactions.size() == displayStatusList.size(), "All transactions not displayed");
            }
            else {
                for(String status : displayStatusList){
                    Assert.assertEquals(status,filterSelected,String.format("Selected filter '%s' not as the expected filter value '%s'",status,filterSelected));
                }
            }
        }
       else{
           Logger.logComment(String.format("No transactions to display for selected '%s' filter. Verifying the expected content", filterSelected));
           common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.noFilterResultsHeading);
           common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.noFilterResultsBody);
       }
    }

    /**
     * Verify the Apply button behavior
     * @throws Exception
     */
    @Override
    public void verifyApplyButtonWUTransferHistory() throws  Exception {
        Logger.logAction("Verifying the Apply button behavior to check if the selected filter is applied");
        clickElementBy(filterApplyBtn, AutomationData.WAIT_TIME_10S);
        waitForAnElementPresenceToBeLocatedBy(wufilteredStatusXpath, AutomationData.WAIT_TIME_10S);
        String filterShowing = findElementBy(GlobalsWeb.filter).findElement(wufilteredStatusXpath).getAttribute("innerText").trim();
        Assert.assertEquals(filterShowing, filterSelected, String.format("Selected filter '%s' not as the expected filter value '%s'",filterShowing,filterSelected));
    }

    /**
     * Verify the WU Transfer History table when sorted based on Date
     * @throws Exception
     */
    @Override
    public void verifyWUDateColumnSorting() throws Exception {
        Logger.logAction("Verifying ascending sort for Date Column");
        common.columnSorting(wuTransferHistoryTableXpath, wuTransferHistoryPaginationSectionXpath, LocaleWeb.WesternUnionMoneyTransfer.dateColumn, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING);
        Logger.logComment("Verifying descending sort for Date Column");
        common.columnSorting(wuTransferHistoryTableXpath, wuTransferHistoryPaginationSectionXpath, LocaleWeb.WesternUnionMoneyTransfer.dateColumn, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Verify the WU Transfer History table when sorted based on Recipient
     * @throws Exception
     */
    @Override
    public void verifyWURecipientColumnSorting() throws Exception {
        Logger.logAction("Verifying ascending sort for Recipient Column");
        common.columnSorting(wuTransferHistoryTableXpath, wuTransferHistoryPaginationSectionXpath, LocaleWeb.WesternUnionMoneyTransfer.recipientColumn, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
        Logger.logComment("Verifying descending sort for Recipient Column");
        common.columnSorting(wuTransferHistoryTableXpath, wuTransferHistoryPaginationSectionXpath, LocaleWeb.WesternUnionMoneyTransfer.recipientColumn, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Verify the WU Transfer History table when sorted based on Confirmation Number
     * @throws Exception
     */
    @Override
    public void verifyWUConfirmationNumberColumnSorting() throws Exception {
        Logger.logAction("Verifying ascending sort for Confirmation Number Column");
        common.columnSorting(wuTransferHistoryTableXpath, wuTransferHistoryPaginationSectionXpath, LocaleWeb.WesternUnionMoneyTransfer.confirmationNumColumn, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
        Logger.logComment("Verifying descending sort for Confirmation Number Column");
        common.columnSorting(wuTransferHistoryTableXpath, wuTransferHistoryPaginationSectionXpath, LocaleWeb.WesternUnionMoneyTransfer.confirmationNumColumn, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Verify the WU Transfer History table when sorted based on Status
     * @throws Exception
     */
    @Override
    public void verifyWUStatusColumnSorting() throws Exception {
        Logger.logAction("Verifying ascending sort for Status Column");
        common.columnSorting(wuTransferHistoryTableXpath, wuTransferHistoryPaginationSectionXpath, LocaleWeb.WesternUnionMoneyTransfer.statusColumn, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
        Logger.logComment("Verifying descending sort for Status Column");
        common.columnSorting(wuTransferHistoryTableXpath, wuTransferHistoryPaginationSectionXpath, LocaleWeb.WesternUnionMoneyTransfer.statusColumn, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    /**
     * Verify the WU Transfer History table when sorted based on Amount
     * @throws Exception
     */
    @Override
    public void verifyWUAmountColumnSorting() throws Exception {
        Logger.logAction("Verifying ascending sort for Amount Column");
        common.columnSorting(wuTransferHistoryTableXpath, wuTransferHistoryPaginationSectionXpath, LocaleWeb.WesternUnionMoneyTransfer.amountColumn, Table.WhatDataType.INTEGER, Table.WhatTypeSort.DESCENDING);
        Logger.logComment("Verifying descending sort for Amount Column");
        common.columnSorting(wuTransferHistoryTableXpath, wuTransferHistoryPaginationSectionXpath, LocaleWeb.WesternUnionMoneyTransfer.amountColumn, Table.WhatDataType.INTEGER, Table.WhatTypeSort.ASCENDING);
    }

    /**
     * Get the Confirmation Number of the first Pending Transfer on Transfer History.
     *      * @return
     * @throws Exception
     */
    public String getConfirmationNumForFirstPendingTransfer() throws Exception {
        String confirmationNum = null;
        List<Map> wuTransactions = BOS_GetTransactionHistory.getListOfWUTransaction();
        if(isElementExistsOnScreenBy(wuTransferHistoryPaginationSectionXpath)) {
          for(Map transaction : wuTransactions){
              String transactionStatus = (String) transaction.get(BOS_Base.Key.status);
              if(transactionStatus.equals(WU_FILTER_STATUS.PENDING.toString())){
                  tempConfirmationNum = (String) transaction.get(BOS_Base.Key.confirmationNumber);
                  BOS_WU_GetTransactionDetails.bosWUGetTransactionDetails();
                  if(!BOS_WU_GetTransactionDetails.getStatusCode().equalsIgnoreCase(WU_FILTER_STATUS.READY_FOR_REFUND.toString())) {
                      confirmationNum = tempConfirmationNum;
                      Logger.logComment(String.format("Confirmation Number of the transaction : '%s'", confirmationNum));
                      break;
                  }
                  else {
                      Logger.logComment("The Pending transaction is Ready to be refunded");
                  }
              }
          }
        }
        return confirmationNum;
    }

    /**
     * Click on a payee on Transfer History Tab
     * @throws Exception
     */
    @Override
    public void clickAPayeeOnWUHistoryList() throws Exception {
        wuConfirmationNumber = getConfirmationNumForFirstPendingTransfer();
        Table t = new Table.Builder(wuTransferHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(wuTransferHistoryPaginationSectionXpath);
        verifyWUDateColumnSorting();
        int rowNumberToClick = t.getRowNumberWithTextInASpecificColumn(wuConfirmationNumber, LocaleWeb.WesternUnionMoneyTransfer.confirmationNumColumn);
        Logger.logComment(String.format("Clicking on transaction with confirmation number '%s'", wuConfirmationNumber));
        t.clickDesiredElementByColNameAndRowNum(LocaleWeb.WesternUnionMoneyTransfer.confirmationNumColumn, rowNumberToClick, ".//a");
    }

    /**
     * Click on Cancel Transfer CTA of Money Transfer Details page
     * @throws Exception
     */
    @Override
    public void clickCancelTransferCTAOnDetails() throws Exception {
        Logger.logAction("Clicking on Cancel Transfer CTA");
        BOS_WU_InitCancelMoneyTransfer.bosWUInitCancelMoneyTransfer();
        clickElementBy(moneyHistoryCancelCTA, AutomationData.WAIT_TIME_5S);
    }

    /**
     * Verify the details on Cancel your Money Transfer Step 1
     * @throws Exception
     */
    @Override
    public void validateCancelTransfer() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(cancelTransferTitle, AutomationData.WAIT_TIME_30S);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.cancelMoneyTransferTitle);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.cancelOptionTxt);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.amountRefundedLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.cancelTotalAmtDeducted);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientInfoLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuTransferDateTime);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuConfirmationNumLabel);

        Map<String,String> transactionDetails = BOS_WU_InitCancelMoneyTransfer.getCancelTransactionDetails();
        amountRefunded = String.valueOf(transactionDetails.get(BOS_Base.Key.sentAmount));
        totalAmtDeducted = String.valueOf(transactionDetails.get(BOS_Base.Key.totalAmount));
        dateTimeSent = transactionDetails.get(BOS_Base.Key.dateTimeSent);
        recipientName = String.format("%s %s", transactionDetails.get(BOS_Base.Key.firstName), transactionDetails.get(BOS_Base.Key.lastName));

        common.verifyTextByLocatorAndExpectedText(amountRefundedValue, common.getCurrencyFormat(new BigDecimal(amountRefunded)));
        common.verifyTextByLocatorAndExpectedText(totalAmountRefundedValue, common.getCurrencyFormat(new BigDecimal(totalAmtDeducted)));
        common.verifyTextByLocatorAndExpectedText(cancelDateTimeValue, dateTimeSent);
        common.verifyTextByLocatorAndExpectedText(cancelRecipientNameValue, recipientName);
        common.verifyTextByLocatorAndExpectedText(cancelConfirmValue, wuConfirmationNumber);
        selectAccountInCancelWUForm();
    }

    /**
     * Verify the Details on Money Transfer Details page
     * @throws Exception
     */
    @Override
    public void verifyMoneyTransferDetailsPage() throws Exception {
        Logger.logAction("Verifying user is on Western Union Money Details page");
        waitForAnElementPresenceToBeLocatedBy(wuHistoryFullNameValue, AutomationData.WAIT_TIME_60S);
        Map<String, String> transferDetails = BOS_WU_GetTransactionDetails.getTransactionDetails();
            String fullName = String.format("%s %s", transferDetails.get(BOS_Base.Key.firstName), transferDetails.get(BOS_Base.Key.lastName));
            common.verifyTextByLocatorAndExpectedText(wuHistoryFullNameValue, fullName);
            String confirmationNo = transferDetails.get(BOS_Base.Key.confirmationId);
            common.verifyTextByLocatorAndExpectedText(wuHistoryConfirmationNum, confirmationNo);
            String controlNum = transferDetails.get(BOS_Base.Key.wuMoneyControlId);
            common.verifyTextByLocatorAndExpectedText(wuHistoryControlNum, controlNum);
            String destCountry = transferDetails.get(BOS_Base.Key.destinationCountry);
            common.verifyTextByLocatorAndExpectedText(wuHistoryDestCountry, destCountry);
            String dateTime = transferDetails.get(BOS_Base.Key.dateTimeSent);
            common.verifyTextByLocatorAndExpectedText(wuHistoryDateTime, dateTime);
            String totalAmount = String.valueOf(transferDetails.get(BOS_Base.Key.totalAmount));
            String canadianAmt = String.valueOf(transferDetails.get(BOS_Base.Key.sentAmount));
            String destinationAmt = String.valueOf(transferDetails.get(BOS_Base.Key.destAmount));
            Double amount = Double.parseDouble(destinationAmt);
            String exchangeRate = String.valueOf(transferDetails.get(BOS_Base.Key.exchangeRate));
            Double exchangeAmt = Double.parseDouble(exchangeRate);
            String exchangeRateFormatted =   common.currencyFormatterFixedDecimalDigits(BigDecimal.valueOf((exchangeAmt)), Locale.CANADA,2).replace("$","");
             String fee = transferDetails.get(BOS_Base.Key.fee);
            String destCurrencyCode = transferDetails.get(BOS_Base.Key.destinationCurrency);

        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuHistoryDetailsTitle);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuHistoryTotalAmtDeducted);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientInfoLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuConfirmationNumLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuHistoryControlLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuCountryLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuCanadianAmountLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuForeignCurrencyLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuExchangeRateLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFeeLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuImportantInfo);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuFeeMsg);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuHistoryPendingDesc);

        if(LocaleWeb.isFrench()){
            common.verifyTextByLocatorAndExpectedText(wuHistoryTotalAmtDeductedValue, totalAmount.replace(".",","));
            common.verifyTextByLocatorAndExpectedText(wuHistoryCanadianAmt, canadianAmt.replace(".",","));
            DecimalFormatSymbols formatterSymbol = DecimalFormatSymbols.getInstance(Locale.CANADA_FRENCH);
            NumberFormat formatter =  new DecimalFormat("# ###.00", formatterSymbol);
            common.verifyTextByLocatorAndExpectedText(wuHistoryForeignAmt, formatter.format(amount).replace(".",","));
            common.verifyTextByLocatorAndExpectedText(wuHistoryFee, fee.replace(".",","));
            common.verifyTextByLocatorAndExpectedText(wuHistoryExchangeRate, exchangeRateFormatted.replace(".",","));
        }else {
            common.verifyTextByLocatorAndExpectedText(wuHistoryTotalAmtDeductedValue, common.getCurrencyFormat(new BigDecimal(totalAmount)));
            common.verifyTextByLocatorAndExpectedText(wuHistoryCanadianAmt, common.getCurrencyFormat(new BigDecimal(canadianAmt)));
            DecimalFormatSymbols formatterSymbol = DecimalFormatSymbols.getInstance(Locale.CANADA);
            NumberFormat formatter =  new DecimalFormat("#,###.00", formatterSymbol);
            common.verifyTextByLocatorAndExpectedText(wuHistoryForeignAmt, String.format("%s %s", formatter.format(amount), destCurrencyCode));
            common.verifyTextByLocatorAndExpectedText(wuHistoryFee, common.getCurrencyFormat(new BigDecimal(fee)));
            common.verifyTextByLocatorAndExpectedText(wuHistoryExchangeRate, exchangeRateFormatted.replace("$",""));
        }
    }

    /**
     * Search and Verify the WU transaction on Money Transfer History list and details page.
     *
     * @throws Exception
     */
    @Override
    public void searchAndVerifyDetailsOnWUMoneySent() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(wuTransferHistoryTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(wuHistoryTableRowXpath, AutomationData.WAIT_TIME_60S);

        // Build table component
        Table t = new Table.Builder(wuTransferHistoryTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(wuTransferHistoryPaginationSectionXpath);

        // Get pending  WU Money Transfers from transaction object
        int count = wuMoneyTransaction.getCountOfPendingMoneyTransfers();

        // Loop through Pending transactions from transaction object
        for (int i = 0; i < count; i++) {
            JSONObject transaction = wuMoneyTransaction.getPendingTransaction(i);
            String expectedTotalAmount = transaction.get(wuMoneyTransaction.getCanadianAmountKey()).toString().replace("$", "");
            String expectedDate = transaction.get(wuMoneyTransaction.getSendWUDateKey()).toString();
            wuConfirmationNumber = transaction.get(wuMoneyTransaction.getConfirmationNumberKey()).toString();
            String recipientName = transaction.get(wuMoneyTransaction.getRecipientNameKey()).toString();
            expectedTotalAmount = common.getCurrencyFormat(new BigDecimal(expectedTotalAmount));

            ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
            valueToSearch.put(LocaleWeb.WesternUnionMoneyTransfer.dateColumn, expectedDate);
            valueToSearch.put(LocaleWeb.WesternUnionMoneyTransfer.recipientColumn, recipientName);
            valueToSearch.put(LocaleWeb.WesternUnionMoneyTransfer.confirmationNumColumn, wuConfirmationNumber);
            valueToSearch.put(LocaleWeb.WesternUnionMoneyTransfer.amountColumn, expectedTotalAmount);
            Logger.logComment(String.format("Searching for Money sent Table with following parameters: '%s'", valueToSearch));

            int rowToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
            t.clickDesiredElementByColNameAndRowNum(LocaleWeb.WesternUnionMoneyTransfer.confirmationNumColumn, rowToClick, ".//a");
            waitForAnElementPresenceToBeLocatedBy(wuMoneyTransferDetails, AutomationData.WAIT_TIME_30S);
            // Confirming the details sent on Money Transfer Details page
            confirmMoneyTransferDetailsForWUMoneySent(transaction);
        }
    }

    /**
     * Verify and confirm the details on Money Transfer Details matches the transaction object
     * @param transaction
     * @throws Exception
     */
    public void confirmMoneyTransferDetailsForWUMoneySent(JSONObject transaction) throws Exception {
        Logger.logAction("Verifying the details entered on Send WU form is displayed on Money Transfer Details page");
        waitForAnElementPresenceToBeLocatedBy(wuHistoryTotalAmtDeductedValue, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuHistoryDetailsTitle);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuHistoryTotalAmtDeducted);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientInfoLabel);
        common.verifyTextByLocatorAndExpectedText(wuHistoryFullNameValue, transaction.get(wuMoneyTransaction.getRecipientNameKey()).toString());
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuConfirmationNumLabel);
        common.verifyTextByLocatorAndExpectedText(wuHistoryConfirmationNum, transaction.get(wuMoneyTransaction.getConfirmationNumberKey()).toString());
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuHistoryControlLabel);
        common.verifyTextByLocatorAndExpectedText(wuHistoryControlNum, transaction.get(wuMoneyTransaction.getControlNumberKey()).toString());
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuCountryLabel);
        common.verifyTextByLocatorAndExpectedText(wuHistoryDestCountry, transaction.get(wuMoneyTransaction.getDestinationCountryKey()).toString());
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuCanadianAmountLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuForeignCurrencyLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuExchangeRateLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFeeLabel);
        if(LocaleWeb.isFrench()){
            common.verifyTextByLocatorAndExpectedText(wuHistoryTotalAmtDeductedValue, transaction.get(wuMoneyTransaction.getTotalAmountKey()).toString().replace(".",","));
            common.verifyTextByLocatorAndExpectedText(wuHistoryCanadianAmt, transaction.get(wuMoneyTransaction.getCanadianAmountKey()).toString().replace(".",","));
            common.verifyTextByLocatorAndExpectedText(wuHistoryForeignAmt, transaction.get(wuMoneyTransaction.getDestinationAmountKey()).toString().replace(".",","));
            common.verifyTextByLocatorAndExpectedText(wuHistoryExchangeRate, transaction.get(wuMoneyTransaction.getExchangeRateKey()).toString().replace(".",","));
            common.verifyTextByLocatorAndExpectedText(wuHistoryFee, transaction.get(wuMoneyTransaction.getFeeKey()).toString().replace(".",","));
        }else {
            common.verifyTextByLocatorAndExpectedText(wuHistoryTotalAmtDeductedValue, transaction.get(wuMoneyTransaction.getTotalAmountKey()).toString());
            common.verifyTextByLocatorAndExpectedText(wuHistoryCanadianAmt, transaction.get(wuMoneyTransaction.getCanadianAmountKey()).toString());
            common.verifyTextByLocatorAndExpectedText(wuHistoryForeignAmt, transaction.get(wuMoneyTransaction.getDestinationAmountKey()).toString());
            common.verifyTextByLocatorAndExpectedText(wuHistoryExchangeRate, transaction.get(wuMoneyTransaction.getExchangeRateKey()).toString());
            common.verifyTextByLocatorAndExpectedText(wuHistoryFee, transaction.get(wuMoneyTransaction.getFeeKey()).toString());
        }
    }

    /**
     * User selects "Account" in Send Western Union Money Transfer form
     * @throws Exception
     */
    @Override
    public void selectAccountInCancelWUForm() throws Exception {
        Logger.logAction("Selecting Account from the account dropdown");
        setAcctList(BOS_WU_InitCancelMoneyTransfer.getAccountNamesFromCancelAPI());
        List<String> acctListDrop =
                Stream.concat(Arrays.asList(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFromAccountDefaultVal).stream(),
                                getAcctList().stream())
                        .collect(Collectors.toList());
        String acctList = acctListDrop.get(1);
        Logger.logComment(String.format("Account to be selected is '%s'",acctList));
        selectDropdownByIndex(cancelStep1AccountFDCSelectDropDownBy,1, true);
        cancelAccountSelected = common.getSelectedDropDownValue(new ByChained(cancelWUBodyBy, cancelStep1AccountFDCSelectBy, cancelStep1AccountFDCSelectDropDownBy),
                AutomationData.WAIT_TIME_3S);
        List<Map> acctLists = BOS_WU_InitCancelMoneyTransfer.getAccountList();
        for (Map account : acctLists) {
            String accountName = ((String) account.get(BOS_Base.Key.name));
            if (accountName.contains(cancelAccountSelected)) {
                accountNumberDisplay = ((String) account.get(BOS_Base.Key.accountNumberDisplay));
                break;
            }
        }

    }

    /**
     * Clicking on Continue button in Cancel Money Transfer Step 1
     * @throws Exception
     */
    @Override
    public void clickContinueBtnCancelMoneyTransferStep1() throws Exception {
        Logger.logAction("Clicking on Continue button in Cancel Money Transfer Step 1");
        clickElementBy(cancelStep1ContinueBtn, AutomationData.WAIT_TIME_5S);
    }

    /**
     * Verifying the details on Cancel Money Transfer Step 2
     * @throws Exception
     */
    @Override
    public void validateCancelTransferDetailsStep2() throws Exception {
        Logger.logAction("Verifying the details on Cancel Money Transfer Step 2");
        waitForAnElementPresenceToBeLocatedBy(cancelTransferTitleStep2, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.cancellationDetailsHeading);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.amountRefundedLabel);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.cancelTotalAmtDeducted);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferRecipientInfoLabel);
        common.verifyTextByLocatorAndExpectedText(cancelRecipientNameValue, recipientName);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuTransferDateTime);
        common.verifyTextByLocatorAndExpectedText(cancelDateTimeValue, dateTimeSent);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuConfirmationNumLabel);
        common.verifyTextByLocatorAndExpectedText(cancelConfirmValue, wuConfirmationNumber);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.depositIntoAcctLabel);


        WebElement cancelInfoMsg = getElementChainedByAndTime(cancelWUBodyBy, cancelInfoMsgXpath, AutomationData.WAIT_TIME_3S);
        verifyInnerText(cancelInfoMsg, LocaleWeb.WesternUnionMoneyTransfer.cancelStep2Message, true);

        //Expand Transfer Information accordion and verify details
        clickElementBy(cancelTransferInfoAccordion, AutomationData.WAIT_TIME_5S);
         Map<String,String> transactionDetails = BOS_WU_InitCancelMoneyTransfer.getCancelTransactionDetails();
          controlNumber = transactionDetails.get(BOS_Base.Key.wuMoneyControlId);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuHistoryControlLabel);
        common.verifyTextByLocatorAndExpectedText(cancelControlNumValue, controlNumber);
        String destinationCountry = transactionDetails.get(BOS_Base.Key.destinationCountry);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuCountryLabel);
        common.verifyTextByLocatorAndExpectedText(cancelDestCountryValue, destinationCountry);
        String destinationAmount = String.valueOf(transactionDetails.get(BOS_Base.Key.destAmount));
        Double amount = Double.parseDouble(destinationAmount);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuForeignCurrencyLabel);
        String exchangeRate = String.valueOf(transactionDetails.get(BOS_Base.Key.exchangeRate));
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.wuExchangeRateLabel);
        common.verifyTextByLocatorAndExpectedText(cancelExchangeRateValue, exchangeRate);
        String fee = transactionDetails.get(BOS_Base.Key.fee);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.sendMoneyTransferFeeLabel);
       common.verifyTextByLocatorAndExpectedText(cancelDepositIntoAcct, accountNumberDisplay);

        if(LocaleWeb.isFrench()){
            common.verifyTextByLocatorAndExpectedText(amountRefundedValue, amountRefunded.replace(".",","));
            DecimalFormatSymbols formatterSymbol = DecimalFormatSymbols.getInstance(Locale.CANADA_FRENCH);
            NumberFormat formatter =  new DecimalFormat("# ###.00", formatterSymbol);
            common.verifyTextByLocatorAndExpectedText(cancelDestAmountValue, formatter.format(amount).replace(".",","));
            common.verifyTextByLocatorAndExpectedText(cancelFeeValue, fee.replace(".",","));

        }else {
            common.verifyTextByLocatorAndExpectedText(amountRefundedValue, amountRefunded);
            DecimalFormatSymbols formatterSymbol = DecimalFormatSymbols.getInstance(Locale.CANADA);
            NumberFormat formatter =  new DecimalFormat("#,###.00", formatterSymbol);
            common.verifyTextByLocatorAndExpectedText(cancelDestAmountValue, formatter.format(amount));
            common.verifyTextByLocatorAndExpectedText(cancelFeeValue, fee);
        }

        //Expand Your Address accordion and verify details
        clickElementBy(cancelYourAddressAccordion, AutomationData.WAIT_TIME_5S);
        String addressToValidate = BOS_InitSendMoneyTransfer.getAddress();
        WebElement address = getElementChainedByAndTime(cancelWUBodyBy, cancelSenderAddress,
                AutomationData.WAIT_TIME_3S);
        verifyInnerText(address,addressToValidate,true);
    }

    /**
     * Verifying the Cancel Transfer Success page
     * @throws Exception
     */
    @Override
    public void validateCancelTransferSuccess() throws Exception {
        Logger.logAction("Verifying the Cancel Transfer Success page");
        waitForAnElementPresenceToBeLocatedBy(cancelStep3PrintLink, AutomationData.WAIT_TIME_30S);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.cancelMoneyTransferTitle);
        common.verifyTextByContainText(LocaleWeb.WesternUnionMoneyTransfer.cancelSuccessDone);
        if(LocaleWeb.isFrench())
        {
            common.verifyTextByContainText(amountRefunded.replace(".",","));
        }
        else {
            common.verifyTextByContainText(amountRefunded);
        }
        common.verifyTextByContainText(String.format(LocaleWeb.WesternUnionMoneyTransfer.cancelMsgWithConfNum, recipientName, cancelAccountSelected.substring(0,cancelAccountSelected.indexOf("$")).trim()));
    }

    /**
     * Clicking on Continue button in Cancel Money Transfer Step 2
     * @throws Exception
     */
    @Override
    public void clickContinueOnCancelMoneyTransferStep2() throws Exception {
        Logger.logAction("Clicking on Continue button in Cancel Money Transfer Step 2");
        clickElementBy(cancelStep2ContinueBtn, AutomationData.WAIT_TIME_5S);
    }

    /**
     * Clicking on Terms and Conditions checkbox on Cancel Money Transfer Step 2
     * @throws Exception
     */
    @Override
    public void clickCancelTermsAndConditionsStep2() throws Exception {
        Logger.logAction("Clicking on Terms and Conditions checkbox");
        clickElementBy(cancelStep2TermsAndCond, AutomationData.WAIT_TIME_3S);
    }

    /**
     * Clicking on Edit Recipient CTA on Money Transfer Details page
     * @throws Exception
     */
    @Override
    public void clickEditRecipientCTA() throws Exception {
        Logger.logAction("Clicking on Edit Recipient CTA on Money Transfer Details page");
        BOS_WU_InitEditRecipientName.bosWUInitEditRecipientName();
        clickElementBy(wuHistoryEditRecipientCTA, AutomationData.WAIT_TIME_3S);
    }

    /**
     * Verifying the Change Recipient Name modal
     * @throws Exception
     */
    @Override
    public void validateChangeRecipientNameModal() throws Exception {
        Logger.logAction("Verifying the Change Recipient Name modal");
        Modal modal = new Modal(changeRecipientNameModal);
        modal.verifyModalContainsTxtByPassedText(LocaleWeb.WesternUnionMoneyTransfer.changeRecipientNameTitle, AutomationData.WAIT_TIME_1S);
        modal.verifyInnerText(changeRecipientNameIntroMsg, LocaleWeb.WesternUnionMoneyTransfer.changeRecipientIntroMsg);
        common.verifyTextByLocatorAndExpectedText(recipientFirstNameLabel, LocaleWeb.WesternUnionMoneyTransfer.recipientFirstName);
        common.verifyTextByLocatorAndExpectedText(recipientLastNameLabel, LocaleWeb.WesternUnionMoneyTransfer.recipientLastName);

        Tooltip firstNameTooltip = new Tooltip(recipientFirstNameTooltip);
        firstNameTooltip.clickOnToolTip(AutomationData.WAIT_TIME_10S);
        String firstNameBodyText = firstNameTooltip.getTextElementByInTooTip(firstNameTooltipContent, AutomationData.WAIT_TIME_20S);
        assertTrue(firstNameBodyText.equalsIgnoreCase(LocaleWeb.WesternUnionMoneyTransfer.recipientNameTooltip), "Content of First name tooltip mismatch");
        firstNameTooltip.clickOnTooltipCloseBtn(tooltipCloseBtn, AutomationData.WAIT_TIME_5S);

        Tooltip lastNameTooltip = new Tooltip(recipientLastNameTooltip);
        lastNameTooltip.clickOnToolTip(AutomationData.WAIT_TIME_10S);
        String lastNameBodyText = lastNameTooltip.getTextElementByInTooTip(lastNameTooltipContent, AutomationData.WAIT_TIME_20S);
        assertTrue(lastNameBodyText.equalsIgnoreCase(LocaleWeb.WesternUnionMoneyTransfer.recipientNameTooltip), "Content of Last name tooltip mismatch");
        lastNameTooltip.clickOnTooltipCloseBtn(tooltipCloseBtn, AutomationData.WAIT_TIME_5S);

        Map<String,String> recipientName = BOS_WU_InitEditRecipientName.getRecipientOriginalName();
        String originalFirstName = recipientName.get(BOS_Base.Key.originalFirstName);
        String originalLastName = recipientName.get(BOS_Base.Key.originalLastName);
        Assert.assertEquals(findElementBy(firstNameInput).getAttribute("value"), originalFirstName);
        Assert.assertEquals(findElementBy(lastNameInput).getAttribute("value"), originalLastName);
        clickElement(termsAndConditionsLink);
        verifyLinkOnNewWindow(LocaleWeb.WesternUnionMoneyTransfer.wuTCLink);
        clickElement(privacyPolicyLink);
        verifyLinkOnNewWindow(LocaleWeb.WesternUnionMoneyTransfer.wuPrivacyLink);
    }

    /**
     * Entering first name in Recipient's First Name field
     * @param fName
     * @throws Exception
     */
    @Override
    public void enterRecipientFirstNameOnChangeRecipientModal(String fName) throws Exception {
        Logger.logAction("Entering first name in Recipient's First Name field");
        newFirstName = fName;
        clearAndSendKeysToTextBox(firstNameInput, fName, 20, true);
    }

    /**
     * Entering last name in Recipient's Last Name field
     * @param lName
     * @throws Exception
     */
    @Override
    public void enterRecipientLastNameOnChangeRecipientModal(String lName) throws Exception {
        Logger.logAction("Entering last name in Recipient's Last Name field");
        newLastName = lName;
        clearAndSendKeysToTextBox(lastNameInput, lName, 20, true);
    }

    /**
     * Click on Terms and Conditions Checkbox on Change Recipient Name modal
     * @throws Exception
     */
    @Override
    public void clickTermsAndConditionsOnChangeRecipientModal() throws Exception {
        Logger.logAction("Clicking on Terms and Conditions Checkbox on Change Recipient Name modal");
       clickElement(termsAndConditionsCheckbx);
    }

    /**
     * Click on Update Recipient Name CTA
     * @throws Exception
     */
    @Override
    public void clickUpdateRecipientNameCTA() throws Exception {
        Logger.logAction("Clicking on Update Recipient Name");
        clickElement(updateRecipientNameBtn);
     }

    /**
     * Click on Done button on Cancel Success page
     * @throws Exception
     */
    @Override
    public void clickDoneCancelSuccess() throws Exception {
       Logger.logAction("Clicking on Done button of Cancel Money Transfer Success page");
       clickElementBy(cancelStep3DoneBtn, AutomationData.WAIT_TIME_10S);
    }

    /**
     * Verify Success message once the recipient name is changed
     * @throws Exception
     */
    @Override
    public void verifyUpdateRecipientSuccesMsg() throws Exception {
        Logger.logAction("Verifying Update Recipient snackbar success message");
        waitForAnElementPresenceToBeLocatedBy(updateRecipientSuccessSnackbar, AutomationData.WAIT_TIME_60S);
        String newRecipientFullName = String.format("%s %s", newFirstName, newLastName);
        common.verifyTextByLocatorAndExpectedText(wuHistoryFullNameValue, newRecipientFullName);
    }

    /**
     * Verify User is on Money Transfer details page
     * @throws Exception
     */
    @Override
    public void verifyUserIsOnMoneyTransferDetails() throws Exception {
        Logger.logAction("Verifying user is on Western Union Money Details page");
        waitForAnElementPresenceToBeLocatedBy(wuHistoryFullNameValue,AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(isElementExistsOnScreenBy(wuHistoryBreadcrumb, AutomationData.WAIT_TIME_60S));
    }

    /**
     * Click on Money Details Breadcrumb of money Transfer details page
     * @throws Exception
     */
    @Override
    public void clickMoneyDetailsBreadcrumb() throws Exception{
        Logger.logAction("Clicking on Money Details Breadcrumb");
        clickElementBy(wuHistoryBreadcrumb, AutomationData.WAIT_TIME_20S);
    }

    /**
     * Verify First Name Mandatory Error on Change Recipient Name Modal
     * @throws Exception
     */
    @Override
    public void verifyMandatoryFirstNameErrorBannerAndInline() throws Exception {
        Logger.logAction("Verify First Name Mandatory Error on Change Recipient Name Modal");
        ElementInLineErrors firstNameInputBox = new ElementInLineErrors(firstNameInput);
        scrollToElement(firstNameInput);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.WesternUnionMoneyTransfer.recipientFirstNameMissingErr));
        firstNameInputBox.assertInLineErrors(changeRecipientFirstNameErr, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        common.verifyErrorBannerWithScrollability(changeRecipientTopNotifyFNameMissing);
        common.verifyElementFocused(firstNameInput);
    }

    /**
     * Verify Last Name Mandatory Error on Change Recipient Name Modal
     * @throws Exception
     */
    @Override
    public void verifyMandatoryLastNameErrorBannerAndInline() throws Exception {
        Logger.logAction("Verify Last Name Mandatory Error on Change Recipient Name Modal");
        ElementInLineErrors lastNameInputBox = new ElementInLineErrors(lastNameInput);
        scrollToElement(lastNameInput);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.WesternUnionMoneyTransfer.recipientLastNameMissingErr));
        lastNameInputBox.assertInLineErrors(changeRecipientLastNameErr, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        common.verifyErrorBannerWithScrollability(changeRecipientTopNotifyLNameMissing);
        common.verifyElementFocused(lastNameInput);
    }

    /**
     * Verify First Name Special Character Error on Change Recipient Name Modal
     * @throws Exception
     */
    @Override
    public void verifySpecialCharactersLastNameErrorBannerAndInline() throws Exception {
        Logger.logAction("Verify First Name Special Character Error on Change Recipient Name Modal");
        ElementInLineErrors lastNameInputBox = new ElementInLineErrors(lastNameInput);
        scrollToElement(lastNameInput);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.WesternUnionMoneyTransfer.recipientLastNameSplCharErr));
        lastNameInputBox.assertInLineErrors(changeRecipientLastNameErr, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        common.verifyErrorBannerWithScrollability(changeRecipientTopNotifyLNameSplChar);
        common.verifyElementFocused(lastNameInput);
    }

    /**
     * Verify Last Name Special Character Error on Change Recipient Name Modal
     * @throws Exception
     */
    @Override
    public void verifySpecialCharactersFirstNameErrorBannerAndInline() throws Exception {
       Logger.logAction("Verify First Name Special Character Error on Change Recipient Name Modal");
        ElementInLineErrors firstNameInputBox = new ElementInLineErrors(firstNameInput);
        scrollToElement(firstNameInput);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.WesternUnionMoneyTransfer.recipientFirstNameSplCharErr));
        firstNameInputBox.assertInLineErrors(changeRecipientFirstNameErr, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        common.verifyErrorBannerWithScrollability(changeRecipientTopNotifyFNameSplChar);
        common.verifyElementFocused(firstNameInput);
    }

    /**
     * Verify Terms and Conditions checkbox Mandatory Error on Change Recipient Name Modal
     * @throws Exception
     */
    @Override
    public void verifyMandatoryTermsAndConditionsErrorBannerAndInline() throws Exception {
        Logger.logAction("Verify Terms and Conditions checkbox Mandatory Error on Change Recipient Name Modal");
        ElementInLineErrors termsAndConditionsCheckbox = new ElementInLineErrors(termsAndConditionsCheckbx);
        scrollToElement(termsAndConditionsCheckbx);
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.WesternUnionMoneyTransfer.termsAndConditionsCheckboxErr));
        termsAndConditionsCheckbox.assertInLineErrors(changeRecipientCheckboxErr, 1, errorTabText, AutomationData.WAIT_TIME_20S,
                String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
        common.verifyErrorBannerWithScrollability(changeRecipientTopNotifyTermsChkbxNotSelected);
    }

    /**
     * Clearing the values on Change Recipient Name Modal
     * @throws Exception
     */
    @Override
    public void clearValuesOnChangeRecipientNameModal() throws Exception {
        Logger.logAction("Clearing the existing name on the Change Recipient Name Modal");
        clearTextBox(firstNameInput, findElementBy(firstNameInput).getAttribute("value").length(), true);
        clearTextBox(lastNameInput, findElementBy(lastNameInput).getAttribute("value").length(), true);
    }

    /**
     * Enter Special Characters to First Name field
     * @throws Exception
     */
    @Override
    public void enterSpecialCharactersToFirstNameChangeRecipient() throws Exception {
        Logger.logAction("Entering special characters into First Name field");
        enterRecipientFirstNameOnChangeRecipientModal(textWithSpecialChars);
    }

    /**
     * Click on Close button on Change Recipient Name Modal
     * @throws Exception
     */
    @Override
    public void closeChangeRecipientNameModal() throws Exception {
        Logger.logComment("Clicking on Close button on Change Recipient Name Modal");
        Modal modal = new Modal(changeRecipientNameModal);
        modal.clickOnModalCloseBtn(changeRecipientModalCloseBtn, AutomationData.WAIT_TIME_10S);
    }

    /**
     * Enter Special Characters to Last Name field
     * @throws Exception
     */
    @Override
    public void enterSpecialCharactersToLastNameChangeRecipient() throws Exception {
        Logger.logAction("Entering special characters into Last Name field");
        enterRecipientLastNameOnChangeRecipientModal(textWithSpecialChars);
    }
}