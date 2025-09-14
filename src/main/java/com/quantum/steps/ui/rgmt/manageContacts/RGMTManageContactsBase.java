/**
 * RGMT related common methods to be defined in here. Created by Aydin Mustafayev - 22th August 2022
 */
package com.quantum.steps.ui.rgmt.manageContacts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.github.javafaker.Faker;
import com.quantum.locale.LocaleBase;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import com.quantum.interfaces.RGMTManageContactsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.BOS_Base.Key;
import com.quantum.steps.api.bos.rgmt.BOS_getBankDetails;
import com.quantum.steps.api.bos.rgmt.BOS_getRecipient;
import com.quantum.steps.api.bos.rgmt.BOS_retrieveRDMDataset;
import com.quantum.steps.transactions.RGMTContacts;
import com.quantum.steps.ui.globals.freddy.ElementInLineErrors;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import com.quantum.steps.ui.globals.freddy.Takeover;
public abstract class RGMTManageContactsBase extends PageObject_Base implements RGMTManageContactsInterface {
    public static final By RGMTManageContactsTabXpath = By.xpath("//app-rgmt//fdc-tab-container//*[contains(@id,'-tab-2')]");
    public static final By RGMTManageContactsTableXpath = By.xpath("//app-rgmt-contact-manage//table[contains(@id,'fdc-table')]");
    private static final By RGMTContactHeadingColumnXpath = By.xpath(String.format("//app-rgmt-contact-manage//table//th//span[contains(text(),'%s')]", LocaleWeb.RGMT.rgmtContactLabel));
    private static final By RGMTAddContactButtonXpath = By.xpath("//fdc-button[@id='manage-contacts-add-contact']//button");
    public static final By RGMTManageContactsTableRowXpath = By.xpath("//app-rgmt-contact-manage//table[contains(@id,'fdc-table')]/tbody/tr");
    private static final By RGMTManageContactsPaginationSectionXpath = By.xpath("//app-rgmt-contact-manage//fdc-pagination");
    private static final By takeOverXpath = By.xpath("//app-inline-takeover//div[@class='inline-takeover']");
    private Takeover takeover = new Takeover(takeOverXpath, 1);
    private static final By rgmtAddContactTakeOverTitleXpath = By.xpath(".//*[@id='rgmt-contact-flow-takeover-title']");
    private static final By rgmtSelectTakeOverBodyXpath = By.xpath(".//*[@class='takeover-body']");
    private static final By rgmtStepTakeOverBodyXpath = By.xpath(".//*[@id='rgmt-contact-flow-takeover-stepper']");
    private static final By continueAndEnterTakeOverButtonXpath = By.xpath("//fdc-button[@id='rgmt-contact-flow-takeover-primary-button']//button");
    private static final By cancelTakeOverButtonXpath = By.xpath("//fdc-button[@id='rgmt-contact-flow-takeover-bottom-link']//button");
    private static final By backTakeOverButtonXpath = By.xpath("//fdc-button[@id='rgmt-contact-flow-takeover-secondary-button']//button");
    private static final By allDoneTakeOverButtonXpath = By.xpath("//fdc-button[@id='rgmt-contact-flow-takeover-bottom-link']//button");
    private static final By countryFieldXpath = By.xpath("//app-contact-step1//div[@class='ng-star-inserted']");
    private static final By selectDropDownCountryXpath = By.xpath("//fdc-dropdown//*[@id='senderCountry']");
    private static final By selectDropDownAccountTypeXpath = By.xpath("//fdc-dropdown//*[@id='recipientbankaccounttype']");
    private static final By selectDropDownBankNameXpath = By.xpath("//fdc-dropdown//*[@id='bankName']");
    private static final By selectDropDownLocationXpath = By.xpath("//fdc-dropdown//*[@id='bankLocation']");
    private static final By selectDropDownBranchNameXpath = By.xpath("//fdc-dropdown//*[@id='bankBranch']");
    private static final By selectRelationshipToContactXpath = By.xpath("//fdc-dropdown//*[@id='payerpayeerelationship']");
    private static final By selectSenderIDTypeXpath = By.xpath("//fdc-dropdown//*[@id='sendergovIDtype']");
    private static final By selectSenderIDIssuingCountryXpath = By.xpath("//fdc-dropdown//*[@id='sendergovIDissuecountrycode']");
    private static final By selectDropDownIDTypeXpath = By.xpath("//fdc-dropdown//*[@id='recipientgovIDtype']");
    private static final By contactFirstNameXpath = By.xpath("//fdc-input[@id='recipientfirstname']");
    private static final By contactMiddleNameXpath = By.xpath("//fdc-input[@id='recipientmiddlename']");
    private static final By contactLastNameXpath = By.xpath("//fdc-input[@id='recipientlastname']");
    private static final By contactAddressLine1Xpath = By.xpath("//fdc-input[@id='recipientaddressline1']");
    private static final By contactAddressLine2Xpath = By.xpath("//fdc-input[@id='recipientaddressline2']");
    private static final By contactCityXpath = By.xpath("//fdc-input[@id='recipientaddresscity']");
    private static final By contactStateXpath = By.xpath("//fdc-input[@id='recipientaddresscountrysubdivision']");
    private static final By contactPostalCodeXpath = By.xpath("//fdc-input[@id='recipientaddresspostalcode']");
    private static final By countryValueXpath = By.xpath("//fdc-input[@id='country']//input[contains(@id,'input')]");
    private static final By countryLabelXpath = By.xpath(String.format("//app-rgmt-conta//div[contains(text(),'%s')]", LocaleWeb.RGMT.rgmtContactLabel));
    private static final By usCountryValueXpath = By.xpath("//fdc-dropdown//select[@id='us-subdivision_id']");
    private static final By firstNameInputFieldXpath = By.xpath(".//fdc-input[@id='recipientfirstname']//input[contains(@id,'input')]");
    private static final By middleNameInputFieldXpath = By.xpath(".//fdc-input[@id='recipientmiddlename']//input[contains(@id,'input')]");
    private static final By lastNameInputFieldXpath = By.xpath(".//fdc-input[@id='recipientlastname']//input[contains(@id,'input')]");
    private static final By editFirstNameValueXpath = By.xpath(String.format("//div[text()='%s']//following-sibling::div", LocaleWeb.RGMT.rgmtFirstName));
    private static final By editLastNameValueXpath = By.xpath(String.format("//div[text()='%s']//following-sibling::div", LocaleWeb.RGMT.rgmtLastName));
    private static final By editCountryValueXpath = By.xpath(String.format("//div[text()='%s']//following-sibling::div", LocaleWeb.RGMT.rgmtCountryLabel));
    private static final By addressLine1InputFieldXpath = By.xpath(".//fdc-input[@id='recipientaddressline1']//input[contains(@id,'input')]");
    private static final By addressLine2InputFieldXpath = By.xpath(".//fdc-input[@id='recipientaddressline2']//input[contains(@id,'input')]");
    private static final By cityInputFieldXpath = By.xpath(".//fdc-input[@id='recipientaddresscity']//input[contains(@id,'input')]");
    private static final By provinceInputFieldXpath = By.xpath(".//fdc-input[@id='recipientaddresscountrysubdivision']//input[contains(@id,'input')]");
    private static final By inputXpath = By.xpath(".//input[contains(@id,'input')]");
    private static final By phoneNumberInputXpath = By.xpath(".//fdc-input[@id='recipientphonenumber']//input[contains(@id,'input')]");
    private static final By TaxRegistrationNumberInputXpath = By.xpath(String.format(".//fdc-input[@id='%s']//input[contains(@id,'input')]", LocaleWeb.RGMT.rgmtTaxRegistrationNumber));
    private static final By postalCodeInputFieldXpath = By.xpath(".//fdc-input[@id='recipientaddresspostalcode']//input[contains(@id,'input')]");
    private static final By emailAddressInputFieldXpath = By.xpath(".//fdc-input[@id='recipientemail']//input[contains(@id,'input')]");
    private static final By phoneNumberXpath = By.xpath(".//fdc-input[@id='recipientphonenumber']");
    private static final By TaxRegistrationNumberXpath = By.xpath(".//fdc-input[@id='Tax registration number']");
    private static final By emailAddressFieldXpath = By.xpath(".//fdc-input[@id='recipientemail']");
    private static final By emailAddressErrorFieldXpath = By.xpath(".//fdc-input[@id='recipientemail']/div/fdc-inline-error/span");
    private static final By contactIFSCCodeXpath = By.xpath("//fdc-input[@id='recipientbankIDnumber']");
    private static final By contactAccountNumberXpath = By.xpath("//fdc-input[@id='recipientaccountnumber']");
    private static final By IFSCCodeInputFieldXpath = By.xpath(".//fdc-input[@id='recipientbankIDnumber']//input[contains(@id,'input')]");
    private static final By BankCodeInputFieldXpath = By.xpath(".//fdc-input[@id='recipientbankIDnumber']//input[contains(@id,'input')]");
    private static final By branchCodeInputFieldXpath = By.xpath(".//fdc-input[@id='recipientbankcodepayee']//input[contains(@id,'input')]");
    private static final By senderIDExpirationInputFieldXpath = By.xpath(".//fdc-date-picker[@id='sendergovIDexpirydate']//input");
    private static final By senderIDNumberInputFieldXpath = By.xpath(".//fdc-input//input");
    private static final By accountNumberInputFieldXpath = By.xpath(".//fdc-input[@id='recipientaccountnumber']//input[contains(@id,'input')]");
    private static final By bankAccountNumberInputFieldXpath = By.xpath(".//fdc-input[@id='accountNumber']//input[contains(@id,'input')]");
    private static final By verifyButtonXpath = By.xpath("//button[@id='fdc-bVERIFY']");
    private static final By verifyingContactFirstNameVerifyingXpath = By.xpath(String.format("//app-contact-step4//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtFirstName));
    private static final By verifyingContactLastNameVerifyingXpath = By.xpath(String.format("//app-contact-step4//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtLastName));
    private static final By verifyingContactMailAddressVerifyingXpath = By.xpath(String.format("//app-contact-step4//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtReceiverEmailAddress));
    private static final By verifyingContactRelationshipVerifyingXpath = By.xpath(String.format("//app-contact-step4//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtReceiverRelationship));
    private static final By verifyingContactPhoneNumberVerifyingXpath = By.xpath(String.format("//app-contact-step4//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtReceiverPhoneNumber));
    private static final By verifyingContactIDTypeVerifyingXpath = By.xpath(String.format("//app-contact-step4//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtReceiverIdType));
    private static final By verifyingContactTaxRegistrationNumberVerifyingXpath = By.xpath(String.format("//app-contact-step4//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtReceiverTaxRegistrationNumber));
    private static final By verifyingDestinationCountryVerifyingXpath = By.xpath(String.format("//app-contact-step4//p[contains(text(),'%s')]/following-sibling::p", LocaleWeb.RGMT.rgmtDestinationCountry));
    private static final String verifyingContactAddressVerifyingXpath = "//app-contact-step4//div[contains(text(),'%s')]/following-sibling::div";
    private static final By verifyingContactCityVerifyingXpath = By.xpath(String.format("//app-contact-step4//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtCityTown));
    private static final By verifyingIFSCCodeVerifyingXpath = By.xpath(String.format("//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtIFSCCode));
    private static final By verifyingIFSCCodeInViewContactPageXpath = By.xpath(String.format("//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtACHCodeInViewContactPage));
    private static final By verifyingBankAddressXpath = By.xpath(String.format("//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtBankAddressInViewContactPage));
    private static final By verifyingAccountNumberVerifyingXpath = By.xpath(String.format("//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtVerifyingAccountNumber));
    private static final By verifyingBankInformationVerifyingXpath = By.xpath(String.format("//div[contains(text(),'%s')]/following-sibling::div", LocaleWeb.RGMT.rgmtBankInformation));
    private static final By verifyingBankingInfoXpath = By.xpath(String.format("//div[text()='%s']/ancestor::div[contains(@class,'mt-24p')]", LocaleWeb.RGMT.rgmtBankInformation));
    private static final By verifyingContactNameXpath = By.xpath("//app-contact-step5//p/b");
    private static final By fullNameInViewContactPageXpath = By.xpath("//fdc-card//div[@class= 'full-name']/div[2]");
    private static final By editButtonInViewContactPageXpath = By.xpath("//fdc-button[@id='recipient-detail-edit-button']/button");
    private static final By deleteContactButtonInViewContactPageXpath = By.xpath("//fdc-button[@id='recipient-detail-delete-button']/button");
    private static final By contentInViewContactPageXpath = By.xpath("//fdc-card//div[@class='fdc-body1']");
    private static final By viewContactTitleXpath = By.xpath("//fdc-details-page//div[contains(@class,'fdc-row flex ai-center')]");
    private static final By verifyingBankNameXpath = By.xpath("//fdc-info-bar//span[@class='detail']");
    private static final By verifyingBranchNameXpath = By.xpath("//fdc-info-bar//div[@class='ng-star-inserted']//span");
    private static final By verifyingBranchNameSubXpath = By.xpath("(//fdc-info-bar//div[@class='ng-star-inserted']//span[@class='fdc-body1'])[1]");
    private static final By verifyingBranchAddressXpath = By.xpath("//fdc-info-bar//div[@class='ng-star-inserted']//span[@class='fdc-body1']");
    private static final By verifyingBranchAddressSubXpath = By.xpath("(//fdc-info-bar//div[@class='ng-star-inserted']//span[@class='fdc-body1'])[2]");
    private static final By contactAddressInViewContactPageXpath = By.xpath("//span[@class='detail']");
    private static final By manageContactsLinkXpath = By.xpath("//fdc-tab-container//li[contains(@id,'tab-2')]");
    private static final By manageContactsViewContactPageLinkXpath = By.xpath("//fdc-breadcrumb/nav/fdc-link/a");
    private static final By verifyingContactNameInEditContactPage = By.xpath("//app-contact-step5/div[1]/div/p/b");
    private static final By keepButtonOnModalXpath = By.xpath("//fdc-button[@id='delete-recipient-banner-secondary-button']");
    private static final By deleteButtonOnModalXpath = By.xpath("//fdc-button[@id='delete-recipient-banner-primary-button']");
    private static final By deleteContactModalXpath = By.xpath("//div[@class='overlay-wrapper freddy-dialog']");
    private static final By deleteModalHdrXpath = By.xpath("//h2[@id='delete-recipient-banner-banner-header']");
    private static final By addContactOnOverviewPage = By.xpath("//*[@class='add-contact card-border']//button");

    @Override
    public void clickOnRGMTManageContactsTabOnRGMT() throws Exception {
        waitForElementToPresentAndDisplayed(RGMTManageContactsWeb.RGMTManageContactsTabXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(RGMTManageContactsWeb.RGMTManageContactsTabXpath);
        waitForElementToPresentAndDisplayed(RGMTContactHeadingColumnXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(RGMTAddContactButtonXpath, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.RGMT.rgmtManageContactTxt);
    }

    @Override
    public void verifyColumnsRGMTManageContactsTableOnRGMT() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(RGMTContactHeadingColumnXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(RGMTManageContactsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        ArrayList<String> columnsList = new ArrayList<>(Collections.emptyList());
        columnsList.add(LocaleWeb.RGMT.rgmtContactLabel);
        columnsList.add(LocaleWeb.RGMT.rgmtBankNameLabel);
        columnsList.add(LocaleWeb.RGMT.rgmtCountryLabel);
        columnsList.add(LocaleWeb.RGMT.rgmtManageLabel);
        for (String column : columnsList) {
            int colIndex = t.getColumnIndexFromHeader(column);
            Logger.logComment(String.format("Verifying '%s' column presence", column));
            Assert.assertTrue(colIndex >= 0, String.format("'%s' column expected in the Manage Contacts Table not found", column));
        }
    }

    @Override
    public void verifyDefaultSortingManageContactsTableOnRGMT() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(RGMTManageContactsTableXpath, AutomationData.WAIT_TIME_60S);
        waitForAnElementPresenceToBeLocatedBy(RGMTManageContactsTableRowXpath, AutomationData.WAIT_TIME_60S);
        Table t = new Table.Builder(RGMTManageContactsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(RGMTManageContactsPaginationSectionXpath);
        t.assertDefaultSorting(LocaleWeb.RGMT.rgmtContactLabel, Table.WhatDataType.STRING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyAscSortContactNameOnManageContactsTable() throws Exception {
        common.columnSorting(RGMTManageContactsTableXpath, RGMTManageContactsPaginationSectionXpath, LocaleWeb.RGMT.rgmtContactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    @Override
    public void verifyDscSortContactNameOnManageContactsTable() throws Exception {
        common.columnSorting(RGMTManageContactsTableXpath, RGMTManageContactsPaginationSectionXpath, LocaleWeb.RGMT.rgmtContactLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    @Override
    public void verifyAscSortBankNameOnManageContactsTable() throws Exception {
        common.columnSorting(RGMTManageContactsTableXpath, RGMTManageContactsPaginationSectionXpath, LocaleWeb.RGMT.rgmtBankNameLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    @Override
    public void verifyDscSortBankNameOnManageContactsTable() throws Exception {
        common.columnSorting(RGMTManageContactsTableXpath, RGMTManageContactsPaginationSectionXpath, LocaleWeb.RGMT.rgmtBankNameLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    @Override
    public void verifyAscSortCountryOnManageContactsTable() throws Exception {
        common.columnSorting(RGMTManageContactsTableXpath, RGMTManageContactsPaginationSectionXpath, LocaleWeb.RGMT.rgmtCountryLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING);
    }

    @Override
    public void verifyDscSortCountryOnManageContactsTable() throws Exception {
        common.columnSorting(RGMTManageContactsTableXpath, RGMTManageContactsPaginationSectionXpath, LocaleWeb.RGMT.rgmtCountryLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING);
    }

    @Override
    public void verifyContactsOnRGMTManageContactsTable() throws Exception {
        List<Map> contactListDetail = BOS_getRecipient.getRGMTRecipientDetail();
        Table t = new Table.Builder(RGMTManageContactsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(RGMTManageContactsPaginationSectionXpath);
        //Expected Data List
        List<Map<String, String>> expRowValueMapLst = new ArrayList<>();
        for (Map map : contactListDetail) {
            String firstName = (String) map.get(BOS_Base.Key.rgmtHistoryFirstName);
            String lastName = (String) map.get(BOS_Base.Key.rgmtHistoryLastName);
            String middleName = null;
            if(map.get(BOS_Base.Key.rgmtMiddleName) != null)
                middleName = (String) map.get(BOS_Base.Key.rgmtMiddleName);
            String bankName = (String) map.get(BOS_Base.Key.rgmtBankName);
            String countryCode = (String) map.get(BOS_Base.Key.rgmtCountryCode);
            String countryNameVal = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get("displayName");
            HashMap<String, String> rowValueMap = new HashMap<>();
            if(middleName == null)
                rowValueMap.put(LocaleWeb.RGMT.rgmtContactLabel, String.format("%s%s", firstName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""),
                        lastName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "")));
            else
                rowValueMap.put(LocaleWeb.RGMT.rgmtContactLabel, String.format("%s%s%s", firstName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""),
                        middleName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""),
                        lastName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", "")));

            rowValueMap.put(LocaleWeb.RGMT.rgmtBankNameLabel, bankName.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
            rowValueMap.put(LocaleWeb.RGMT.rgmtCountryLabel, countryNameVal.replaceAll("[^\\p{IsDigit}^\\p{IsAlphabetic}]", ""));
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
                entry.getValue().remove(LocaleWeb.RGMT.rgmtManageLabel);
                Logger.logComment("from UI " + entry.getValue());
                Logger.logComment("from API " + expRowValueMap);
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
        waitForElementToPresentAndDisplayed(RGMTAddContactButtonXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(RGMTAddContactButtonXpath);
    }

    @Override
    public void verifyStep1PageAddContact() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactLiveText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtCountryLabel);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtDestinationCountry);
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep1);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnContinueButtonOnTakeOver() throws Exception {
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(continueAndEnterTakeOverButtonXpath);
    }

    @Override
    public void clickOnEnterInfoButton() throws Exception {
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(continueAndEnterTakeOverButtonXpath);
    }

    @Override
    public void verifyMandatoryCountryInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(countryFieldXpath);
        scrollToElement(new ByChained(countryFieldXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtCountryRequiredErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void selectCountry(String countryName) throws Exception {
        WebElement selectCountry = findElementBy(selectDropDownCountryXpath);
        if (countryName.contains(LocaleWeb.RGMT.rgmtBMOHarris)){
            common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(countryName.split(LocaleWeb.RGMT.rgmtBMOHarris)[0] , selectCountry);
        }else{common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(countryName , selectCountry);}
        rgmtContacts.setCountryName(countryName);
    }

    @Override
    public void verifyWhatNeedFromAddContactPage() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtTheir);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFullName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddress);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtBankCode);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumber);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHeadsUp);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHeadsUpText);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyStep2PageAddContact() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtContactInfo);
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep2);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactInformation);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFirstName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtMiddleName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtLastName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactAddress);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine1);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine2);
        takeOverLabel.add(LocaleWeb.RGMT.rgmyCity);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtState);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtPostalCode);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHeadsUp);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtStep2HeadsUpText);
        String countryName = rgmtContacts.getCountryName().replace(LocaleWeb.RGMT.rgmtBMOHarris,"");
        Faker faker = AutomationData.getFakeData();
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMexico)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))) {
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)) {
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverIdType);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)) {
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverEmailAddress);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverRelationship);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)) {
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverRelationship);
        }
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        WebElement countryValue = null;
        String countryValueAttribute = null;
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)){
            countryValue = findElementBy(usCountryValueXpath);
            rgmtManageContacts.selectReceiverCountry(countryName);
            countryValueAttribute = countryValue.getText();
        } else{
            Assert.assertTrue(formContent.contains(LocaleWeb.RGMT.rgmtCountryLabel), String.format("'%s' expected label not seen in actual content '%s'", LocaleWeb.RGMT.rgmtContactLabel, formContent));
            Assert.assertTrue(formContent.contains(rgmtContacts.getCountryName()), String.format("'%s' expected label not seen in actual content '%s'", rgmtContacts.getCountryName(), formContent));
        }
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    public void verifySenderInformationPageAddContact() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryThailand)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMoroco))){
            takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
            String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
            Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
            common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
            String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
            ArrayList<String> takeOverLabel = new ArrayList<>();
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderInfo);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSenderIDType);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtIssuingCountry);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtExpirationDate);
            takeOverLabel.forEach(label -> {
                Logger.logComment(String.format("Verifying the label '%s' in content", label));
                Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
            });
            waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
            waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
            waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        }
    }

    @Override
    public void verifyMandatoryFirstNameInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactFirstNameXpath);
        scrollToElement(new ByChained(contactFirstNameXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtFirstNameRequiredErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryLastNameInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactLastNameXpath);
        scrollToElement(new ByChained(contactLastNameXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtLastNameRequiredErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryAddressLine1InLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactAddressLine1Xpath);
        scrollToElement(new ByChained(contactAddressLine1Xpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtAddressLine1RequiredErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryCityError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactCityXpath);
        scrollToElement(new ByChained(contactCityXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtCityRequiredErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    public void verifyMandatoryPhoneNumberError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(phoneNumberXpath);
        scrollToElement(new ByChained(phoneNumberXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtPhoneNumberErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    public void verifyMandatoryEmailAddressError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(emailAddressFieldXpath);
        scrollToElement(new ByChained(emailAddressFieldXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtEmailAddressErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    public void verifyMandatoryRelationshipError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(selectRelationshipToContactXpath);
        scrollToElement(new ByChained(selectRelationshipToContactXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtRelationshipErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    public void verifyMandatoryIdTypeError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(selectSenderIDTypeXpath);
        scrollToElement(new ByChained(selectSenderIDTypeXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtIDTypeErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void enterContactFirstName(String firstName) throws Exception {
        if (LocaleWeb.isFrench()){firstName = firstName+LocaleWeb.RGMT.rgmtFrFirstName;}
        WebElement firstNameInput = takeover.getElementFromModal(firstNameInputFieldXpath, AutomationData.WAIT_TIME_60S);
        firstNameInput.clear();
        firstNameInput.sendKeys(firstName);
        rgmtContacts.setContactName(firstName);
    }

    @Override
    public void enterContactMiddleName(String middleName) throws Exception {
        if (LocaleWeb.isFrench()){middleName = middleName+LocaleWeb.RGMT.rgmtFrMiddleName;}
        WebElement middleNameInput = takeover.getElementFromModal(middleNameInputFieldXpath, AutomationData.WAIT_TIME_60S);
        middleNameInput.clear();
        middleNameInput.sendKeys(middleName);
        rgmtContacts.setContactName(String.format("%s %s", rgmtContacts.getContactName(), middleName));
    }

    @Override
    public void enterContactLastName(String lastName) throws Exception {
        if (LocaleWeb.isFrench()){lastName = lastName+LocaleWeb.RGMT.rgmtFrLastName;}
        WebElement lastNameInput = takeover.getElementFromModal(lastNameInputFieldXpath, AutomationData.WAIT_TIME_60S);
        lastNameInput.clear();
        lastNameInput.sendKeys(lastName);
        rgmtContacts.setContactName(String.format("%s %s", rgmtContacts.getContactName(), lastName));
    }

    @Override
    public void enterContactAddressLine1(String addressLine1) throws Exception {
        if (LocaleWeb.isFrench()){addressLine1 = addressLine1+LocaleWeb.RGMT.rgmtFrAddress;}
        WebElement addressLine1Input = takeover.getElementFromModal(addressLine1InputFieldXpath, AutomationData.WAIT_TIME_60S);
        addressLine1Input.clear();
        addressLine1Input.sendKeys(addressLine1);
        rgmtContacts.setContactAddress(addressLine1);
    }

    @Override
    public void enterContactAddressLine2(String addressLine2) throws Exception {
        WebElement addressLine2Input = takeover.getElementFromModal(addressLine2InputFieldXpath, AutomationData.WAIT_TIME_60S);
        addressLine2Input.clear();
        addressLine2Input.sendKeys(addressLine2);
        rgmtContacts.setContactAddress(String.format("%s,%s", rgmtContacts.getContactAddress(), addressLine2));
    }

    @Override
    public void enterContactCity(String cityName) throws Exception {
        if (LocaleWeb.isFrench()){cityName = cityName+LocaleWeb.RGMT.rgmtFrCity;}
        WebElement cityNameInput = takeover.getElementFromModal(cityInputFieldXpath, AutomationData.WAIT_TIME_60S);
        scrollToElement(cityInputFieldXpath);
        cityNameInput.clear();
        cityNameInput.sendKeys(cityName);
        rgmtContacts.setContactAddress(String.format("%s,%s", rgmtContacts.getContactAddress(), cityName));
    }

    public void enterOtherMandatoryReceiverDetails() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        if (countryName.contains(LocaleWeb.RGMT.rgmtBMOHarris)){
            countryName = countryName.replace(LocaleWeb.RGMT.rgmtBMOHarris,"");
        }
        Faker faker = AutomationData.getFakeData();
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryAustralia)){
            rgmtManageContacts.enterRandomStateProvince(faker.address().state());
            rgmtManageContacts.enterContactPostalCode(faker.number().digits(4));
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)){
            rgmtManageContacts.enterRandomStateProvince(LocaleWeb.RGMT.rgmtStateNY);
            rgmtManageContacts.enterContactPostalCode(faker.number().digits(5));
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMexico)){
            rgmtManageContacts.enterRandomStateProvince(LocaleWeb.RGMT.rgmtStateDF);
            rgmtManageContacts.enterContactPostalCode(faker.number().digits(5));
            rgmtManageContacts.enterPhoneNumber(faker.number().digits(10));
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)){
            rgmtManageContacts.enterPhoneNumber(faker.number().digits(10));
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            rgmtManageContacts.enterPhoneNumber(faker.number().digits(10));
            rgmtManageContacts.selectReceiverIDType(LocaleWeb.RGMT.rgmtTaxRegistrationNumber);
            rgmtManageContacts.enterTaxRegistrationNumber(faker.number().digits(9));
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            rgmtManageContacts.enterEmailAddress(LocaleWeb.RGMT.rgmtMailAddress);
            rgmtManageContacts.enterPhoneNumber(faker.number().digits(10));
            rgmtManageContacts.selectRelationshipInDropDown(2);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){
            rgmtManageContacts.enterPhoneNumber(faker.number().digits(10));
            rgmtManageContacts.selectRelationshipInDropDown(2);
        }
    }

    public void enterInvalidDataInOtherMandatoryReceiverDetails() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMexico)){
            rgmtManageContacts.enterPhoneNumber(LocaleWeb.RGMT.rgmtPhoneNumberSplChar);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            rgmtManageContacts.enterPhoneNumber(LocaleWeb.RGMT.rgmtPhoneNumberSplChar);
            rgmtManageContacts.enterTaxRegistrationNumber(LocaleWeb.RGMT.rgmtTaxRegNumberSplChar);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            rgmtManageContacts.enterEmailAddress(LocaleWeb.RGMT.rgmtEmailAddressSplChar);
            rgmtManageContacts.enterPhoneNumber(LocaleWeb.RGMT.rgmtPhoneNumberSplChar);
        }
    }

    public String findAccountType(String accountType) throws Exception {
        String strAccountType = null;
        if (accountType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtSelectChecking)){strAccountType = LocaleWeb.RGMT.rgmtChecking;}
        if (accountType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtSelectSavings)){strAccountType = LocaleWeb.RGMT.rgmtSavings;}
        if (accountType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtSelectCChecking)){strAccountType = LocaleWeb.RGMT.rgmtCChecking;}
        if (accountType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtSelectPSaving)){strAccountType = LocaleWeb.RGMT.rgmtPSaving;}
        if (accountType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtSelectOrdinary)){strAccountType = LocaleWeb.RGMT.rgmtOrdinary;}
        if (accountType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtSelectCheckingTwice)){strAccountType = LocaleWeb.RGMT.rgmtCheckingTwice;}
        if (accountType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtSelectSavingsTwice)){strAccountType = LocaleWeb.RGMT.rgmtSavingsTwice;}
        if (accountType.equalsIgnoreCase(LocaleWeb.RGMT.rgmtSelectGL)){strAccountType = LocaleWeb.RGMT.rgmtGL;}
        return strAccountType;
    }

    public void verifyInlineErrorsForSpecialCharOtherMandatoryReceiverDetails() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMexico)){
            rgmtManageContacts.verifySpecialCharPhoneNumberInLineError();
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            rgmtManageContacts.verifySpecialCharPhoneNumberInLineError();
            rgmtManageContacts.verifySpecialCharTaxRegistrationNumberInLineError();
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            rgmtManageContacts.verifySpecialCharMailAddressInLineError();
            rgmtManageContacts.verifySpecialCharPhoneNumberInLineError();
        }
    }

    public void verifyInlineErrorsForOtherMandatoryReceiverDetails() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMexico)){
            rgmtManageContacts.verifyMandatoryPhoneNumberError();
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            rgmtManageContacts.verifyMandatoryPhoneNumberError();
            rgmtManageContacts.verifyMandatoryIdTypeError();
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            rgmtManageContacts.verifyMandatoryEmailAddressError();
            rgmtManageContacts.verifyMandatoryPhoneNumberError();
        }
    }

    @Override
    public void enterContactProvince(String provinceName) throws Exception {
        WebElement provinceNameInput = takeover.getElementFromModal(provinceInputFieldXpath, AutomationData.WAIT_TIME_60S);
        provinceNameInput.clear();
        provinceNameInput.sendKeys(provinceName);
        rgmtContacts.setContactAddress(String.format("%s,%s", rgmtContacts.getContactAddress(), provinceName));
    }

    public void enterPhoneNumber(String phoneNumber) throws Exception {
        WebElement provinceNameInput = takeover.getElementFromModal(phoneNumberInputXpath, AutomationData.WAIT_TIME_60S);
        provinceNameInput.clear();
        provinceNameInput.sendKeys(phoneNumber);
        rgmtContacts.setPhoneNumber(phoneNumber);
    }

    public void enterTaxRegistrationNumber(String taxRegistrationNumber) throws Exception {
        WebElement taxRegistrationNumberInput = takeover.getElementFromModal(TaxRegistrationNumberInputXpath, AutomationData.WAIT_TIME_60S);
        taxRegistrationNumberInput.sendKeys(taxRegistrationNumber);
        rgmtContacts.setTaxRegistrationNumber(taxRegistrationNumber);
    }

    public void selectReceiverIDType(String iDType) throws Exception {
        WebElement selectIDType = findElementBy(selectDropDownIDTypeXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(iDType , selectIDType);
        rgmtContacts.setIDType(iDType);
    }

    public void selectReceiverCountry(String countryName) throws Exception {
        WebElement selectCountry = findElementBy(usCountryValueXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(countryName , selectCountry);
    }

    public void selectReceiverAccountType(String accountType) throws Exception {
        WebElement selectAccountType = findElementBy(selectDropDownAccountTypeXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(accountType , selectAccountType);
        rgmtContacts.setAccountType(accountType);
    }

    public void selectBankName(String bankName) throws Exception {
        WebElement selectBank = findElementBy(selectDropDownBankNameXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(bankName , selectBank);
        rgmtContacts.setReceiverBankName(bankName);
    }

    public void selectBankLocation(String bankLocation) throws Exception {
        WebElement selectLocation = findElementBy(selectDropDownLocationXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(bankLocation , selectLocation);
        rgmtContacts.setReceiverBankLocation(bankLocation);
    }

    public void selectBranchName(String branchName) throws Exception {
        WebElement selectBranch = findElementBy(selectDropDownBranchNameXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(branchName , selectBranch);
        rgmtContacts.setReceiverBranchName(branchName);
    }

    public void selectRelationshipToContact(String relationship) throws Exception {
        WebElement selectRelationship = findElementBy(selectRelationshipToContactXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(relationship , selectRelationship);
        rgmtContacts.setRelationshipToContact(relationship);
    }

    public void selectRelationshipInDropDown(int index) throws Exception {
        Select selectRelationship = new Select(findElementBy(selectRelationshipToContactXpath));
        selectRelationship.selectByIndex(index);
        String[] displayedRelationShipTxt = selectRelationship.getFirstSelectedOption().getAttribute("innerText").split(" ");
        rgmtContacts.setRelationshipToContact(displayedRelationShipTxt[0]);
        Logger.logComment("displayedRelationShipTxt: " + displayedRelationShipTxt[0]);
    }

    public void selectSenderIDType(String idType) throws Exception {
        WebElement selectIdType = findElementBy(selectSenderIDTypeXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(idType , selectIdType);
        rgmtContacts.setSenderIDType(idType);
    }

    public void selectSenderIDIssuingCountry(String issuingCountry) throws Exception {
        WebElement selectIssuingCountry = findElementBy(selectSenderIDIssuingCountryXpath);
        common.selectValidateMenuAndClickOnOptionVisibleTextSelectElement(issuingCountry , selectIssuingCountry);
        rgmtContacts.setSenderIDIssuingCountry(issuingCountry);
    }

    public void selectSenderIDIssuingCountryInDropDown(int index) throws Exception {
        Select selectIssuingCountry = new Select(findElementBy(selectSenderIDIssuingCountryXpath));
        selectIssuingCountry.selectByIndex(index);
        String[] displayedIssuingCountryTxt = selectIssuingCountry.getFirstSelectedOption().getAttribute("innerText").split(" ");
        rgmtContacts.setSenderIDIssuingCountry(displayedIssuingCountryTxt[0]);
        Logger.logComment("displayedIssuingCountryTxt: " + displayedIssuingCountryTxt[0]);
    }

    @Override
    public void enterContactPostalCode(String postalCode) throws Exception {
        WebElement postalCodeNameInput = takeover.getElementFromModal(postalCodeInputFieldXpath, AutomationData.WAIT_TIME_60S);
        postalCodeNameInput.clear();
        postalCodeNameInput.sendKeys(postalCode);
        rgmtContacts.setContactPostalCode(postalCode);
    }

    @Override
    public void verifySpecialCharFirstNameInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactFirstNameXpath);
        scrollToElement(new ByChained(contactFirstNameXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharFirstNameErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifySpecialCharMiddleNameInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactMiddleNameXpath);
        scrollToElement(new ByChained(contactMiddleNameXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharMiddleNameErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifySpecialCharLastNameInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactLastNameXpath);
        scrollToElement(new ByChained(contactLastNameXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharLastNameErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifySpecialCharAddressLine1InLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactAddressLine1Xpath);
        scrollToElement(new ByChained(contactAddressLine1Xpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharAddressLine1Err));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifySpecialCharAddressLine2InLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactAddressLine2Xpath);
        scrollToElement(new ByChained(contactAddressLine2Xpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharAddressLine2Err));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifySpecialCharCityInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactCityXpath);
        scrollToElement(new ByChained(contactCityXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharCityErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifySpecialCharStateInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactStateXpath);
        scrollToElement(new ByChained(contactStateXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharStateErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifySpecialCharPostalCodeInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactPostalCodeXpath);
        scrollToElement(new ByChained(contactPostalCodeXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharPostalCodeErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void removeAllNonRequired() throws Exception {
        ElementInLineErrors middleNameInput = new ElementInLineErrors(contactMiddleNameXpath);
        middleNameInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        middleNameInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors addressLine2Input = new ElementInLineErrors(contactAddressLine2Xpath);
        addressLine2Input.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        addressLine2Input.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors provinceNameInput = new ElementInLineErrors(contactStateXpath);
        provinceNameInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        provinceNameInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors postalCodeNameInput = new ElementInLineErrors(contactPostalCodeXpath);
        postalCodeNameInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        postalCodeNameInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyStep3PageAddContact(boolean isSWIFTCode) throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtContactBankingInfo);
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep3);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
        if (isSWIFTCode) { takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
        }else{ takeOverLabel.add(LocaleWeb.RGMT.rgmtIFSCCode);}
        takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHeadsUp);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtStep3HeadsUpText);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    public void verifyStep3PageAddContact() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep3);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        String countryName = rgmtContacts.getCountryName();
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtIFSCCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
            takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)) || ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryVietnam)))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
            takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtABNNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
            takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUK)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPoland)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryAustria)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryNetherland)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryGermany))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtIBANCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
            takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBankNameAddContact);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtLocationAddContact);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBranchNameAddContact);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
            takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryHongkong)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtClearingCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
            takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBankingCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
            takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryRussia)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtNationalCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
            takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        }
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHeadsUp);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtStep3HeadsUpText);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }
    public void verifyStep3PageBankDetailsAddContact(String countryName) throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtContactBankingInfo);
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep3);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtIFSCCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)) || ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryVietnam)))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtABNNumber);
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUK)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPoland)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryAustria)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryNetherland)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryGermany))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtIBANCode);
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBankNameAddContact);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtLocationAddContact);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBranchNameAddContact);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryHongkong)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtClearingCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBankingCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryRussia)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtNationalCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        }
        takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHeadsUp);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtStep3HeadsUpText);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyMandatoryIFSCCodeError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactIFSCCodeXpath);
        scrollToElement(new ByChained(contactIFSCCodeXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtIFSCCodeRequiredErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyMandatoryAccountNumberError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactAccountNumberXpath);
        scrollToElement(new ByChained(contactAccountNumberXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtAccountNumberRequiredErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void enterContactIFSCCode(String IFSCCode) throws Exception {
        WebElement IFSCCodeInput = takeover.getElementFromModal(IFSCCodeInputFieldXpath, AutomationData.WAIT_TIME_60S);
        IFSCCodeInput.clear();
        IFSCCodeInput.sendKeys(IFSCCode);
        rgmtContacts.setBankCode(IFSCCode);
    }

    public void enterBankInfo() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        Boolean bmoHarrisData = false;
        if (countryName.contains(LocaleWeb.RGMT.rgmtBMOHarris)){
            countryName = countryName.replace(LocaleWeb.RGMT.rgmtBMOHarris,"");
            bmoHarrisData = true;
        }
        String[] countryInfo = null;
        String accountType = null;
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectIndia).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
            rgmtManageContacts.enterContactAccountNumber(countryInfo[1]);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUganda).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
            rgmtManageContacts.enterContactAccountNumber(countryInfo[1]);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectEgypt).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
            rgmtManageContacts.enterContactAccountNumber(countryInfo[1]);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectPhilippines).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
            rgmtManageContacts.enterContactAccountNumber(countryInfo[1]);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryVietnam)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectVietnam).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
            rgmtManageContacts.enterContactAccountNumber(countryInfo[1]);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)){
            if (bmoHarrisData){countryInfo = AutomationData.getCountryBankInfo((LocaleWeb.RGMT.rgmtSelectUnitedStates.replace(" ","")+"-"+LocaleWeb.RGMT.rgmtBMOHarris.trim())).split("/");}
            else{countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUnitedStates.replace(" ","")).split("/");}
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
            rgmtManageContacts.enterContactAccountNumber(countryInfo[1]);
            accountType = countryInfo[3];
            if (LocaleBase.isFrench()) {accountType = findAccountType(accountType);}
            rgmtManageContacts.selectReceiverAccountType(accountType);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryHongkong)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectHongKong.replace(" ","")).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
            rgmtManageContacts.enterContactAccountNumber(countryInfo[1]);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectKorea).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
            rgmtManageContacts.enterContactAccountNumber(countryInfo[1]);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectBangladesh).split("/");
            rgmtManageContacts.selectBankName(countryInfo[2]);
            rgmtManageContacts.selectBankLocation(countryInfo[3]);
            rgmtManageContacts.selectBranchName(countryInfo[4]);
            rgmtManageContacts.enterBankAccountNumber(countryInfo[1]);
            rgmtContacts.setBankCode(countryInfo[5]);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectSriLanka.replace(" ","")).split("/");
            rgmtManageContacts.selectBankName(countryInfo[2]);
            rgmtManageContacts.selectBankLocation(countryInfo[3]);
            rgmtManageContacts.selectBranchName(countryInfo[4]);
            rgmtManageContacts.enterBankAccountNumber(countryInfo[1]);
            rgmtContacts.setBankCode(countryInfo[5]);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectJamaica).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
            rgmtManageContacts.enterContactAccountNumber(countryInfo[1]);
            rgmtManageContacts.enterBranchCode(countryInfo[4]);
            accountType = countryInfo[3];
            if (LocaleBase.isFrench()) {accountType = findAccountType(accountType);}
            rgmtManageContacts.selectReceiverAccountType(accountType);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUK)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectUnitedKingdom.replace(" ","")).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPoland)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectPoland).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryGermany)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectGermany).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryAustria)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectAustria).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryNetherland)){
            countryInfo = AutomationData.getCountryBankInfo(LocaleWeb.RGMT.rgmtSelectNetherland).split("/");
            rgmtManageContacts.enterContactIFSCCode(countryInfo[2]);
            rgmtManageContacts.clickOnVerifyButton();
        }
    }

    public void enterSenderInfo() throws Exception {
        String countryName = rgmtContacts.getCountryName();
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryThailand)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMoroco))) {
            rgmtManageContacts.selectSenderIDType(LocaleWeb.RGMT.rgmtPassport);
            rgmtManageContacts.selectSenderIDIssuingCountryInDropDown(3);
            rgmtManageContacts.enterSenderIDExpirationDate(LocaleWeb.RGMT.rgmtIDExipirationDate);
            Faker faker = AutomationData.getFakeData();
            rgmtManageContacts.enterSenderIDNumber(faker.number().digits(10));
            rgmtManageContacts.clickOnContinueButtonOnTakeOver();
        }
    }

    @Override
    public void enterContactAccountNumber(String accountNumber) throws Exception {
        WebElement accountNumberInput = takeover.getElementFromModal(accountNumberInputFieldXpath, AutomationData.WAIT_TIME_60S);
        accountNumberInput.clear();
        accountNumberInput.sendKeys(accountNumber);
        rgmtContacts.setBankAccountNumber(accountNumber);
    }

    public void enterBankAccountNumber(String bankAccountNumber) throws Exception {
        WebElement accountNumberInput = takeover.getElementFromModal(bankAccountNumberInputFieldXpath, AutomationData.WAIT_TIME_60S);
        accountNumberInput.clear();
        accountNumberInput.sendKeys(bankAccountNumber);
        rgmtContacts.setBankAccountNumber(bankAccountNumber);
    }

    @Override
    public void verifySpecialCharIFSCCodeInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactIFSCCodeXpath);
        scrollToElement(new ByChained(contactIFSCCodeXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharIFSCCodeVerifyErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifySpecialCharAccountNumberInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactAccountNumberXpath);
        scrollToElement(new ByChained(contactAccountNumberXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharAccountNumberErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    public void verifySpecialCharMailAddressInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(emailAddressFieldXpath);
        scrollToElement(new ByChained(emailAddressFieldXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharMailAddressErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    public void verifySpecialCharPhoneNumberInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(phoneNumberXpath);
        scrollToElement(new ByChained(phoneNumberXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharPhoneNumerErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    public void verifySpecialCharTaxRegistrationNumberInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(TaxRegistrationNumberXpath);
        scrollToElement(new ByChained(TaxRegistrationNumberXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharTaxRegistrationNumberErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyAfterSpecialCharIFSCCodeInLineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactIFSCCodeXpath);
        scrollToElement(new ByChained(contactIFSCCodeXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtSpecialCharIFSCCodeErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void clickOnVerifyButton() throws Exception {
        waitForElementToPresentAndDisplayed(verifyButtonXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(verifyButtonXpath);
    }

    @Override
    public void verifyWrongIFSCCodeInlineError() throws Exception {
        ElementInLineErrors fromDropDown = new ElementInLineErrors(contactIFSCCodeXpath);
        scrollToElement(new ByChained(contactIFSCCodeXpath, GlobalsWeb.inLineErrors));
        List<String> errorTabText = new ArrayList<>(Collections.singletonList(LocaleWeb.RGMT.rgmtIFSCCodeValidErr));
        fromDropDown.assertInLineErrors(GlobalsWeb.inLineErrors, 1, errorTabText, AutomationData.WAIT_TIME_20S, String.format("Validate no errors lines are '%s' and text expected '%s'", 1, errorTabText));
    }

    @Override
    public void verifyStep4Page(boolean isSWIFTCode, boolean isPostalCode) throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_90S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtReviewAndConfirm);
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep4);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYourContact);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYourContactBankingInfo);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFirstName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtMiddleName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtLastName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine1);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine2);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtCityTown);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtState);
        if (isSWIFTCode) {
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
        }else
            takeOverLabel.add(LocaleWeb.RGMT.rgmtIFSCCode);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtBankInformation);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtDestinationCountry);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            try {
                Assert.assertTrue(replaceNBSP(formContent).contains(replaceNBSP(label)), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        String contactFirstName = findElementBy(verifyingContactFirstNameVerifyingXpath).getAttribute("innerText");
        String contactLastName = findElementBy(verifyingContactLastNameVerifyingXpath).getAttribute("innerText");
        String destinationCountry = findElementBy(verifyingDestinationCountryVerifyingXpath).getAttribute("innerText");
        String contactAddress = findElementBy(By.xpath(String.format(verifyingContactAddressVerifyingXpath,replaceNBSP(LocaleWeb.RGMT.rgmtAddressLine1)))).getAttribute("innerText");
        String contactCity = findElementBy(verifyingContactCityVerifyingXpath).getAttribute("innerText");
        String bankInfo = findElementBy(verifyingBankingInfoXpath).getAttribute("innerText");
        Assert.assertTrue(rgmtContacts.getContactName().contains(contactFirstName + " " + contactLastName),
                String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getContactName(), contactFirstName + " " + contactLastName));
        Assert.assertTrue(rgmtContacts.getContactAddress().replaceAll(",", "").contains(contactAddress + contactCity),
                String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getContactAddress().replaceAll(",", ""), contactAddress + contactCity));
        Assert.assertTrue(rgmtContacts.getCountryName().contains(destinationCountry),
                String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getCountryName(), destinationCountry));
        Assert.assertTrue(bankInfo.contains(rgmtContacts.getBankCode()),
                String.format("'%s' expected Txt not matching actual '%s'", bankInfo, rgmtContacts.getBankCode()));
        Assert.assertTrue(bankInfo.contains(rgmtContacts.getBankAccountNumber()),
                String.format("'%s' expected Txt not matching actual '%s'", bankInfo, rgmtContacts.getBankAccountNumber()));
        Map<String,String> bankMap = BOS_getBankDetails.getRGMTBankDetails();
        String bankInformation = findElementBy(verifyingBankingInfoXpath).getText();
        String branchAddressAPI = bankMap.get(Key.rgmtAddressOne);
        String cityAPI = bankMap.get(Key.rgmtCity);
        String provinceAPI = bankMap.get(Key.rgmtStateProvinceRegion);
        String postalCodeAPI = bankMap.get(Key.rgmtPostalCode);
        String countryAPI = bankMap.get(Key.rgmtCountry);
        Assert.assertTrue(bankInformation.contains(branchAddressAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, branchAddressAPI));
        Assert.assertTrue(bankInformation.contains(cityAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, cityAPI));
        Assert.assertTrue(bankInformation.contains(provinceAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, provinceAPI));
        if(isPostalCode)
            Assert.assertTrue(bankInformation.contains(postalCodeAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, postalCodeAPI));
        Assert.assertTrue(bankInformation.contains(countryAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, countryAPI));
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    public void verifyStep4PageForCountry(String countryName) throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtReviewAndConfirm);
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep4);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYourContact);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYourContactBankingInfo);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFirstName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtMiddleName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtLastName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine1);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine2);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtCityTown);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtState);
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtIFSCCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)) || ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryVietnam)))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)){ takeOverLabel.add(LocaleWeb.RGMT.rgmtABNNumber); }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUK)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPoland)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryAustria)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryNetherland)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryGermany))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtIBANCode);
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBankNameAddContact);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtLocationAddContact);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBranchNameAddContact);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){ takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode); }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryHongkong)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtClearingCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBankingCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryRussia)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtNationalCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        takeOverLabel.add(LocaleWeb.RGMT.rgmtBankInformation);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtDestinationCountry);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            try {
                Assert.assertTrue(replaceNBSP(formContent).contains(replaceNBSP(label)), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        String contactFirstName = findElementBy(verifyingContactFirstNameVerifyingXpath).getAttribute("innerText");
        String contactLastName = findElementBy(verifyingContactLastNameVerifyingXpath).getAttribute("innerText");
        String destinationCountry = findElementBy(verifyingDestinationCountryVerifyingXpath).getAttribute("innerText");
        String contactAddress = findElementBy(By.xpath(String.format(verifyingContactAddressVerifyingXpath,replaceNBSP(LocaleWeb.RGMT.rgmtAddressLine1)))).getAttribute("innerText");
        String contactCity = findElementBy(verifyingContactCityVerifyingXpath).getAttribute("innerText");
        String bankInfo = findElementBy(verifyingBankingInfoXpath).getAttribute("innerText");
        Assert.assertTrue(rgmtContacts.getContactName().contains(contactFirstName + " " + contactLastName),
                String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getContactName(), contactFirstName + " " + contactLastName));
        Assert.assertTrue(rgmtContacts.getContactAddress().replaceAll(",", "").contains(contactAddress + contactCity),
                String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getContactAddress().replaceAll(",", ""), contactAddress + contactCity));
        Assert.assertTrue(rgmtContacts.getCountryName().contains(destinationCountry),
                String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getCountryName(), destinationCountry));
        Assert.assertTrue(bankInfo.contains(rgmtContacts.getBankCode()),
                String.format("'%s' expected Txt not matching actual '%s'", bankInfo, rgmtContacts.getBankCode()));
        Assert.assertTrue(bankInfo.contains(rgmtContacts.getBankAccountNumber()),
                String.format("'%s' expected Txt not matching actual '%s'", bankInfo, rgmtContacts.getBankAccountNumber()));
        Map<String,String> bankMap = BOS_getBankDetails.getRGMTBankDetails();
        String bankInformation = findElementBy(verifyingBankingInfoXpath).getText();
        String branchAddressAPI = bankMap.get(Key.rgmtAddressOne);
        String cityAPI = bankMap.get(Key.rgmtCity);
        String provinceAPI = bankMap.get(Key.rgmtStateProvinceRegion);
        String postalCodeAPI = bankMap.get(Key.rgmtPostalCode);
        String countryAPI = bankMap.get(Key.rgmtCountry);
        Assert.assertTrue(bankInformation.contains(branchAddressAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, branchAddressAPI));
        Assert.assertTrue(bankInformation.contains(cityAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, cityAPI));
        Assert.assertTrue(bankInformation.contains(provinceAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, provinceAPI));
        if (!(postalCodeAPI == null)) {
            Assert.assertTrue(bankInformation.contains(postalCodeAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, postalCodeAPI));
        }
        Assert.assertTrue(bankInformation.contains(countryAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, countryAPI));
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    public void verifyStep4PageInAddContactFlow() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtReviewAndConfirm);
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep4);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        String countryName = rgmtContacts.getCountryName();
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYourContact);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYourContactBankingInfo);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFirstName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtMiddleName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtLastName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine1);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine2);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtCityTown);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtState);
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtIFSCCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)) {
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverRelationship);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)) || ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryVietnam)))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtABNNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUK)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPoland)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryAustria)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryNetherland)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryGermany))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtIBANCode);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBSBankingCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBSBankingCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverIdType);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryHongkong)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtClearingCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverEmailAddress);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverRelationship);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtBankingCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryRussia)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtNationalCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMexico)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtSWIFTCode);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
        }
        takeOverLabel.add(LocaleWeb.RGMT.rgmtBankInformation);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtDestinationCountry);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            try {
                Assert.assertTrue(replaceNBSP(formContent.toUpperCase()).contains(replaceNBSP(label.toUpperCase())), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        String contactFirstName = findElementBy(verifyingContactFirstNameVerifyingXpath).getAttribute("innerText");
        String contactLastName = findElementBy(verifyingContactLastNameVerifyingXpath).getAttribute("innerText");
        String destinationCountry = findElementBy(verifyingDestinationCountryVerifyingXpath).getAttribute("innerText");
        String contactAddress = findElementBy(By.xpath(String.format(verifyingContactAddressVerifyingXpath,replaceNBSP(LocaleWeb.RGMT.rgmtAddressLine1)))).getAttribute("innerText");
        String contactCity = findElementBy(verifyingContactCityVerifyingXpath).getAttribute("innerText");
        String bankInfo = findElementBy(verifyingBankingInfoXpath).getAttribute("innerText");
        Assert.assertTrue(rgmtContacts.getContactName().contains(contactFirstName + " " + contactLastName),
                String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getContactName(), contactFirstName + " " + contactLastName));
        Assert.assertTrue(rgmtContacts.getContactAddress().replaceAll(",", "").contains(contactAddress + contactCity),
                String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getContactAddress().replaceAll(",", ""), contactAddress + contactCity));
        String contactMailAddress = null;
        String contactPhoneNumber = null;
        String contactRelationship = null;
        String contactIDType = null;
        String contactTaxRegistrationNumber = null;
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){
            contactPhoneNumber = findElementBy(verifyingContactPhoneNumberVerifyingXpath).getAttribute("innerText");
            contactRelationship = findElementBy(verifyingContactRelationshipVerifyingXpath).getAttribute("innerText");
        }
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMexico)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))){
            contactPhoneNumber = findElementBy(verifyingContactPhoneNumberVerifyingXpath).getAttribute("innerText");
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            contactPhoneNumber = findElementBy(verifyingContactPhoneNumberVerifyingXpath).getAttribute("innerText");
            contactIDType = findElementBy(verifyingContactIDTypeVerifyingXpath).getAttribute("innerText");
            contactTaxRegistrationNumber = findElementBy(verifyingContactTaxRegistrationNumberVerifyingXpath).getAttribute("innerText");
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            contactMailAddress = findElementBy(verifyingContactMailAddressVerifyingXpath).getAttribute("innerText");
            contactPhoneNumber = findElementBy(verifyingContactPhoneNumberVerifyingXpath).getAttribute("innerText");
            contactRelationship = findElementBy(verifyingContactRelationshipVerifyingXpath).getAttribute("innerText");
        }
        if (!(contactMailAddress == null)){
            Assert.assertTrue(rgmtContacts.getEmailAddress().equalsIgnoreCase(contactMailAddress),
                    String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getEmailAddress(), contactMailAddress)); }
        if (!(contactPhoneNumber == null)){
            Assert.assertTrue(rgmtContacts.getPhoneNumber().equalsIgnoreCase(contactPhoneNumber),
                    String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getPhoneNumber(), contactPhoneNumber));  }
        if (!(contactRelationship == null)){
            Assert.assertTrue(rgmtContacts.getRelationshipToContact().equalsIgnoreCase(contactRelationship),
                    String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getRelationshipToContact(), contactRelationship));  }
        if (!(contactIDType == null)){
            Assert.assertTrue(rgmtContacts.getIDType().equalsIgnoreCase(contactIDType),
                    String.format("'%s' expected Txt not matching actual '%s'", bankInfo, contactIDType));  }
        if (!(contactTaxRegistrationNumber == null)){
            Assert.assertTrue(rgmtContacts.getTaxRegistrationNumber().equalsIgnoreCase(contactTaxRegistrationNumber),
                    String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getTaxRegistrationNumber(), contactTaxRegistrationNumber));   }
        if (!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea))){
            Assert.assertTrue(rgmtContacts.getCountryName().contains(destinationCountry),String.format("'%s' expected Txt not matching actual '%s'", rgmtContacts.getCountryName(), destinationCountry));
        }
        if ((!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))) && (!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)))) {
            Assert.assertTrue(bankInfo.contains(rgmtContacts.getBankCode()),
                    String.format("'%s' expected Txt not matching actual '%s'", bankInfo, rgmtContacts.getBankCode()));
        }
        if (!(rgmtContacts.getBankAccountNumber() == null)){
            Assert.assertTrue(bankInfo.contains(rgmtContacts.getBankAccountNumber()),
                    String.format("'%s' expected Txt not matching actual '%s'", bankInfo, rgmtContacts.getBankAccountNumber()));}
        String bankInformation = findElementBy(verifyingBankingInfoXpath).getText();
        if (!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS))) {
            if ((!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))) && (!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)))) {
                Map<String, String> bankMap = BOS_getBankDetails.getRGMTBankDetails();
                String branchAddressAPI = bankMap.get(Key.rgmtAddressOne);
                String cityAPI = bankMap.get(Key.rgmtCity);
                String provinceAPI = bankMap.get(Key.rgmtStateProvinceRegion);
                String postalCodeAPI = bankMap.get(Key.rgmtPostalCode);
                String countryAPI = bankMap.get(Key.rgmtCountry);
                if (!(branchAddressAPI == null)) {
                    Assert.assertTrue(bankInformation.contains(branchAddressAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, branchAddressAPI));
                }
                if (!(cityAPI == null)) {
                    Assert.assertTrue(bankInformation.contains(cityAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, cityAPI));
                }
                if (!(provinceAPI == null)) {
                    Assert.assertTrue(bankInformation.contains(provinceAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, provinceAPI));
                }
                if (!(postalCodeAPI == null)) {
                    Assert.assertTrue(bankInformation.contains(postalCodeAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, postalCodeAPI));
                }
                if (!(countryAPI == null)) {
                    Assert.assertTrue(bankInformation.contains(countryAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, countryAPI));
                }
            } else {
                String bankName = rgmtContacts.getReceiverBankName();
                String accountNumber = rgmtContacts.getBankAccountNumber();
                Assert.assertTrue(bankInformation.contains(bankName), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, bankName));
                Assert.assertTrue(bankInformation.contains(accountNumber), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, accountNumber));
            }
        }
        else {
            String accountNumber = rgmtContacts.getBankAccountNumber();
            String bankCode = rgmtContacts.getBankCode();
            Assert.assertTrue(bankInformation.contains(accountNumber), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, accountNumber));
            Assert.assertTrue(bankInformation.contains(bankCode), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, bankCode));
        }
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void resetContactInfoData() throws Exception {
        rgmtContacts.resetNameAndAddress();
    }

    @Override
    public void resetBankInfoData() throws Exception {
        rgmtContacts.resetIFSCAndAccountNumber();
    }

    @Override
    public void verifyBankInfo(boolean isPostalCode) throws Exception {
        String countryName = rgmtContacts.getCountryName();
        if ((!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))) && (!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka)))) {
            Map<String, String> bankMap = BOS_getBankDetails.getRGMTBankDetails();
            String bankNameUI = findElementBy(verifyingBankNameXpath).getText();
            rgmtContacts.setBankName(bankNameUI);
            String bankNameAPI = bankMap.get(Key.rgmtInstitutionTitle);
            bankNameAPI = bankNameAPI.replace(LocaleWeb.RGMT.rgmtNationalAssociation,"");
            Assert.assertTrue(bankNameUI.contains(bankNameAPI), String.format("'%s' expected label not seen in actual content '%s'", bankNameUI, bankNameAPI));
            if (!(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS))) {
                String branchNameAPI = bankMap.get(Key.rgmtBranch);
                String branchAddressAPI = bankMap.get(Key.rgmtAddressOne);
                String cityAPI = bankMap.get(Key.rgmtCity);
                String provinceAPI = bankMap.get(Key.rgmtStateProvinceRegion);
                String postalCodeAPI = bankMap.get(Key.rgmtPostalCode);
                String countryAPI = bankMap.get(Key.rgmtCountry);
                if (!(branchNameAPI == null)){
                    String branchNameUI = null;
                    if ( (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryVietnam)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUK)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryThailand)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySouthAfrica)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryNetherland)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryGermany)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryEgypt)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryAustria)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea))){
                        branchNameUI = findElementBy(verifyingBranchNameSubXpath).getText();
                    }else{branchNameUI = findElementBy(verifyingBranchNameXpath).getText();}
                    Assert.assertTrue(branchNameUI.contains(branchNameAPI), String.format("'%s' expected label not seen in actual content '%s'", branchNameUI, branchNameAPI));
                }
                String branchAddressUI = null;
                if (!(branchAddressAPI == null)) {
                    if ( (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryVietnam)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUK)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUganda)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryThailand)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySouthAfrica)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryGermany)) ||(countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea))){
                        branchAddressUI = findElementBy( verifyingBranchAddressSubXpath).getText();
                    } else {branchAddressUI = findElementBy(verifyingBranchAddressXpath).getText();}
                    Assert.assertTrue(branchAddressUI.contains(branchAddressAPI), String.format("'%s' expected label not seen in actual content '%s'", branchAddressUI, branchAddressAPI));
                }
                if (!(cityAPI == null)) {
                    Assert.assertTrue(branchAddressUI.contains(cityAPI), String.format("'%s' expected label not seen in actual content '%s'", branchAddressUI, cityAPI));
                }
                if (!(provinceAPI == null)) {
                    Assert.assertTrue(branchAddressUI.contains(provinceAPI), String.format("'%s' expected label not seen in actual content '%s'", branchAddressUI, provinceAPI));
                }
                if (isPostalCode)
                    Assert.assertTrue(branchAddressUI.contains(postalCodeAPI), String.format("'%s' expected label not seen in actual content '%s'", branchAddressUI, postalCodeAPI));
                if (!(countryAPI == null)) {
                    Assert.assertTrue(branchAddressUI.contains(countryAPI), String.format("'%s' expected label not seen in actual content '%s'", branchAddressUI, countryAPI));
                }
            }
        }
    }

    @Override
    public void verifyStep5Page() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtAddAContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formStep = takeover.getModalTileOrBodyText(rgmtStepTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverStep = new ArrayList<>();
        takeOverStep.add(LocaleWeb.RGMT.rgmtConfirmation);
        takeOverStep.add(LocaleWeb.RGMT.rgmtStep5);
        takeOverStep.forEach(step -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", step));
            Assert.assertTrue(formStep.contains(step), String.format("'%s' expected label not seen in actual content '%s'", step, formStep));
        });
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddedContactText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtNowSendMoneyText);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        String contactName = findElementBy(verifyingContactNameXpath).getAttribute("innerText");
        List<JSONObject> rgmtContactName = rgmtContacts.getAddedStatusTransactions();
        String expRecipientName = null;
        expRecipientName = (String) rgmtContactName.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getNameKey());
        Assert.assertEquals(contactName,expRecipientName,
                String.format("'%s' expected Txt not matching actual '%s'", contactName,expRecipientName));
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(allDoneTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnAllDone() throws Exception {
        waitForElementToPresentAndDisplayed(allDoneTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(allDoneTakeOverButtonXpath);
    }

    @Override
    public void verifyViewContactPage() throws Exception {
        waitForElementToPresentAndDisplayed(viewContactTitleXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(viewContactTitleXpath, AutomationData.WAIT_TIME_60S);
        String title = findElementBy(viewContactTitleXpath).getText();
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtViewContact, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtViewContact, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = findElementBy(contentInViewContactPageXpath).getAttribute("innerText");
        ArrayList<String> contentLabel = new ArrayList<>();
        contentLabel.add(LocaleWeb.RGMT.rgmtAddressInViewContactPage);
        contentLabel.add(LocaleWeb.RGMT.rgmtBankInformation);
        contentLabel.add(LocaleWeb.RGMT.rgmtBankCodeHistoryText);
        contentLabel.add(LocaleWeb.RGMT.rgmtBankAddressInViewContactPage);
        contentLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        contentLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        String contactFullName = findElementBy(fullNameInViewContactPageXpath).getAttribute("innerText");
        String contactFullAddress = findElementBy(contactAddressInViewContactPageXpath).getAttribute("innerText");
        String bankIFSCCode = findElementBy(verifyingIFSCCodeInViewContactPageXpath).getAttribute("innerText");
        String bankAddressUI = findElementBy(verifyingBankAddressXpath).getAttribute("innerText");
        String bankAccountNumber = findElementBy(verifyingAccountNumberVerifyingXpath).getAttribute("innerText");
        String bankNameAPI = null;
        String branchAddressAPI = null;
        String cityAPI = null;
        String provinceAPI = null;
        String postalCodeAPI = null;
        String countryAPI = null;
        if ((!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountrySriLanka))) && (!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh)))) {
            Map<String,String> bankMap = BOS_getBankDetails.getRGMTBankDetails();
            bankNameAPI = bankMap.get(Key.rgmtInstitutionTitle);
            branchAddressAPI = bankMap.get(Key.rgmtAddressOne);
            cityAPI = bankMap.get(Key.rgmtCity);
            provinceAPI = bankMap.get(Key.rgmtStateProvinceRegion);
            postalCodeAPI = bankMap.get(Key.rgmtPostalCode);
            countryAPI = bankMap.get(Key.rgmtCountry);
        }
        List<JSONObject> rgmtContactList = rgmtContacts.getAddedStatusTransactions();
        String expContactName = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getNameKey());
        String expFullAddress =null;
        if (!(countryAPI == null)) {
            if (countryAPI.equalsIgnoreCase(LocaleWeb.RGMT.rgmtSelectIndia)){countryAPI=LocaleWeb.RGMT.rgmtCountryIndia;}
            expFullAddress = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getAddressKey()) + "," + countryAPI;
        } else{
            expFullAddress = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getAddressKey());
        }
        String expIFSCCode = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getIFSCKey());
        String expAccountNumber = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getAccountNumberKey());
        if (!(bankNameAPI == null)) {
            Assert.assertTrue(bankAddressUI.contains(bankNameAPI), String.format("'%s' expected label not seen in actual content '%s'", bankAddressUI, bankNameAPI));
        }
        if (!(rgmtContacts.getCountryName().equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryUS))) {
            if (!(branchAddressAPI == null)) {
                Assert.assertTrue(bankAddressUI.contains(branchAddressAPI), String.format("'%s' expected label not seen in actual content '%s'", bankAddressUI, branchAddressAPI));
            }
            if (!(cityAPI == null)) {
                Assert.assertTrue(bankAddressUI.contains(cityAPI), String.format("'%s' expected label not seen in actual content '%s'", bankAddressUI, cityAPI));
            }
            if (!(provinceAPI == null)) {
                Assert.assertTrue(bankAddressUI.contains(provinceAPI), String.format("'%s' expected label not seen in actual content '%s'", bankAddressUI, provinceAPI));
            }
            if (!(postalCodeAPI == null)) {
                Assert.assertTrue(bankAddressUI.contains(postalCodeAPI), String.format("'%s' expected label not seen in actual content '%s'", bankAddressUI, postalCodeAPI));
            }
            if (!(rgmtContacts.getCountryName().equalsIgnoreCase("Korea"))) {
                if (!(countryAPI == null)) {
                    if (countryAPI.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryIndia)){countryAPI=LocaleWeb.RGMT.rgmtSelectIndia;}
                    Assert.assertTrue(bankAddressUI.contains(countryAPI), String.format("'%s' expected label not seen in actual content '%s'", bankAddressUI, countryAPI));
                }
            }
            Assert.assertTrue(contactFullAddress.replaceAll(" ", "").contains(expFullAddress.replaceAll(" ", "")),
                    String.format("'%s' expected Txt not matching actual '%s'", contactFullAddress.replaceAll(" ", ""),expFullAddress.replaceAll(" ", "")));
        }
        Assert.assertTrue(contactFullName.contains(expContactName),
                String.format("'%s' expected Txt not matching actual '%s'", contactFullName,expContactName));
        Assert.assertTrue(bankIFSCCode.contains(expIFSCCode),
                String.format("'%s' expected Txt not matching actual '%s'", bankIFSCCode,expIFSCCode));
        String countryCode = BOS_retrieveRDMDataset.getCountryCodeFromName(rgmtContacts.getCountryName());
        String recipientBankIdType = BOS_retrieveRDMDataset.getRDMDatasetCountryCodeBase().get(countryCode).get(BOS_Base.Key.rgmtBankIdType);
        if ((recipientBankIdType.equalsIgnoreCase("IBAN"))){expAccountNumber = expIFSCCode;}
        Assert.assertTrue(bankAccountNumber.contains(expAccountNumber),
                String.format("'%s' expected Txt not matching actual '%s'", bankAccountNumber,expAccountNumber));
        waitForElementToPresentAndDisplayed(editButtonInViewContactPageXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(deleteContactButtonInViewContactPageXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnManageContacts() throws Exception {
        waitForElementToPresentAndDisplayed(manageContactsLinkXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(manageContactsLinkXpath);
    }

    public void clickOnManageContactsLink() throws Exception {
        waitForElementToPresentAndDisplayed(manageContactsViewContactPageLinkXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(manageContactsViewContactPageLinkXpath);
    }

    @Override
    public void searchAndClickOnDetails() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(RGMTManageContactsTableXpath, AutomationData.WAIT_TIME_90S);
        waitForAnElementPresenceToBeLocatedBy(RGMTManageContactsTableRowXpath, AutomationData.WAIT_TIME_90S);
        Table t = new Table.Builder(RGMTManageContactsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(RGMTManageContactsPaginationSectionXpath);
        List<JSONObject> rgmtContactList = rgmtContacts.getAddedStatusTransactions();
        String recipientName = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getNameKey());
        String bankName = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getBankKey());
        String countryName = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getCountryKey());
        ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.RGMT.rgmtContactLabel, recipientName);
        if (bankName == null) {
            bankName = rgmtContacts.getReceiverBankName();
            valueToSearch.put(LocaleWeb.RGMT.rgmtBankNameLabel, bankName);
        } else{valueToSearch.put(LocaleWeb.RGMT.rgmtBankNameLabel, bankName);}
        valueToSearch.put(LocaleWeb.RGMT.rgmtCountryLabel, countryName);
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertTrue(rowNumberToClick > 0, String.format("'%s' Search record not found in the table", valueToSearch));
        Map<String, WebElement> expectedHdrWebElemMap = t.getTableRowElements(rowNumberToClick);
        //Details Link
        expectedHdrWebElemMap.get(LocaleWeb.RGMT.rgmtManageLabel.toLowerCase()).click();
    }

    @Override
    public void verifyStep1PageInEditContact() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_90S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_90S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtEditContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtEditContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactInformation);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFirstName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtMiddleName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtLastName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtContactAddress);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine1);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine2);
        takeOverLabel.add(LocaleWeb.RGMT.rgmyCity);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtState);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtPostalCode);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHeadsUp);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtStep2HeadsUpText);
        String countryName = rgmtContacts.getCountryName();
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMexico)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverIdType);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverEmailAddress);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverRelationship);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverPhoneNumber);
            takeOverLabel.add(LocaleWeb.RGMT.rgmtReceiverRelationship);
        }
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        String firstNameValue = findElementBy(editFirstNameValueXpath).getAttribute("value");
        String lastNameValue = findElementBy(editLastNameValueXpath).getAttribute("value");
        String countryValue = findElementBy(editCountryValueXpath).getAttribute("value");
        List<JSONObject> rgmtContactList = rgmtContacts.getAddedStatusTransactions();
        String expNameValue = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getNameKey());
        String expCountryValue = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getCountryKey());
        Assert.assertTrue(expNameValue.replaceAll(" ", "").contains(firstNameValue + lastNameValue), String.format("'%s' expected value not seen in actual content '%s'", expNameValue.replaceAll(" ", ""), firstNameValue + lastNameValue));
        Assert.assertEquals(expCountryValue, countryValue, String.format("'%s' expected value not seen in actual content '%s'", expCountryValue, countryValue));
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void removeAllFields() throws Exception {
        ElementInLineErrors addressLine1Input = new ElementInLineErrors(contactAddressLine1Xpath);
        addressLine1Input.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        addressLine1Input.wipeOutTextBox(inputXpath);
        addressLine1Input.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors addressLine2Input = new ElementInLineErrors(contactAddressLine2Xpath);
        addressLine2Input.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        addressLine2Input.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors cityNameInput = new ElementInLineErrors(contactCityXpath);
        cityNameInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        cityNameInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors provinceNameInput = new ElementInLineErrors(contactStateXpath);
        provinceNameInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        provinceNameInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors postalCodeNameInput = new ElementInLineErrors(contactPostalCodeXpath);
        postalCodeNameInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        postalCodeNameInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        String countryName = rgmtContacts.getCountryName();
        Faker faker = AutomationData.getFakeData();
        ElementInLineErrors phoneNumberInput = null;
        ElementInLineErrors mailAddressInput = null;
        if ((countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryMexico)) || (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryBangladesh))){
            phoneNumberInput = new ElementInLineErrors(phoneNumberXpath);
            phoneNumberInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
            phoneNumberInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryJamaica)){
            phoneNumberInput = new ElementInLineErrors(phoneNumberXpath);
            phoneNumberInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
            phoneNumberInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
            ElementInLineErrors taxRegistrationNumberInput = new ElementInLineErrors(TaxRegistrationNumberXpath);
            taxRegistrationNumberInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
            taxRegistrationNumberInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryKorea)){
            mailAddressInput = new ElementInLineErrors(emailAddressFieldXpath);
            mailAddressInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
            mailAddressInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
            phoneNumberInput = new ElementInLineErrors(phoneNumberXpath);
            phoneNumberInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
            phoneNumberInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
            rgmtManageContacts.selectRelationshipInDropDown(0);
        }
        if (countryName.equalsIgnoreCase(LocaleWeb.RGMT.rgmtCountryPhilippines)){
            phoneNumberInput = new ElementInLineErrors(phoneNumberXpath);
            phoneNumberInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
            phoneNumberInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
            rgmtManageContacts.selectRelationshipInDropDown(0);
        }
    }

    @Override
    public void verifyStep2PageInEditContact() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtEditContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtEditContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtChoosingVerify);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtIFSCCode);
        takeOverLabel.add(LocaleWeb.RGMT.verifyButtonText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAccountNumberText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtHeadsUp);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtStep3HeadsUpText);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnEditButton() throws Exception {
        waitForElementToPresentAndDisplayed(editButtonInViewContactPageXpath, AutomationData.WAIT_TIME_90S);
        common.scrollAndClickElement(editButtonInViewContactPageXpath);
    }

    @Override
    public void updateContactAddress(String existingAddress, String streetAddress) throws Exception {
        Logger.logComment(String.format("Updating Contact Name '%s'", streetAddress));
        WebElement addressInput = takeover.getElementFromModal(addressLine1InputFieldXpath, AutomationData.WAIT_TIME_60S);
        addressInput.sendKeys(streetAddress);
        rgmtContacts.updateAddressOfTransaction(existingAddress, streetAddress);
    }

    @Override
    public void updateContactCity(String existingCity, String city) throws Exception {
        Logger.logComment(String.format("Updating Contact Name '%s'", city));
        WebElement cityInput = takeover.getElementFromModal(cityInputFieldXpath, AutomationData.WAIT_TIME_60S);
        cityInput.sendKeys(city);
        rgmtContacts.updateAddressOfTransaction(existingCity, city);
    }

    @Override
    public void removeIFSCCodeAndAccountNumber() throws Exception {
        ElementInLineErrors ifscCodeInput = new ElementInLineErrors(contactIFSCCodeXpath);
        ifscCodeInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        ifscCodeInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
        ElementInLineErrors accountNumberInput = new ElementInLineErrors(contactAccountNumberXpath);
        accountNumberInput.wipeOutText(inputXpath, AutomationData.WAIT_TIME_60S);
        accountNumberInput.sendTab(inputXpath, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyStep3PageInEditContact() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtEditContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtEditContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYourContact);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtYourContactBankingInfo);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtFirstName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtMiddleName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtLastName);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine1);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtAddressLine2);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtCityTown);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtState);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtIFSCCode);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtVerifyingAccountNumber);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtBankInformation);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtDestinationCountry);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            try {
                Assert.assertTrue(replaceNBSP(formContent).contains(replaceNBSP(label)), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        String contactFirstName = findElementBy(verifyingContactFirstNameVerifyingXpath).getAttribute("innerText");
        String contactLastName = findElementBy(verifyingContactLastNameVerifyingXpath).getAttribute("innerText");
        String contactCity = findElementBy(verifyingContactCityVerifyingXpath).getAttribute("innerText");
        String IFSCCode = findElementBy(verifyingIFSCCodeVerifyingXpath).getAttribute("innerText");
        String accountNumber = findElementBy(verifyingAccountNumberVerifyingXpath).getAttribute("innerText");
        List<JSONObject> rgmtContactList = rgmtContacts.getAddedStatusTransactions();
        String expName = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getNameKey());
        String expAddress = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getAddressKey());
        String expIFSCCode = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getIFSCKey());
        String expAccountNumber = (String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getAccountNumberKey());
        Assert.assertTrue(expName.replaceAll(" ", "").contains(contactFirstName + contactLastName),
                String.format("'%s' expected Txt not matching actual '%s'", expName, contactFirstName + " " + contactLastName));
        Assert.assertTrue(expAddress.contains(contactCity),
                String.format("'%s' expected Txt not matching actual '%s'", expAddress, contactCity));
        Assert.assertEquals(expIFSCCode, IFSCCode,
                String.format("'%s' expected Txt not matching actual '%s'", expIFSCCode, IFSCCode));
        Assert.assertEquals(expAccountNumber, accountNumber,
                String.format("'%s' expected Txt not matching actual '%s'", expAccountNumber, accountNumber));
        Map<String,String> bankMap = BOS_getBankDetails.getRGMTBankDetails();
        String bankInformation = findElementBy(verifyingBankInformationVerifyingXpath).getText();
        String branchAddressAPI = bankMap.get(Key.rgmtAddressOne);
        String cityAPI = bankMap.get(Key.rgmtCity);
        String provinceAPI = bankMap.get(Key.rgmtStateProvinceRegion);
        String postalCodeAPI = bankMap.get(Key.rgmtPostalCode);
        String countryAPI = bankMap.get(Key.rgmtCountry);
        Assert.assertTrue(bankInformation.contains(branchAddressAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, branchAddressAPI));
        Assert.assertTrue(bankInformation.contains(cityAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, cityAPI));
        Assert.assertTrue(bankInformation.contains(provinceAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, provinceAPI));
        Assert.assertTrue(bankInformation.contains(postalCodeAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, postalCodeAPI));
        Assert.assertTrue(bankInformation.contains(countryAPI), String.format("'%s' expected label not seen in actual content '%s'", bankInformation, countryAPI));
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(cancelTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyStep4PageInEditContact() throws Exception {
        takeover.isModalOpen(AutomationData.WAIT_TIME_60S);
        String title = takeover.getElementFromModal(rgmtAddContactTakeOverTitleXpath, AutomationData.WAIT_TIME_60S).getAttribute("innerText");
        Assert.assertEquals(title, LocaleWeb.RGMT.rgmtEditContactTakeOverTitle, String.format("'%s' expected title and actual title not matching", LocaleWeb.RGMT.rgmtEditContactTakeOverTitle, title));
        common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
        String formContent = takeover.getModalTileOrBodyText(rgmtSelectTakeOverBodyXpath, AutomationData.WAIT_TIME_60S);
        ArrayList<String> takeOverLabel = new ArrayList<>();
        takeOverLabel.add(LocaleWeb.RGMT.rgmtUpdatedContactText);
        takeOverLabel.add(LocaleWeb.RGMT.rgmtNewDetailsText);
        takeOverLabel.forEach(label -> {
            Logger.logComment(String.format("Verifying the label '%s' in content", label));
            Assert.assertTrue(formContent.contains(label), String.format("'%s' expected label not seen in actual content '%s'", label, formContent));
        });
        String contactName = findElementBy(verifyingContactNameInEditContactPage).getAttribute("innerText");
        List<JSONObject> rgmtContactName = rgmtContacts.getAddedStatusTransactions();
        String expRecipientName = (String) rgmtContactName.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getNameKey());
        Assert.assertEquals(contactName,expRecipientName,
                String.format("'%s' expected Txt not matching actual '%s'", contactName,expRecipientName));
        waitForElementToPresentAndDisplayed(continueAndEnterTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(allDoneTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
        waitForElementToPresentAndDisplayed(backTakeOverButtonXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnDeleteContactButton() throws Exception {
        waitForElementToPresentAndDisplayed(deleteContactButtonInViewContactPageXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(deleteContactButtonInViewContactPageXpath);
    }

    @Override
    public void clickOnKeepButton() throws Exception {
        waitForElementToPresentAndDisplayed(deleteContactModalXpath, AutomationData.WAIT_TIME_120_MS);
        String modalHdr = findElementBy(deleteModalHdrXpath).getAttribute("innerText");
        Assert.assertTrue(modalHdr.contains(LocaleWeb.RGMT.rgmtModalDeleteText), String.format("'%s' Actual Txt doesn't contain expected txt '%s'", modalHdr, LocaleWeb.RGMT.rgmtModalDeleteText));
        common.scrollAndClickElement(keepButtonOnModalXpath);
    }

    @Override
    public void verifyNotSeenDeletedContact() throws Exception {
        waitForElementToLoadBy(RGMTManageContactsTableXpath, AutomationData.WAIT_TIME_90S);
        waitForElementToLoadBy(RGMTManageContactsTableXpath, AutomationData.WAIT_TIME_90S);
        waitForElementToLoadBy(RGMTManageContactsTableXpath, AutomationData.WAIT_TIME_90S);
        waitForAnElementPresenceToBeLocatedBy(RGMTManageContactsTableRowXpath, AutomationData.WAIT_TIME_90S);
        Table t = new Table.Builder(RGMTManageContactsTableXpath)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();
        t.setPaginationSection(RGMTManageContactsPaginationSectionXpath);
        List<JSONObject> rgmtContactList = rgmtContacts.getDeletedStatusTransactions();
        String recipientName = (String) rgmtContactList.get(0).get(rgmtContacts.getNameKey());
        String bankName = (String) rgmtContactList.get(0).get(rgmtContacts.getBankKey());
        String countryName = (String) rgmtContactList.get(0).get(rgmtContacts.getCountryKey());
        ConcurrentHashMap<String, String> valueToSearch = new ConcurrentHashMap<>();
        valueToSearch.put(LocaleWeb.RGMT.rgmtContactLabel, recipientName);
        if (!(bankName == null)) { valueToSearch.put(LocaleWeb.RGMT.rgmtBankNameLabel, bankName); }
        valueToSearch.put(LocaleWeb.RGMT.rgmtCountryLabel, countryName);
        int rowNumberToClick = t.searchTableFirstPageAndGetRowNumber(valueToSearch);
        Assert.assertTrue(rowNumberToClick == 0, String.format("'%s' Deleted record found in the table not as expected", valueToSearch));
    }

    @Override
    public void clickOnDeleteButton(String contactName) throws Exception {
        waitForElementToPresentAndDisplayed(deleteContactModalXpath, AutomationData.WAIT_TIME_120_MS);
        String modalHdr = findElementBy(deleteModalHdrXpath).getAttribute("innerText");
        Assert.assertTrue(modalHdr.contains(LocaleWeb.RGMT.rgmtModalDeleteText), String.format("'%s' Actual Txt doesn't contain expected txt '%s'", modalHdr, LocaleWeb.RGMT.rgmtModalDeleteText));
        common.scrollAndClickElement(deleteButtonOnModalXpath);
        rgmtContacts.updateStatusOfTransaction(contactName, RGMTContacts.rgmtContactStatus.DELETED.toString());
    }

    @Override
    public void enterRandomStateProvince(String stateProvinceName) throws Exception {
        WebElement provinceNameInput = takeover.getElementFromModal(provinceInputFieldXpath, AutomationData.WAIT_TIME_60S);
        provinceNameInput.clear();
        provinceNameInput.sendKeys(stateProvinceName);
        rgmtContacts.setContactAddress(String.format("%s,%s", rgmtContacts.getContactAddress(), stateProvinceName));
    }

    @Override
    public void enterRandomPostalZipCode(String postalZipCode) throws Exception {
        WebElement postalCodeNameInput = takeover.getElementFromModal(postalCodeInputFieldXpath, AutomationData.WAIT_TIME_60S);
        postalCodeNameInput.clear();
        postalCodeNameInput.sendKeys(postalZipCode);
        rgmtContacts.setContactAddress(String.format("%s,%s", rgmtContacts.getContactAddress(), postalZipCode));
    }

    public void enterEmailAddress(String emailAddress) throws Exception {
        WebElement emailAddressInput = takeover.getElementFromModal(emailAddressInputFieldXpath, AutomationData.WAIT_TIME_60S);
        emailAddressInput.clear();
        emailAddressInput.sendKeys(emailAddress);
        rgmtContacts.setEmailAddress(emailAddress);
    }

    @Override
    public void enterBranchCode(String branchCode) throws Exception {
        WebElement branchCodeInput = takeover.getElementFromModal(branchCodeInputFieldXpath, AutomationData.WAIT_TIME_60S);
        branchCodeInput.clear();
        branchCodeInput.sendKeys(branchCode);
        rgmtContacts.setBranchCode(branchCode);
    }

    public void enterSenderIDExpirationDate(String ExpirationDate) throws Exception {
        WebElement iDExpirationDateInput = takeover.getElementFromModal(senderIDExpirationInputFieldXpath, AutomationData.WAIT_TIME_60S);
        iDExpirationDateInput.clear();
        iDExpirationDateInput.sendKeys(ExpirationDate);
        rgmtContacts.setSenderIDExpirationDate(ExpirationDate);
    }

    public void enterSenderIDNumber(String iDNumber) throws Exception {
        WebElement idNumberInput = takeover.getElementFromModal(senderIDNumberInputFieldXpath, AutomationData.WAIT_TIME_60S);
        idNumberInput.clear();
        idNumberInput.sendKeys(iDNumber);
        rgmtContacts.setSenderIDNumber(iDNumber);
    }

    @Override
    public void clickAddContactOnOverviewPage() throws Exception {
        waitForElementToPresentAndDisplayed(addContactOnOverviewPage, AutomationData.WAIT_TIME_90S);
        common.scrollAndClickElement(addContactOnOverviewPage);
    }
}