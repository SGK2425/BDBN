package com.quantum.steps.ui.emt.history.moneyYouRequested;

import com.quantum.interfaces.MoneyYouRequestedInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.transactions.MoneyRequestTransactions;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import org.apache.commons.lang.StringUtils;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

public abstract class MoneyYouRequestedBase extends PageObject_Base implements MoneyYouRequestedInterface {


    public static By moneyYouRequestedTabXpath = By.xpath("//app-emt-history//li[contains(@id,'tab-2')]");
    public static final By moneyYouRequestedTableXpath = By.xpath("//app-emt-history-request//table[contains(@id,'fdc-table')]");
    public static final By moneyYouRequestedTableRowXpath = By.xpath("//app-emt-history-request//table[contains(@id,'fdc-table')]/tbody/tr");
    public static final By moneyYouRequestedPaginationSectionXpath = By.xpath("//app-emt-history-request//fdc-pagination");
    private static final By dateHeadingColumnXpath = By.xpath(String.format("//app-emt-history-request//table//th//span[contains(text(),'%s')]", LocaleWeb.ETransfer.dateLabel));
    public static final By moneyRequestedDetailsPageXpath = By.xpath("//app-requested-money-details-page//fdc-details-page");
    private static final By requestExpiresDateXpath = By.xpath("//*[@id='request-money-details-emt-expire-label']//following-sibling::*");
    private static final By recipientCardXpath = By.xpath("//app-requested-money-details-page//app-contact-card//div[contains(@class,'content')]");
    private static final By breadCrumbETransferHistoryXpath = By.xpath(String.format("//fdc-breadcrumb//span[text()='%s']//ancestor::a", LocaleWeb.EMTHistory.categoriesTitle));
    private static final By recipientCardLogoXpath = By.xpath(".//app-contact-card-logo//img");
    private static final By detailsPageTitleXpath = By.xpath("//fdc-details-page//h1[contains(@class,'fdc-heading1')]");
    private static final By detailsPageContentXpath = By.xpath("./div");
    private static final By printIconXpath = By.xpath(".//*[@icon='printer']");
    private static final By uiTransactionDetailStatus = By.xpath(".//app-emt-status/div");
    private static final By uiTransactionStatus = By.xpath("//tbody//td[4]//div[contains(@class, 'fdc-body2')]");
    private static final By sendReminderTitleXpath = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.RequestMoney.sendReminderEmailTitle));
    private static final By sendReminderBannerXpath = By.xpath("//*[@id='request-reminder-takeover-banner']");
    private static final By sendReminderBannerContentXpath = By.xpath(".//*[contains(@class,'dismiss-message')]");
    private static final By bannerSendReminderButtonXpath = By.xpath(".//*[@id='request-reminder-takeover-banner-primary-button']//button");
    private static final By errorBannerXpath = By.xpath("//fdc-notification-banner[contains(@id, 'reminder')]");
    private static final By errorBannerContentXpath = By.xpath("./div");
    private static final By successSnackBarMessage = By.xpath("//fdc-snackbar//*[contains(@class,'trigger-inOutAnimation')and (@role='alert')]");
    private static final By sendReminderButtonDetailsPageXpath = By.xpath(".//*[@id='request-money-detail-send-reminder-button']//button");
    private static final By cancelRequestButtonDetailsPageXpath = By.xpath(".//fdc-button[@id = 'request-money-detail-cancel-emt-button']//button");
    private static final By cancelMoneyRequestTakeOverXpath = By.xpath("//app-cancel-money-request//app-inline-takeover");
    private static final By cancelMoneyRequestTitleXpath = By.xpath(".//*[@id='cancel-money-request-takeover-title']");
    private static final By cancelMoneyRequestContentXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By cancelRequestTakeOverButtonXpath = By.xpath(".//*[@id='cancel-money-request-takeover-primary-button']//button");
    private static final By exitTakeOverButtonXpath = By.xpath(".//*[@id='cancel-money-request-takeover-bottom-link']//button");
    private static final By cancelRequestRecipientCardXpath = By.xpath("//app-cancel-money-request//app-contact-card//div[contains(@class,'content')]");


    @Override
    public void clickOnMoneyYouRequestedTab() throws Exception {
        waitForElementToPresentAndDisplayed(moneyYouRequestedTabXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(moneyYouRequestedTabXpath);
    }

    @Override
    public void verifyColumnsMoneyYouRequestedTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(dateHeadingColumnXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(moneyYouRequestedTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.ETransfer.dateLabel);
        columnsList.add(LocaleWeb.ETransfer.contactLabel);
        columnsList.add(LocaleWeb.ETransfer.amountLabel);
        columnsList.add(LocaleWeb.ETransfer.statusLabel);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Money You Sent Table not found", column));
        }
    }

    @Override
    public void verifyDefaultSortingForMoneyYouRequestedTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(moneyYouRequestedTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(moneyYouRequestedTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(moneyYouRequestedTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouRequestedPaginationSectionXpath);
        t.assertDefaultSorting(LocaleWeb.ETransfer.dateLabel, Table.WhatDataType.DATE, "class", Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public int searchAndVerifyDetailsOnMoneyRequested() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(moneyYouRequestedPaginationSectionXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(moneyYouRequestedTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(moneyYouRequestedTableRowXpath, AutomationData.WAIT_TIME_60S);

        // Build table component
        Table t = new Table.Builder(moneyYouRequestedTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody).withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouRequestedPaginationSectionXpath);


        // Get the transaction Object for confirmation number
        ArrayList<String> listAllConfirmationNumbers = moneyRequest.getAllConfirmationNumbersToBeCancelled();
        Assert.assertTrue(listAllConfirmationNumbers.size() == 1,
                "The method is designed to search 1 record as of now if more than 1 transaction needs to searched, this method needs to be refactored");

        // Loop through transactions from transaction object
        for (String confirmationNumber : listAllConfirmationNumbers) {
            JSONObject transaction = moneyRequest.getTransactionForConfirmationNumber(confirmationNumber);
            String expectedDate = transaction.get(moneyRequest.getMoneyRequestDateKey()).toString();
            String expectedAmount = transaction.get(moneyRequest.getAmountKey()).toString().replace("$", "");
            expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));

            ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
            valueToSearch.put(LocaleWeb.ETransfer.dateLabel, expectedDate);
            valueToSearch.put(LocaleWeb.ETransfer.contactLabel, transaction.get(moneyRequest.getContactNameKey()).toString());
            valueToSearch.put(LocaleWeb.ETransfer.amountLabel, expectedAmount);
            Logger.logComment(String.format("Searching for Money Requested Table with following parameters: '%s'", valueToSearch));

            // Get Rows that match values of transactions we are interested in
            List<Integer> rowNumbersToClick = t.searchTableGetAllRowNumbers(valueToSearch);
            Assert.assertTrue(rowNumbersToClick.size() > 0, String.format("No rows matching the record found '%s'", valueToSearch));

            // Loop through each matched row to identify exact transaction. Confirmation Number is unique for each transaction, so we can match based on confirmation number.
            for (Integer rowNumber : rowNumbersToClick) {
                Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumber);

                WebElement rowContactToClick = expectedHdrWebElemMap.get(LocaleWeb.ETransfer.contactLabel.toLowerCase());
                WebElement rowTransactionStatus = expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase());
                String transactionStatus = rowTransactionStatus.findElement(uiTransactionStatus).getAttribute("innerText").trim();

                // Select each matched transaction and get its confirmation number from details screen.
                boolean matchingConfirmationNumber = emtHistory.clickOnContactAndCheckConfirmationNumberOnDetails(rowContactToClick, confirmationNumber, moneyRequestedDetailsPageXpath);
                if (matchingConfirmationNumber) {
                    //Verify Details Page
                    verifyMoneyRequestDetailsInMoneyRequestedHistory(confirmationNumber, transactionStatus);
                    Logger.logComment(String.format("'%s' confirmation number found on Money Requested", confirmationNumber));
                    return rowNumber;
                } else {
                    //Back from the details page in case transaction is not matching confirmation number
                    clickOnETransferHistoryBreadCrumbLink();
                }
            }
            Assert.fail(String.format("Searched Record '%s' with confirmation Number '%s' not found on UI", valueToSearch, confirmationNumber));
        }
        return -1;
    }


    @Override
    public void clickOnETransferHistoryBreadCrumbLink() throws Exception {
        scrollToElement(detailsPageTitleXpath);
        waitForElementToPresentAndDisplayed(breadCrumbETransferHistoryXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(breadCrumbETransferHistoryXpath).click();
    }

    @Override
    public void clickOnSendReminderOnMoneyRequestedTable() throws Exception {
        int rowNumberToClick = moneyYouRequested.searchAndVerifyDetailsOnMoneyRequested();
        clickOnETransferHistoryBreadCrumbLink();
        waitForAnElementPresenceToBeLocatedBy(moneyYouRequestedTableXpath, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(rowNumberToClick >= 0, "Searched record not found on the table");
        Logger.logComment(String.format("Row Num to click: '%s'", rowNumberToClick));
        Table t = new Table.Builder(moneyYouRequestedTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody).withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouRequestedPaginationSectionXpath);
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        String transactionStatus = expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase()).findElement(uiTransactionStatus).getAttribute("innerText").trim();
        if (!transactionStatus.equalsIgnoreCase(LocaleWeb.ETransfer.cancelled)) {
            expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase()).findElement(By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.RequestMoney.sendReminderLabel))).click();
        }
    }

    @Override
    public void clickOnCancelOnMoneyRequestedTable() throws Exception {
        int rowNumberToClick = moneyYouRequested.searchAndVerifyDetailsOnMoneyRequested();
        clickOnETransferHistoryBreadCrumbLink();
        waitForAnElementPresenceToBeLocatedBy(moneyYouRequestedTableXpath, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(rowNumberToClick >= 0, "Searched record not found on the table");
        Logger.logComment(String.format("Row Num to click: '%s'", rowNumberToClick));
        Table t = new Table.Builder(moneyYouRequestedTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody).withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(moneyYouRequestedPaginationSectionXpath);
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        String transactionStatus = expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase()).findElement(uiTransactionStatus).getAttribute("innerText").trim();
        if (!transactionStatus.equalsIgnoreCase(LocaleWeb.ETransfer.cancelled)) {
            expectedHdrWebElemMap.get(LocaleWeb.ETransfer.statusLabel.toLowerCase()).findElement(By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.RequestMoney.cancelLabel))).click();
        }
    }

    @Override
    public void clickOnSendReminderDetailsPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(new ByChained(moneyRequestedDetailsPageXpath, sendReminderButtonDetailsPageXpath), AutomationData.WAIT_TIME_60S);
        findElementBy(new ByChained(moneyRequestedDetailsPageXpath, sendReminderButtonDetailsPageXpath)).click();
    }

    @Override
    public void clickOnCancelDetailsPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(new ByChained(moneyRequestedDetailsPageXpath, cancelRequestButtonDetailsPageXpath), AutomationData.WAIT_TIME_60S);
        findElementBy(new ByChained(moneyRequestedDetailsPageXpath, cancelRequestButtonDetailsPageXpath)).click();
    }

    @Override
    public void clickSendReminderOnBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(sendReminderBannerXpath, sendReminderTitleXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(sendReminderBannerXpath, bannerSendReminderButtonXpath), AutomationData.WAIT_TIME_60S);
        String bannerContent = findElementBy(new ByChained(sendReminderBannerXpath, sendReminderBannerContentXpath)).getAttribute("innerText");
        Logger.logComment(String.format("Verifying Txt '%s'", LocaleWeb.RequestMoney.sendReminderTxt));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.RequestMoney.sendReminderTxt),
                String.format("Expected txt '%s' not seen on the banner content '%s'", LocaleWeb.RequestMoney.sendReminderTxt, bannerContent));
        Logger.logComment(String.format("Verifying Txt '%s'", LocaleWeb.RequestMoney.sendReminderTxt1));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.RequestMoney.sendReminderTxt1),
                String.format("Expected txt '%s' not seen on the banner content '%s'", LocaleWeb.RequestMoney.sendReminderTxt1, bannerContent));
        Logger.logComment(String.format("Verifying Txt '%s'", LocaleWeb.RequestMoney.sendReminderTxt2));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.RequestMoney.sendReminderTxt2),
                String.format("Expected txt '%s' not seen on the banner content '%s'", LocaleWeb.RequestMoney.sendReminderTxt2, bannerContent));
        findElementBy(new ByChained(sendReminderBannerXpath, bannerSendReminderButtonXpath)).click();
    }

    @Override
    public void verifyRequestMoneySendReminderSnackbar() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(successSnackBarMessage, AutomationData.WAIT_TIME_20S);
        waitForElementToDisappearBy(successSnackBarMessage, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyRequestMoneySendReminderError() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(errorBannerXpath, AutomationData.WAIT_TIME_60S);
        String bannerContent = findElementBy(new ByChained(errorBannerXpath, errorBannerContentXpath)).getAttribute("innerText");
        Logger.logComment(String.format("Verifying the Error Message '%s'", LocaleWeb.RequestMoney.reminderMaxedErrorCode));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.RequestMoney.reminderMaxedErrorCode),
                String.format("'%s' Expected Error code not seen in actual '%s'", LocaleWeb.RequestMoney.reminderMaxedErrorCode, bannerContent));
        Logger.logComment(String.format("Verifying the Error Message '%s'", LocaleWeb.RequestMoney.reminderMaxedTxt));
        Assert.assertTrue(bannerContent.contains(LocaleWeb.RequestMoney.reminderMaxedTxt),
                String.format("'%s' Expected Error code not seen in actual '%s'", LocaleWeb.RequestMoney.reminderMaxedTxt, bannerContent));
    }




    /**
     * To verify contact card on the details page
     *
     * @param contactCard  - By Object contact card
     * @param contactName  - contact name
     * @param contactEmail - contact email
     * @throws Exception
     */
    @Override
    public void verifyContactCard(By contactCard, String contactName, String contactEmail) throws Exception {
        Logger.logComment("Verifying the contact card for contact : " + contactName);
        WebElement recipientCard = findElementBy(contactCard);
        scrollToElement(recipientCard);
        String digitImageSrc = "-1.svg";
        Boolean isDigitFlag;
        String imageSrcName;
        String recipientCardContent = recipientCard.getAttribute("innerText").trim();
        Logger.logComment(String.format("Verifying contact card content: '%s'", recipientCardContent));
        WebElement logo = recipientCard.findElement(recipientCardLogoXpath);
        Assert.assertTrue(logo.isDisplayed(), String.format("Recipient Logo '%s' is expected " + "but not displayed", recipientCardLogoXpath));
        String logoSrc = logo.getAttribute("src");
        Logger.logComment(String.format("Verifying for '%s' recipient Name", contactName));
        Assert.assertTrue(recipientCardContent.contains(contactName), String.format("'%s'Contact Name in Review screen does NOT match with Request money form '%s'", contactName, recipientCardContent));
        Assert.assertTrue(recipientCardContent.contains(contactEmail), String.format("'%s'Contact Email in Review screen does NOT match with Request money form '%s'", contactEmail, recipientCardContent));
        isDigitFlag = Character.isDigit(contactName.charAt(0));
        if (isDigitFlag) imageSrcName = digitImageSrc;
        else imageSrcName = StringUtils.capitalize(contactName).charAt(0) + ".svg";
        Logger.logComment(String.format("Validating Img Src: '%s'", imageSrcName));
        Assert.assertTrue(logoSrc.contains(imageSrcName), String.format("'%s' image src not as expected '%s'", logoSrc, imageSrcName));
    }

    @Override
    public void verifyCancelMoneyRequestTakeOver() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(cancelMoneyRequestTakeOverXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelMoneyRequestTakeOverXpath, cancelMoneyRequestTitleXpath), AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelMoneyRequestTakeOverXpath, cancelRequestTakeOverButtonXpath), AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(new ByChained(cancelMoneyRequestTakeOverXpath, exitTakeOverButtonXpath), AutomationData.WAIT_TIME_20S);
        common.verifyPageTitle(LocaleWeb.RequestMoney.cancelRequestPageTitle);
        ArrayList<String> labelsToCheckList = new ArrayList<>();
        String pageTitle = findElementBy(new ByChained(cancelMoneyRequestTakeOverXpath, cancelMoneyRequestTitleXpath)).getAttribute("innerText");
        Assert.assertEquals(pageTitle, LocaleWeb.RequestMoney.cancelRequest, String.format("'%s' expected title not matching actual '%s'", LocaleWeb.RequestMoney.cancelRequest, pageTitle));
        String pageContent = findElementBy(new ByChained(cancelMoneyRequestTakeOverXpath, cancelMoneyRequestContentXpath)).getAttribute("innerText");
        ArrayList<String> listAllConfirmationNumbers = moneyRequest.getAllConfirmationNumbersToBeCancelled();
        for (String confirmationNumber : listAllConfirmationNumbers) {
            // Get the transaction Object for confirmation number
            JSONObject transaction = moneyRequest.getTransactionForConfirmationNumber(confirmationNumber);
            // Check elements on screen match with transaction details
            labelsToCheckList.add(LocaleWeb.ETransfer.contactLabel);
            labelsToCheckList.add(LocaleWeb.RequestMoney.requestSentLabel);
            labelsToCheckList.add(LocaleWeb.RequestMoney.youAreCancellingLabel);
            verifyContactCard(cancelRequestRecipientCardXpath, transaction.get(moneyRequest.getContactNameKey()).toString(), transaction.get(moneyRequest.getContactEmailKey()).toString());
            String expectedAmount = transaction.get(moneyRequest.getAmountKey()).toString().replace("$", "");
            expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
            labelsToCheckList.add(expectedAmount);
            labelsToCheckList.add(transaction.get(moneyRequest.getMoneyRequestDateKey()).toString());
            labelsToCheckList.add(String.format(LocaleWeb.RequestMoney.cancellingTxt, transaction.get(moneyRequest.getContactNameKey()).toString()));
            labelsToCheckList.forEach(label -> {
                Logger.logComment(String.format("Verifying the label '%s' in content", label));
                Assert.assertTrue(pageContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, pageContent));
            });
        }
    }

    @Override
    public void clickExitOnCancelMoneyRequestTakeOver() throws Exception {
        common.scrollAndClickElement(new ByChained(cancelMoneyRequestTakeOverXpath, exitTakeOverButtonXpath));
    }

    @Override
    public void clickOnCancelRequestOnTakeOver() throws Exception {
        common.scrollAndClickElement(new ByChained(cancelMoneyRequestTakeOverXpath, cancelRequestTakeOverButtonXpath));
        ArrayList<String> listAllConfirmationNumbers = moneyRequest.getAllConfirmationNumbersToBeCancelled();
        for (String confirmationNumber : listAllConfirmationNumbers) {
            moneyRequest.updateStatusOfTransaction(confirmationNumber, MoneyRequestTransactions.transactionStatus.CANCELLED.toString());
        }
    }

    /**
     * To check and compare Money Request sent details match with History details screen.
     *
     * @param emtConfirmationNumber - Confirmation Number of transaction
     * @param expectedStatus        - status of the Money Request
     * @throws Exception - Exception
     */
    private void verifyMoneyRequestDetailsInMoneyRequestedHistory(String emtConfirmationNumber, String expectedStatus) throws Exception {
        Logger.logAction(String.format("Verifying EMT History details for Money Request with confirmation number: %s", emtConfirmationNumber));
        waitForAnElementPresenceToBeLocatedBy(moneyRequestedDetailsPageXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(moneyRequestedDetailsPageXpath, cancelRequestButtonDetailsPageXpath), AutomationData.WAIT_TIME_60S);
        ArrayList<String> labelsToCheckList = new ArrayList<>();
        if (expectedStatus.equalsIgnoreCase(LocaleWeb.ETransfer.inProgress)) {
            waitForElementToPresentAndDisplayed(new ByChained(moneyRequestedDetailsPageXpath, sendReminderButtonDetailsPageXpath), AutomationData.WAIT_TIME_60S);
            labelsToCheckList.add(LocaleWeb.EMTHistory.requestExpiresTxt);
            labelsToCheckList.add(LocaleWeb.EMTHistory.moneyRequestedDetail);
            String expiredDate = findElementBy(requestExpiresDateXpath).getAttribute("innerText");
            Pattern pattern = Pattern.compile("^\\D{3} \\d{2}, \\d{4}");
            if (LocaleWeb.isFrench()) {
                pattern = Pattern.compile("^\\d{2} \\D{3} \\d{4}");
            }
            Logger.logComment(String.format("Verifying Expire Date '%s' format", pattern));
            boolean stringContainsFnd = pattern.matcher(expiredDate).find();
            Assert.assertTrue(stringContainsFnd, String.format("Expired Date txt '%s' not found in actual text '%s'", pattern, expiredDate));
        }
        String pageTitle = findElementBy(detailsPageTitleXpath).getAttribute("innerText");
        Assert.assertEquals(pageTitle, LocaleWeb.EMTHistory.eTransferDetailsTitle, String.format("'%s' expected title not matching actual '%s'", LocaleWeb.EMTHistory.eTransferDetailsTitle, pageTitle));
        waitForAnElementPresenceToBeLocatedBy(new ByChained(moneyRequestedDetailsPageXpath, printIconXpath), AutomationData.WAIT_TIME_60S);
        String pageContent = findElementBy(new ByChained(moneyRequestedDetailsPageXpath, detailsPageContentXpath)).getAttribute("innerText");
        // Get the transaction Object for confirmation number
        JSONObject transaction = moneyRequest.getTransactionForConfirmationNumber(emtConfirmationNumber);
        // Check elements on screen match with transaction details
        labelsToCheckList.add(LocaleWeb.EMTHistory.dateHeader);
        labelsToCheckList.add(LocaleWeb.EMTHistory.fromHeader);
        labelsToCheckList.add(LocaleWeb.EMTHistory.statusLabel);
        labelsToCheckList.add(LocaleWeb.EMTHistory.referenceNumberTxt);
        labelsToCheckList.add(LocaleWeb.EMTHistory.typeLabel);
        labelsToCheckList.add(LocaleWeb.EMTHistory.youRequestedTxt);
        labelsToCheckList.add(LocaleWeb.EMTHistory.moneyRequestedTypeText);
        labelsToCheckList.add(expectedStatus);

        labelsToCheckList.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(pageContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, pageContent));
        });
        //Contact Card Verification
        verifyContactCard(recipientCardXpath, transaction.get(moneyRequest.getContactNameKey()).toString(), transaction.get(moneyRequest.getContactEmailKey()).toString());
        String expectedAmount = transaction.get(moneyRequest.getAmountKey()).toString().replace("$", "");
        expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
        String expectedDate = transaction.get(moneyRequest.getMoneyRequestDateKey()).toString();
        ArrayList<String> expectedValuesToCheckList = new ArrayList<>();
        expectedValuesToCheckList.add(expectedAmount);
        expectedValuesToCheckList.add(emtConfirmationNumber);
        expectedValuesToCheckList.add(expectedDate);
        expectedValuesToCheckList.forEach(label -> {
            Logger.logComment(String.format("Verifying the value '%s' in content", label));
            Assert.assertTrue(pageContent.contains(label), String.format("'%s' expected value not seen in actual content '%s'", label, pageContent));
        });
    }

}
