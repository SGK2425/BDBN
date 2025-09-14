package com.quantum.steps.ui.emt.autoDeposit.list;

import com.quantum.interfaces.AutoDepositListInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.emt.BOS_getEMTAutoDepositRegistrationList;
import com.quantum.steps.transactions.AutoDepositRegistration;
import com.quantum.steps.ui.emt.landingPage.ETransferWeb;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class AutoDepositListBase extends PageObject_Base implements AutoDepositListInterface {

    public static final By manageAutoDepositTableXpath = By.xpath("//app-emt-manage-autodeposit//table[contains(@id,'fdc-table')]");
    public static final By manageAutoDepositTableRowXpath = By.xpath("//app-emt-manage-autodeposit//table[contains(@id,'fdc-table')]/tbody/tr");
    public static final By manageAutoDepositPaginationSectionXpath = By.xpath("//app-emt-manage-autodeposit//fdc-pagination");
    public static final By manageAutoDepositPaginationDivXpath = By.xpath("//app-emt-manage-autodeposit//fdc-pagination/div");
    private static final By emailAddressHeadingColumnXpath = By.xpath(String.format("//app-emt-manage-autodeposit//table//th//span[contains(text(),'%s')]", LocaleWeb.AutoDeposit.emailAddressHdrLabel));
    private static final By autoDepositDetailsPageContentXpath = By.xpath("//app-manage-autodeposit-details-page//div[@class='content']");
    private static final By autoDepositDetailsPageTitleXpath = By.xpath("//app-manage-autodeposit-details-page//*[contains(@class,'fdc-heading1')]");
    private static final By manageAutoDepositBreadCrumbXpath = By.xpath("//app-manage-autodeposit-details-page//fdc-breadcrumb//a");
    private static final By editButtonXpath = By.xpath("//fdc-button[@id='autodeposit-detail-edit-button']//button");
    private static final By deleteButtonXpath = By.xpath("//fdc-button[@id='autodeposit-detail-delete-button']//button");
    private static final By editFDCButtonXpath = By.xpath("//fdc-button[@id='autodeposit-detail-edit-button']");
    private static final By deleteFDCButtonXpath = By.xpath("//fdc-button[@id='autodeposit-detail-delete-button']");
    private static final By addEmailButton = By.xpath("//fdc-button[@id='manage-autodeposit-add-email']//button");
    private static final By deleteAutoDepositBannerXpath = By.xpath("//fdc-overlay-banner[contains(@id, 'autodeposit-delete-registration-takeover-banner')]");
    private static final By bannerDeleteButtonXpath = By.xpath(".//*[@id='autodeposit-delete-registration-takeover-banner-primary-button']//button");
    private static final By bannerKeepButtonXpath = By.xpath(".//*[@id='autodeposit-delete-registration-takeover-banner-secondary-button']//button");
    private static final By bannerTitleXpath = By.xpath(".//*[@id='autodeposit-delete-registration-takeover-banner-banner-header']");
    private static final By emptyStateImageXpath = By.xpath("//app-emt-manage-autodeposit//img[@id='register-emt-image' and @class='plant']");
    private static final By emptyStateImageXpath1 = By.xpath("//app-emt-manage-autodeposit//img[contains(@src, 'wallet.svg')]");
    private static final By openAccountButtonXpath = By.xpath(String.format("//app-emt-manage-autodeposit//*[contains(@id,'bank-account-link-button-style')]//*[contains(text(),'%s')]//ancestor::button", LocaleWeb.AutoDeposit.openNewAccountLabel));
    private static final By emptyStateTitleXpath = By.xpath("//app-emt-manage-autodeposit//*[contains(@class,'fdc-heading2')]");
    private static final By emptyStateBodyXpath = By.xpath("//app-emt-manage-autodeposit//*[contains(@class,'body')]");
    private static final By noAccountErrBannerXpath = By.xpath("//*[@id='autodeposit-err-banner']");
    private static final By noAccountErrBannerContentXpath = By.xpath(".//*[@class='bmo-container']");
    private static final By openANewAccountLinkXpath = By.xpath(String.format(".//a//*[contains(text(),'%s')]", LocaleWeb.AutoDeposit.openAnAccountLabel));
    private static final By errorIconXpath = By.xpath(".//*[@class='icon notification-icon medium error-red']");
    private static final By autoDepositErrBannerXpath = By.xpath("//*[@id='autodeposit-inline-err']/div");
    private static final By autoDepositRedIconXpath = By.xpath(".//*[contains(@class,'error-red')]");
    private static final By emptyStateTitleXpath1 = By.xpath(String.format("//app-emt-manage-autodeposit//span[contains(text(), '%s')]", LocaleWeb.AutoDeposit.emptyStateTitleText));
    private static final By emptyStateInfoXpath = By.xpath("//app-emt-manage-autodeposit//p[contains(@class, 'fdc-body1')]");


    @Override
    public void waitForManageAutoDepositListScreen() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(AutoDepositListWeb.manageAutoDepositTableXpath, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.ETransfer.autoDepositTxt);
    }

    @Override
    public void verifyEmptyAutoDepositList() throws Exception {
        common.checkImageElementOnScreen(emptyStateImageXpath1);
        Assert.assertTrue(isElementExistsOnScreenBy(emptyStateTitleXpath1), "Empty screen title incorrect or not found");
        verifyInnerText(emptyStateInfoXpath, LocaleWeb.AutoDeposit.emptyStateInfoText);
    }

    @Override
    public void verifyEmptyADRegistrationScreenAndInteraction() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void selectRegisterADButton() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void selectPlusButtonToRegister() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void selectPlusButtonAndTriggerMaxRegistrationsError() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public boolean isAutoDepositRegistrationListEmpty() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyPendingAutoDepositRegistrationAvailableInList() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void deleteAllAutoDepositRegistration() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public List<WebElement> getAllAutoDepositRegistrations() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyColumnsManageAutoDepositTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(emailAddressHeadingColumnXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(manageAutoDepositPaginationDivXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(manageAutoDepositTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(manageAutoDepositPaginationSectionXpath);
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.AutoDeposit.emailAddressHdrLabel);
        columnsList.add(LocaleWeb.AutoDeposit.accountHdrLabel);
        columnsList.add(LocaleWeb.AutoDeposit.statusHdrLabel);
        columnsList.add(LocaleWeb.AutoDeposit.manageColHdr);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Manage Contacts Table not found", column));
        }
    }

    @Override
    public void verifyDefaultSortingForManageAutoDepositTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageAutoDepositTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(manageAutoDepositTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(manageAutoDepositTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(manageAutoDepositPaginationSectionXpath);
        t.assertDefaultSorting(LocaleWeb.AutoDeposit.emailAddressHdrLabel, Table.WhatDataType.STRING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void searchAndVerifyAllAutoDepositDetails() throws Exception {
        BOS_getEMTAutoDepositRegistrationList.bosGetEMTAutoDepositRegistrationList();
        List<Map> autoDepositRegistrationList = BOS_getEMTAutoDepositRegistrationList.getAutoDepositRegistrationList();
        for (Map autoDepositRegistration : autoDepositRegistrationList) {
            searchAndVerifyAutoDepositDetails(autoDepositRegistration);
            clickOnManageADBreadCrumb();
        }
    }

    @Override
    public void searchAndVerifyAutoDepositDetails(Map autoDepositRegistration) throws Exception {
        String autoDepositTypeValue = (String) autoDepositRegistration.get(BOS_Base.Key.autoDepositTypeValue);
        String accountName = (String) autoDepositRegistration.get(BOS_Base.Key.accountName);
        String accountNumber = (String) autoDepositRegistration.get(BOS_Base.Key.accountNumber);
        String autoDepositStatus = (String) autoDepositRegistration.get(BOS_Base.Key.autoDepositStatus);
        String status = ETransferWeb.mapOfAutoDepositStatus.get(autoDepositStatus);
        searchAutoDepositRowDataAndClickOnDetails(autoDepositTypeValue, accountName, accountNumber, status);
        verifyAutoDepositDetails(autoDepositTypeValue, accountName, accountNumber, status);
    }

    @Override
    public void searchRegisteredAutoDepositClickOnDetails() throws Exception {
        Map<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.AutoDeposit.statusHdrLabel, LocaleWeb.AutoDeposit.registeredLabel);
        int rowNumberToClick = searchADOnAutoDepositTable(valueToSearch);
        Assert.assertTrue(rowNumberToClick > 0, "Registered record not found in the table");
        Table t = new Table.Builder(manageAutoDepositTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(manageAutoDepositPaginationSectionXpath);
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        autoDeposits.setEmail(expectedHdrWebElemMap.get(LocaleWeb.AutoDeposit.emailAddressHdrLabel.toLowerCase()).getAttribute("innerText").trim());
        autoDeposits.setAccount(expectedHdrWebElemMap.get(LocaleWeb.AutoDeposit.accountHdrLabel.toLowerCase()).getAttribute("innerText").trim());
        //Object status check is based on ENUM
        autoDeposits.setStatus(AutoDepositRegistration.autoDepositStatusEnum.REGISTERED.toString());
        String status = expectedHdrWebElemMap.get(LocaleWeb.AutoDeposit.statusHdrLabel.toLowerCase()).getAttribute("innerText").trim();
        clickOnDetails(rowNumberToClick);
        String[] account = autoDeposits.getAccount().split(" ");
        verifyAutoDepositDetails(autoDeposits.getEmail(), account[0], account[1], status);
    }

    @Override
    public void searchAutoDepositRowDataAndClickOnDetails(String email, String accountName, String accountNumber, String status) throws Exception {
        Map<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.AutoDeposit.emailAddressHdrLabel, email);
        accountNumber = accountNumber.replaceAll("[^0-9]", "");
        valueToSearch.put(LocaleWeb.AutoDeposit.accountHdrLabel, String.format("%s %s", accountName, accountNumber));
        valueToSearch.put(LocaleWeb.AutoDeposit.statusHdrLabel, status);
        int rowNumberToClick = searchADOnAutoDepositTable(valueToSearch);
        Assert.assertTrue(rowNumberToClick > 0, "Search record not found in the table");
        Logger.logComment(String.format("'%s' searched value found, clicking on Details", valueToSearch));
        clickOnDetails(rowNumberToClick);
    }


    @Override
    public void verifyAutoDepositDetails(String email, String accountName, String accountNumber, String status) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(autoDepositDetailsPageTitleXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(autoDepositDetailsPageContentXpath, AutomationData.WAIT_TIME_30S);
        common.verifyPageTitle(LocaleWeb.AutoDeposit.autoDepositDetailsPageTitle);
        String autoDepositDetailsTitle = findElementBy(autoDepositDetailsPageTitleXpath).getAttribute("innerText");
        String formContent = findElementBy(autoDepositDetailsPageContentXpath).getAttribute("innerText");
        Assert.assertEquals(autoDepositDetailsTitle, LocaleWeb.AutoDeposit.autoDepositDetailsTitle,
                String.format("'%s' expected Title not as actual title '%s'", LocaleWeb.AutoDeposit.autoDepositDetailsTitle, autoDepositDetailsTitle));
        ArrayList<String> autoDepositDetails = new ArrayList<>();
        autoDepositDetails.add(LocaleWeb.AutoDeposit.emailAddressHdrLabel);
        autoDepositDetails.add(LocaleWeb.AutoDeposit.statusHdrLabel);
        autoDepositDetails.add(LocaleWeb.AutoDeposit.accountNumberHdr);
        autoDepositDetails.add(email);
        autoDepositDetails.add(accountName);
        autoDepositDetails.add(accountNumber);
        autoDepositDetails.add(status);
        autoDepositDetails.forEach(label -> {
            Logger.logComment(String.format("Verifying the value '%s' in content", label));
            Assert.assertTrue(formContent.contains(label),
                    String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        if (status.equalsIgnoreCase(LocaleWeb.ETransfer.registered)) {
            waitForElementToPresentAndDisplayed(editButtonXpath, AutomationData.WAIT_TIME_60S);
            Assert.assertEquals(findElementBy(editFDCButtonXpath).getAttribute("icon"), "edit", String.format("'%s' expected icon not as actual icon '%s'", "edit", findElementBy(editFDCButtonXpath).getAttribute("icon")));
        }
        waitForElementToPresentAndDisplayed(deleteButtonXpath, AutomationData.WAIT_TIME_60S);
        Assert.assertEquals(findElementBy(deleteFDCButtonXpath).getAttribute("icon"), "trash", String.format("'%s' expected icon not as actual icon '%s'", "trash", findElementBy(deleteFDCButtonXpath).getAttribute("icon")));
    }

    @Override
    public void clickOnAddEmailButton() throws Exception {
        waitForElementToPresentAndDisplayed(addEmailButton, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(addEmailButton);
    }

    @Override
    public void verifyPendingADForSessionOnAutoDepositList() throws Exception {
        for (int i = 0; i < autoDeposits.getCountOfPendingAutoDepositItems(); i++) {
            JSONObject adItem = autoDeposits.getPendingAutoDepositItem(i);
            String email = (String) adItem.get(autoDeposits.getEmailKey());
            String[] adAccountName = ((String) adItem.get(autoDeposits.getAccountKey())).split(" ");
            String accountName = adAccountName[0];
            String accountNumber = adAccountName[1];
            String status = LocaleWeb.AutoDeposit.pendingLabel;
            searchAutoDepositRowDataAndClickOnDetails(email, accountName, accountNumber, status);
            verifyAutoDepositDetails(email, accountName, accountNumber, status);
        }
    }

    @Override
    public void verifyEditedADForSessionOnAutoDepositList() throws Exception {
        for (int i = 0; i < autoDeposits.getCountOfRegisteredAutoDepositItems(); i++) {
            JSONObject adItem = autoDeposits.getRegisteredAutoDepositItem(i);
            String email = (String) adItem.get(autoDeposits.getEmailKey());
            String[] adAccountName = ((String) adItem.get(autoDeposits.getAccountKey())).split(" ");
            String accountName = adAccountName[0];
            String accountNumber = adAccountName[1];
            String status = LocaleWeb.AutoDeposit.registeredLabel;
            Logger.logComment(String.format("Verifying edited '%s','%s','%s','%s' Auto Deposit seen on Landing Page", email, accountName, accountNumber, status));
            searchAutoDepositRowDataAndClickOnDetails(email, accountName, accountNumber, status);
            Logger.logComment(String.format("Verifying edited values '%s','%s','%s','%s' seen on details page", email, accountName, accountNumber, status));
            verifyAutoDepositDetails(email, accountName, accountNumber, status);
        }
    }

    @Override
    public void clickOnDeleteButton() throws Exception {
        waitForElementToPresentAndDisplayed(deleteButtonXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(deleteButtonXpath);
    }

    @Override
    public void clickOnEDITButton() throws Exception {
        waitForElementToPresentAndDisplayed(editButtonXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(editButtonXpath);
    }

    @Override
    public void verifyAutoDepositDeleteBanner() throws Exception {
        waitForElementToPresentAndDisplayed(deleteAutoDepositBannerXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(deleteAutoDepositBannerXpath, bannerDeleteButtonXpath), AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(new ByChained(deleteAutoDepositBannerXpath, bannerKeepButtonXpath), AutomationData.WAIT_TIME_60S);
        String actualTitle = findElementBy(new ByChained(deleteAutoDepositBannerXpath, bannerTitleXpath)).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s'", LocaleWeb.AutoDeposit.deleteBannerTitle));
        Assert.assertEquals(actualTitle, LocaleWeb.AutoDeposit.deleteBannerTitle,
                String.format("'%s' Expected title is not matching actual '%s'", LocaleWeb.AutoDeposit.deleteBannerTitle, actualTitle));
        String bannerTxt = findElementBy(deleteAutoDepositBannerXpath).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s'", LocaleWeb.AutoDeposit.deleteBannerTxt));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.AutoDeposit.deleteBannerTxt),
                String.format("'%s' Expected text is not seen in actual '%s'", LocaleWeb.AutoDeposit.deleteBannerTxt, bannerTxt));
    }

    @Override
    public void clickOnDeleteButtonOnBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(deleteAutoDepositBannerXpath, bannerDeleteButtonXpath), AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(deleteAutoDepositBannerXpath, bannerDeleteButtonXpath));
    }

    @Override
    public void clickOnKeepButtonOnBanner() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(deleteAutoDepositBannerXpath, bannerKeepButtonXpath), AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(deleteAutoDepositBannerXpath, bannerKeepButtonXpath));
    }

    @Override
    public void verifyDeletedADNotSeenOnAutoDepositList() throws Exception {
        for (int i = 0; i < autoDeposits.getCountOfPendingAutoDepositItems(); i++) {
            JSONObject adItem = autoDeposits.getPendingAutoDepositItem(i);
            String email = (String) adItem.get(autoDeposits.getEmailKey());
            String[] adAccountName = ((String) adItem.get(autoDeposits.getAccountKey())).split(" ");
            String accountName = adAccountName[0];
            String accountNumber = adAccountName[1];
            String status = LocaleWeb.AutoDeposit.pendingLabel;
            Map<String, String> valueToSearch = new ConcurrentHashMap<>();
            valueToSearch.put(LocaleWeb.AutoDeposit.emailAddressHdrLabel, email);
            accountNumber = accountNumber.replaceAll("[^0-9]", "");
            valueToSearch.put(LocaleWeb.AutoDeposit.accountHdrLabel, String.format("%s %s", accountName, accountNumber));
            valueToSearch.put(LocaleWeb.AutoDeposit.statusHdrLabel, status);
            Logger.logComment(String.format("Verifying '%s','%s','%s','%s' Deleted Record not seen on the Table list", email, accountName, accountNumber, status));
            int row = searchADOnAutoDepositTable(valueToSearch);
            Assert.assertEquals(row, 0, String.format("'%s','%s','%s','%s' Deleted Record seen on the Table list at row number '%s'", email, accountName, accountNumber, status, row));
        }
    }

    @Override
    public void clickOnManageADBreadCrumb() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(autoDepositDetailsPageTitleXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(autoDepositDetailsPageContentXpath, AutomationData.WAIT_TIME_30S);
        waitForAnElementPresenceToBeLocatedBy(manageAutoDepositBreadCrumbXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(manageAutoDepositBreadCrumbXpath).click();
    }

    @Override
    public void verifyNoAccountEmptyStateAutoDepositTable() throws Exception {
        waitForElementToPresentAndDisplayed(emptyStateImageXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(openAccountButtonXpath, AutomationData.WAIT_TIME_60S);
        String actualEmptyTitle = findElementBy(emptyStateTitleXpath).getAttribute("innerText").trim();
        String actualEmptyBody = findElementBy(emptyStateBodyXpath).getAttribute("innerText").trim();
        Assert.assertEquals(actualEmptyTitle, LocaleWeb.AutoDeposit.letsGetYouStarted,
                String.format("'%s' Expected and Actual Title '%s' don't match", LocaleWeb.AutoDeposit.letsGetYouStarted, actualEmptyTitle));
        Assert.assertEquals(actualEmptyBody, LocaleWeb.AutoDeposit.youllNeedBMOAccount,
                String.format("'%s' Expected and Actual Body '%s' don't match", LocaleWeb.AutoDeposit.youllNeedBMOAccount, actualEmptyBody));
    }

    @Override
    public void verifyNoAccountToCreditErrorBannerOnManageAD() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(noAccountErrBannerXpath, openANewAccountLinkXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(noAccountErrBannerXpath, errorIconXpath), AutomationData.WAIT_TIME_60S);
        String actualContent = findElementBy(new ByChained(noAccountErrBannerXpath, noAccountErrBannerContentXpath)).getAttribute("innerText");
        Logger.logComment(String.format("Verifying '%s' content", LocaleWeb.AutoDeposit.noAccountForAutoDeposit));
        Assert.assertTrue(actualContent.contains(LocaleWeb.AutoDeposit.noAccountForAutoDeposit),
                String.format("'%s' Expected Text not seen on the actual Banner content '%s'", LocaleWeb.AutoDeposit.noAccountForAutoDeposit, actualContent));
        Logger.logComment(String.format("Verifying '%s' content", LocaleWeb.AutoDeposit.weCanHelp));
        Assert.assertTrue(actualContent.contains(LocaleWeb.AutoDeposit.weCanHelp),
                String.format("'%s' Expected Text not seen on the actual Banner content '%s'", LocaleWeb.AutoDeposit.weCanHelp, actualContent));
    }

    /**
     * Private method to search record on Auto Deposit List and return row number
     *
     * @param valueToSearch - Map of values to search
     */
    private int searchADOnAutoDepositTable(Map valueToSearch) throws Exception {
        try {
            waitForAnElementPresenceToBeLocatedBy(manageAutoDepositTableRowXpath, AutomationData.WAIT_TIME_10S);
        } catch (Exception e) {
            Logger.logComment("!!!!Auto Deposit table may be empty after deleting last record");
            return 0;
        }
        waitForAnElementPresenceToBeLocatedBy(manageAutoDepositTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(manageAutoDepositTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(manageAutoDepositTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(manageAutoDepositPaginationSectionXpath);
        Logger.logComment("Searching for values: " + valueToSearch);
        return t.searchTableFirstPageAndGetRowNumber(valueToSearch);
    }

    @Override
    public void verifyAutoDepositAlreadyRemovedErr() throws Exception {
        waitForElementToPresentAndDisplayed(autoDepositErrBannerXpath, AutomationData.WAIT_TIME_20S);
        waitForElementToPresentAndDisplayed(new ByChained(autoDepositErrBannerXpath, autoDepositRedIconXpath), AutomationData.WAIT_TIME_5S);
        String bannerText = findElementBy(autoDepositErrBannerXpath).getAttribute("innerText");
        Assert.assertTrue(bannerText.contains(LocaleWeb.AutoDeposit.hmmThisWontWork),
                String.format("Expected text '%s' not seen in actual text '%s'", LocaleWeb.AutoDeposit.hmmThisWontWork, bannerText));
        Assert.assertTrue(bannerText.contains(LocaleWeb.AutoDeposit.registrationAlreadyRemoved),
                String.format("Expected text '%s' not seen in actual text '%s'", LocaleWeb.AutoDeposit.registrationAlreadyRemoved, bannerText));
    }


    /**
     * Private method to click on Details for a row number on Auto Deposit List
     *
     * @param rowNumberToClick - Click on Row number
     */
    private void clickOnDetails(int rowNumberToClick) throws Exception {
        Table t = new Table.Builder(manageAutoDepositTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        t.setPaginationSection(manageAutoDepositPaginationSectionXpath);
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        //Table will return all Webelement of the row so that they can used in context
        Assert.assertTrue(expectedHdrWebElemMap.containsKey(LocaleWeb.AutoDeposit.manageColHdr.toLowerCase()), String.format("'%s' Link was expected but not seen",
                LocaleWeb.AutoDeposit.manageColHdr.toLowerCase()));
        expectedHdrWebElemMap.get(LocaleWeb.AutoDeposit.manageColHdr.toLowerCase()).findElement(By.xpath(".//a")).click();
    }

}
