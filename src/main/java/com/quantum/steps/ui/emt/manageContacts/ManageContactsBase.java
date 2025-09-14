package com.quantum.steps.ui.emt.manageContacts;

import com.quantum.interfaces.ManageContactsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.emt.BOS_getEMTRecipientListV02;
import com.quantum.steps.transactions.EMTContacts;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public abstract class ManageContactsBase extends PageObject_Base implements ManageContactsInterface {
    public static By manageContactsTabXpath = By.xpath("//app-emt//fdc-tab-container//*[contains(@id,'-tab-2')]");
    public static final By manageContactsTableXpath = By.xpath("//app-emt-manage-recipients//table[contains(@id,'fdc-table')]");
    public static final By manageContactsTableRowXpath = By.xpath("//app-emt-manage-recipients//table[contains(@id,'fdc-table')]/tbody/tr");
    private static final By manageContactsPaginationSectionXpath = By.xpath("//app-emt-manage-recipients//fdc-pagination");
    private static final By contactHeadingColumnXpath = By.xpath(String.format("//app-emt-manage-recipients//table//th//span[contains(text(),'%s')]", LocaleWeb.ETransfer.contactLabel));
    private static final By addContactButtonXpath = By.xpath("//fdc-button[@id='manage-recipients-add-contact']//button");
    private static final By recipientDetailsPageXpath = By.xpath("//app-recipient-details-page");
    private static final By recipientDetailsHeadingXpath = By.xpath(".//h1[contains(@class,'fdc-heading1')]");
    private static final By recipientDetailsNameLabelXpath = By.xpath(".//*[@id='recipient-detail-name-label']");
    private static final By recipientDetailsEmailLabelXpath = By.xpath(".//*[@id='recipient-detail-email-label']");
    private static final By recipientDetailsLangLabelXpath = By.xpath(".//*[@id='recipient-detail-language-label']");
    private static final By recipientDetailsLangXpath = By.xpath(".//*[@id='recipient-detail-language']");
    private static final By recipientDetailsNameXpath = By.xpath(".//*[@id='recipient-detail-name']");
    private static final By recipientDetailsEmailXpath = By.xpath(".//*[@id='recipient-detail-email']");
    private static final By editContactLinkXpath = By.xpath(".//*[@id='recipient-detail-edit-button']");
    private static final By deleteContactLinkXpath = By.xpath(".//*[@id='recipient-detail-delete-button']");
    private static final By editContactButtonXpath = new ByChained(editContactLinkXpath, By.xpath(".//button"));
    private static final By deleteContactButtonXpath = new ByChained(deleteContactLinkXpath, By.xpath(".//button"));
    private static final By deleteConfirmationBannerXpath = By.xpath("//*[@id='delete-recipient-banner']");
    private static final By deleteConfirmationHdrXpath = By.xpath(".//*[@id='delete-recipient-banner-banner-header']");
    private static final By deleteConfirmationTxtXpath = By.xpath(".//p");
    private static final By deleteConfirmationButtonXpath = By.xpath(".//*[@id='delete-recipient-banner-primary-button']//button");
    private static final By keepButtonXpath = By.xpath(".//*[@id='delete-recipient-banner-secondary-button']//button");
    private static final By manageContactsBreadCrumbXpath = By.xpath(".//fdc-breadcrumb//a");


    @Override
    public void clickOnManageContactsTab() throws Exception {
        waitForElementToPresentAndDisplayed(ManageContactsWeb.manageContactsTabXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(ManageContactsWeb.manageContactsTabXpath);
        waitForElementToPresentAndDisplayed(addContactButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(contactHeadingColumnXpath, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.ETransfer.manageContactTxt);
    }

    @Override
    public void verifyColumnsManageContactsTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(contactHeadingColumnXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(manageContactsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.ETransfer.contactLabel);
        columnsList.add(LocaleWeb.ETransfer.emailAddressLabel);
        columnsList.add(LocaleWeb.ETransfer.preferredLanguageLabel);
        columnsList.add(LocaleWeb.ETransfer.manageColHdr);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Manage Contacts Table not found", column));
        }
    }

    @Override
    public void verifyDefaultSortingForManageContactsTable() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageContactsTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(manageContactsTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(manageContactsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(manageContactsPaginationSectionXpath);
        t.assertDefaultSorting(LocaleWeb.ETransfer.contactLabel, Table.WhatDataType.STRING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void searchAndClickOnDetailsForAContact() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageContactsTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(manageContactsTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(manageContactsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(manageContactsPaginationSectionXpath);
        List<JSONObject> emtContactList = emtContacts.getAddedStatusTransactions();
        String recipientName = (String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getNameKey());
        String recipientEmail = (String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey());
        String recipientLang = (String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getLanguageKey());
        ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.ETransfer.contactLabel, recipientName);
        valueToSearch.put(LocaleWeb.ETransfer.emailAddressLabel, recipientEmail);
        valueToSearch.put(LocaleWeb.ETransfer.preferredLanguageLabel, recipientLang);
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search record not found in the table", valueToSearch));
        //Details Link
       clickElementByXPath(String.format("//tr[%s]/td/fdc-link",rowNumberToClick));
    }

    @Override
    public void checkTableForDeletedContact() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageContactsTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(manageContactsTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(manageContactsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(manageContactsPaginationSectionXpath);
        List<JSONObject> contactList = emtContacts.getDeletedStatusTransactions();
        String recipientName = (String) contactList.get(0).get(emtContacts.getNameKey());
        String recipientEmail = (String) contactList.get(0).get(emtContacts.getEmailKey());
        String recipientLang = (String) contactList.get(0).get(emtContacts.getLanguageKey());
        ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.ETransfer.contactLabel, recipientName);
        valueToSearch.put(LocaleWeb.ETransfer.emailAddressLabel, recipientEmail);
        valueToSearch.put(LocaleWeb.ETransfer.preferredLanguageLabel, recipientLang);
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertTrue(rowNumberToClick == 0, String.format("'%s' Deleted record found in the table when not expected", valueToSearch));
    }

    @Override
    public void verifyContactDetailsPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(recipientDetailsPageXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.ETransfer.contactDetailsPageTitle);
        String detailsPageHeading = findElementBy(new ByChained(recipientDetailsPageXpath, recipientDetailsHeadingXpath)).getAttribute("innerText");
        Assert.assertEquals(detailsPageHeading, LocaleWeb.ETransfer.contactDetailsTitle,
                String.format("'%s' expected title not matching actual", LocaleWeb.ETransfer.contactDetailsTitle, detailsPageHeading));
        String recipientNameLabel = findElementBy(new ByChained(recipientDetailsPageXpath, recipientDetailsNameLabelXpath)).getAttribute("innerText");
        String recipientEmailLabel = findElementBy(new ByChained(recipientDetailsPageXpath, recipientDetailsEmailLabelXpath)).getAttribute("innerText");
        String recipientLangLabel = findElementBy(new ByChained(recipientDetailsPageXpath, recipientDetailsLangLabelXpath)).getAttribute("innerText");
        String recipientLang = findElementBy(new ByChained(recipientDetailsPageXpath, recipientDetailsLangXpath)).getAttribute("innerText");
        String recipientName = findElementBy(new ByChained(recipientDetailsPageXpath, recipientDetailsNameXpath)).getAttribute("innerText");
        String recipientEmail = findElementBy(new ByChained(recipientDetailsPageXpath, recipientDetailsEmailXpath)).getAttribute("innerText");
        List<JSONObject> emtContactList = emtContacts.getAddedStatusTransactions();
        String expRecipientName = (String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getNameKey());
        String expRecipientEmail = (String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getEmailKey());
        String expRecipientLang = (String) emtContactList.get(emtContacts.getLastContactIndex()).get(emtContacts.getLanguageKey());
        Assert.assertEquals(recipientNameLabel, LocaleWeb.ETransfer.nameLabel,
                String.format("'%s' expected Txt not matching actual", LocaleWeb.ETransfer.nameLabel, recipientNameLabel));
        Assert.assertEquals(recipientEmailLabel, LocaleWeb.ETransfer.emailAddressLabel,
                String.format("'%s' expected Txt not matching actual", LocaleWeb.ETransfer.emailAddressLabel, recipientEmailLabel));
        Assert.assertEquals(recipientLangLabel, LocaleWeb.ETransfer.notificationLanguageLabel,
                String.format("'%s' expected Txt not matching actual", LocaleWeb.ETransfer.notificationLanguageLabel, recipientLangLabel));
        Assert.assertEquals(recipientLang, expRecipientLang,
                String.format("'%s' expected Txt not matching actual", expRecipientLang, recipientLang));
        Assert.assertEquals(recipientName, expRecipientName,
                String.format("'%s' expected Txt not matching actual", expRecipientName, recipientName));
        Assert.assertEquals(recipientEmail, expRecipientEmail,
                String.format("'%s' expected Txt not matching actual", expRecipientEmail, recipientEmail));
        WebElement editContactElem = findElementBy(new ByChained(recipientDetailsPageXpath, editContactLinkXpath));
        WebElement deleteContactElem = findElementBy(new ByChained(recipientDetailsPageXpath, deleteContactLinkXpath));
        Logger.logComment(String.format("Verifying on %s txt on Contact Details", LocaleWeb.ETransfer.editContactLinkLabel));
        Assert.assertEquals(editContactElem.getText().trim().toLowerCase(), LocaleWeb.ETransfer.editContactLinkLabel.toLowerCase(), String.format(
                "Actual Txt '%s' does not match the  expected Txt '%s'", editContactElem.getText().trim(), LocaleWeb.ETransfer.editContactLinkLabel));
        Logger.logComment(String.format("Verifying on %s txt on Contact Details", LocaleWeb.ETransfer.deleteContactLinkLabel));
        Assert.assertEquals(deleteContactElem.getText().trim().toLowerCase(), LocaleWeb.ETransfer.deleteContactLinkLabel.toLowerCase(), String.format(
                "Actual Txt '%s' does not match the  expected Txt '%s'", deleteContactElem.getText().trim(), LocaleWeb.ETransfer.deleteContactLinkLabel));
        Assert.assertTrue(editContactElem.isEnabled() && editContactElem.isDisplayed(), "Edit Contact Link is not displayed or not enabled");
        Assert.assertTrue(deleteContactElem.isEnabled() && deleteContactElem.isDisplayed(), "Delete Contact Link is not displayed or not enabled");
        Logger.logComment(String.format("Verifying on %s icon on Contact Details", "edit"));
        Assert.assertEquals(editContactElem.getAttribute("icon"), "edit", String.format(
                "Actual Icon '%s' does not match the  expected Icon '%s'", editContactElem.getAttribute("icon"), "edit"));
        Logger.logComment(String.format("Verifying on %s icon on Contact Details", "trash"));
        Assert.assertEquals(deleteContactElem.getAttribute("icon"), "trash", String.format(
                "Actual Icon '%s' does not match the  expected Icon '%s'", deleteContactElem.getAttribute("icon"), "trash"));
    }

    @Override
    public void verifyContactsOnManageContactsTable() throws Exception {
        List<Map> recipientList = BOS_getEMTRecipientListV02.getRecipientList();
        Table t = new Table.Builder(manageContactsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(manageContactsPaginationSectionXpath);
        //Expected Data List
        List<Map<String, String>> expRowValueMapLst = new ArrayList<>();
        for (Map map : recipientList) {
            String name = (String) map.get(BOS_Base.Key.recipientName);
            String email = (String) map.get(BOS_Base.Key.recipientEmail);
            String lang = (String) map.get(BOS_Base.Key.recipientLang);
            HashMap<String, String> rowValueMap = new HashMap<>();
            rowValueMap.put(LocaleWeb.ETransfer.contactLabel, name.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            rowValueMap.put(LocaleWeb.ETransfer.emailAddressLabel, email.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            rowValueMap.put(LocaleWeb.ETransfer.preferredLanguageLabel, lang.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            expRowValueMapLst.add(rowValueMap);
        }
        Map<Integer, Map<String, String>> actualTableData = t.getTableData(50);
        Assert.assertEquals(actualTableData.size(), expRowValueMapLst.size(), String.format("'%s' API Count not matching in the Actual Table Count '%s'", expRowValueMapLst.size(), actualTableData.size()));
        for (Map expRowValueMap : expRowValueMapLst) {
            boolean valueFound = false;
            //Matching the Value in the Table
            Logger.logComment(String.format("Verifying '%s'", expRowValueMap.toString()));
            for (Map.Entry<Integer, Map<String, String>> entry : actualTableData.entrySet()) {
                //Details Column in Table need not be compared as it is Txt that is always same
                entry.getValue().remove(LocaleWeb.ETransfer.manageColHdr);
                if (entry.getValue().equals(expRowValueMap)) {
                    valueFound = true;
                    //Once an occurrence if found remove that value from Table Map.
                    actualTableData.remove(entry.getKey());
                    break;
                }
            }
            //Making sure value is found
            Assert.assertTrue(valueFound, String.format("'%s' Value not found in the Actual Table", expRowValueMap));
        }
    }

    @Override
    public void clickOnAddContactButton() throws Exception {
        waitForElementToPresentAndDisplayed(addContactButtonXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(addContactButtonXpath);
    }

    @Override
    public void clickOnDeleteContactButtonOnDetailsPage() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(recipientDetailsPageXpath, deleteContactButtonXpath), AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(recipientDetailsPageXpath, deleteContactButtonXpath));
    }

    @Override
    public void clickOnEditContactButtonOnDetailsPage() throws Exception {
        waitForElementToPresentAndDisplayed(new ByChained(recipientDetailsPageXpath, editContactButtonXpath), AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(recipientDetailsPageXpath, editContactButtonXpath));
    }

    @Override
    public void clickOnDeleteButtonOnBanner(String contactEmail) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(deleteConfirmationBannerXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationHdrXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationTxtXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(deleteConfirmationBannerXpath, keepButtonXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationButtonXpath), AutomationData.WAIT_TIME_60S);
        String bannerHdr = findElementBy(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationHdrXpath)).getAttribute("innerText").trim();
        String bannerTxt = findElementBy(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationTxtXpath)).getAttribute("innerText").trim();
        Assert.assertTrue(bannerHdr.contains(LocaleWeb.ETransfer.deleteContactLabel), String.format("'%s' Actual Txt doesn't contain expected txt '%s'", bannerHdr, LocaleWeb.ETransfer.deleteContactLabel));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.ETransfer.deleteContactTxt), String.format("'%s' Actual Txt doesn't contain expected txt '%s'", bannerTxt, LocaleWeb.ETransfer.deleteContactTxt));
        common.scrollAndClickElement(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationButtonXpath));
        emtContacts.updateStatusOfTransaction(contactEmail, EMTContacts.contactStatus.DELETED.toString());
    }

    @Override
    public void clickOnKeepButtonOnBanner() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(deleteConfirmationBannerXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationHdrXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationTxtXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(deleteConfirmationBannerXpath, keepButtonXpath), AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationButtonXpath), AutomationData.WAIT_TIME_60S);
        String bannerHdr = findElementBy(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationHdrXpath)).getAttribute("innerText").trim();
        String bannerTxt = findElementBy(new ByChained(deleteConfirmationBannerXpath, deleteConfirmationTxtXpath)).getAttribute("innerText").trim();
        Assert.assertTrue(bannerHdr.contains(LocaleWeb.ETransfer.deleteContactLabel), String.format("'%s' Actual Txt doesn't contain expected txt '%s'", bannerHdr, LocaleWeb.ETransfer.deleteContactLabel));
        Assert.assertTrue(bannerTxt.contains(LocaleWeb.ETransfer.deleteContactTxt), String.format("'%s' Actual Txt doesn't contain expected txt '%s'", bannerTxt, LocaleWeb.ETransfer.deleteContactTxt));
        common.scrollAndClickElement(new ByChained(deleteConfirmationBannerXpath, keepButtonXpath));
    }

    @Override
    public void clickOnManageContactsBreadCrumbLink() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(new ByChained(recipientDetailsPageXpath, manageContactsBreadCrumbXpath), AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(new ByChained(recipientDetailsPageXpath, manageContactsBreadCrumbXpath));
    }

}
