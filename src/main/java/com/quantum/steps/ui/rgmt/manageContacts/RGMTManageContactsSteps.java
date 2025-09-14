/**
 * RGMT Manage Contacts steps to be used by feature files / scripts to be defined in here. Created by Aydin Mustafayev - 22th August 2022
 */
package com.quantum.steps.ui.rgmt.manageContacts;
import java.util.List;

import org.json.simple.JSONObject;

import com.github.javafaker.Faker;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
public class RGMTManageContactsSteps extends PageObject_Base {

    /**
     * Click on Manage Contacts Tab on RGMT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Click on Manage Contacts Tab on RGMT$")
    public void clickOnRGMTManageContactsTabOnRGMT() throws Exception {
        rgmtManageContacts.clickOnRGMTManageContactsTabOnRGMT();
    }

    /**
     * Verify Columns in Manage Contacts Table on RGMT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Given("^Verify Columns in Manage Contacts Table on RGMT$")
    public void verifyColumnsRGMTManageContactsTableOnRGMT() throws Exception {
        rgmtManageContacts.verifyColumnsRGMTManageContactsTableOnRGMT();
    }

    /**
     * Check Default Sorting for Manage Contacts Table on RGMT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Then("^Verify Default sorting for Manage Contacts Table on RGMT$")
    public void verifyDefaultSortingManageContactsTableOnRGMT() throws Exception {
        rgmtManageContacts.verifyDefaultSortingManageContactsTableOnRGMT();
    }

    /**
     * Check Ascending Sorting for Contact name Column on Manage Contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify ascending sorting for Contact name on Manage Contacts Table$")
    public void verifyAscSortContactNameOnManageContactsTable() throws Exception {
        rgmtManageContacts.verifyAscSortContactNameOnManageContactsTable();
    }

    /**
     * Check Descending Sorting for Contact name Column on Manage Contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify descending sorting for Contact name on Manage Contacts Table$")
    public void verifyDscSortContactNameOnManageContactsTable() throws Exception {
        rgmtManageContacts.verifyDscSortContactNameOnManageContactsTable();
    }

    /**
     * Check Ascending Sorting for Bank name Column on Manage Contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify ascending sorting for Bank name on Manage Contacts Table$")
    public void verifyAscSortBankNameOnManageContactsTable() throws Exception {
        rgmtManageContacts.verifyAscSortBankNameOnManageContactsTable();
    }

    /**
     * Check Descending Sorting for Bank name Column on Manage Contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify descending sorting for Bank name on Manage Contacts Table$")
    public void verifyDscSortBankNameOnManageContactsTable() throws Exception {
        rgmtManageContacts.verifyDscSortBankNameOnManageContactsTable();
    }

    /**
     * Check Ascending Sorting for Country Column Column on Manage Contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify ascending sorting for Country on Manage Contacts Table$")
    public void verifyAscSortCountryOnManageContactsTable() throws Exception {
        rgmtManageContacts.verifyAscSortCountryOnManageContactsTable();
    }

    /**
     * Check Descending Sorting for Country Column Column on Manage Contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @And("^Verify descending sorting for Country on Manage Contacts Table$")
    public void verifyDscSortCountryOnManageContactsTable() throws Exception {
        rgmtManageContacts.verifyDscSortCountryOnManageContactsTable();
    }

    /**
     * Verify the List of Contacts for the Customer on Manage Contacts Tab in RGMT
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @Given("^Verify Contacts on Manage Contacts Table in RGMT$")
    public void verifyContactOnRGMTManageContactsTable() throws Exception {
        rgmtManageContacts.verifyContactsOnRGMTManageContactsTable();
    }

    /**
     * Click on Add Contact Button on Manage Contacts
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Add Contact Button on Manage Contacts$")
    public void clickOnAddContactButtonOnManageContacts() throws Exception {
        rgmtManageContacts.clickOnAddContactButton();
    }

    /**
     * Verify 'Step 1' page in Add Contact TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Step 1 page in Add Contact TakeOver$")
    public void verifyStep1PageInAddContactTakeOver() throws Exception {
        rgmtManageContacts.verifyStep1PageAddContact();
    }

    /**
     * Click on Continue Button on takeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Continue Button on takeOver$")
    public void clickOnContinueButtonOnTakeOver() throws Exception {
        rgmtManageContacts.clickOnContinueButtonOnTakeOver();
    }

    /**
     * Click on Enter Info Button on takeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Enter Info Button on takeOver$")
    public void clickOnEnterInfoButtonOnTakeOver() throws Exception {
        rgmtManageContacts.clickOnEnterInfoButton();
    }

    /**
     * Verify 'Country' mandatory Inline Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'Country' mandatory Inline Error$")
    public void verifyCountryMandatoryError() throws Exception {
        rgmtManageContacts.verifyMandatoryCountryInLineError();
    }

    /**
     * Select country 'India'
     * @param countryName - Country Name to Select
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Select country ([^\"]*)$")
    public void selectCountry(String countryName) throws Exception {
        String localCountryName = "";
        String selectCountryName = countryName;
        if (selectCountryName.contains(LocaleWeb.RGMT.rgmtBMOHarris)){countryName = countryName.split(LocaleWeb.RGMT.rgmtBMOHarris)[0];}
        if (LocaleWeb.RGMT.rgmtSelectIndia.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryIndia;}
        if (LocaleWeb.RGMT.rgmtSelectUganda.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryUganda;}
        if (LocaleWeb.RGMT.rgmtSelectPhilippines.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryPhilippines;}
        if (LocaleWeb.RGMT.rgmtSelectUnitedStates.equalsIgnoreCase(countryName)){
            localCountryName = LocaleWeb.RGMT.rgmtCountryUS;
            if (selectCountryName.contains(LocaleWeb.RGMT.rgmtBMOHarris)){localCountryName = localCountryName+LocaleWeb.RGMT.rgmtBMOHarris;}
        }
        if (LocaleWeb.RGMT.rgmtSelectVietnam.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryVietnam;}
        if (LocaleWeb.RGMT.rgmtSelectUnitedKingdom.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryUK;}
        if (LocaleWeb.RGMT.rgmtSelectSriLanka.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountrySriLanka;}
        if (LocaleWeb.RGMT.rgmtSelectBangladesh.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryBangladesh;}
        if (LocaleWeb.RGMT.rgmtSelectPoland.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryPoland;}
        if (LocaleWeb.RGMT.rgmtSelectJamaica.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryJamaica;}
        if (LocaleWeb.RGMT.rgmtSelectHongKong.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryHongkong;}
        if (LocaleWeb.RGMT.rgmtSelectKorea.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryKorea;}
        if (LocaleWeb.RGMT.rgmtSelectRussia.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryRussia;}
        if (LocaleWeb.RGMT.rgmtSelectGermany.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryGermany;}
        if (LocaleWeb.RGMT.rgmtSelectAustria.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryAustria;}
        if (LocaleWeb.RGMT.rgmtSelectNetherland.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryNetherland;}
        if (LocaleWeb.RGMT.rgmtSelectEgypt.equalsIgnoreCase(countryName)){localCountryName = LocaleWeb.RGMT.rgmtCountryEgypt;}
        rgmtManageContacts.selectCountry(localCountryName);
    }

    /**
     * Verify 'What need from add contact' page in Add Contact TakeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'What need from add contact' page in Add Contact TakeOver$")
    public void verifyWhatNeedFromAddContactPageInAddContactTakeOver() throws Exception {
        rgmtManageContacts.verifyWhatNeedFromAddContactPage();
    }

    /**
     * Verify 'Step 2' page in Add Contact TakeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'Step 2' page in Add Contact TakeOver$")
    public void verifyStep2PageInAddContactTakeOver() throws Exception {
        rgmtManageContacts.verifyStep2PageAddContact();
    }

    /**
     * Verify Sender Information Page in Add Contact Flow
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify Sender Information Page in Add Contact Flow$")
    public void verifySenderInformationPageInAddContactTakeOver() throws Exception {
        rgmtManageContacts.verifySenderInformationPageAddContact();
    }

    /**
     * Verify 'First Name' mandatory Inline Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'First Name' mandatory Inline Error$")
    public void verifyFirstNameMandatoryError() throws Exception {
        rgmtManageContacts.verifyMandatoryFirstNameInLineError();
    }

    /**
     * Verify 'Last Name' mandatory Inline Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'Last Name' mandatory Inline Error$")
    public void verifyLastNameMandatoryError() throws Exception {
        rgmtManageContacts.verifyMandatoryLastNameInLineError();
    }

    /**
     * Verify 'Address line 1' mandatory Inline Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'Address line 1' mandatory Inline Error$")
    public void verifyAddressLine1MandatoryError() throws Exception {
        rgmtManageContacts.verifyMandatoryAddressLine1InLineError();
    }

    /**
     * Verify 'City' mandatory Inline Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'City' mandatory Inline Error$")
    public void verifyCityMandatoryError() throws Exception {
        rgmtManageContacts.verifyMandatoryCityError();
    }

    /**
     * Enter Special Char in First Name on the First Name field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Special Char in First Name on the First Name field on TakeOver$")
    public void enterSpecialCharInFirstNameOnTakeOver() throws Exception {
        rgmtManageContacts.enterContactFirstName(AutomationData.invalidCharacterName);
    }

    /**
     * Enter Special Char in Middle Name on the Middle Name field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Special Char in Middle Name on the Middle Name field on TakeOver$")
    public void enterSpecialCharInMiddleNameOnTakeOver() throws Exception {
        rgmtManageContacts.enterContactMiddleName(AutomationData.invalidCharacterName);
    }

    /**
     * Enter Special Char in Last Name on the Last Name field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Special Char in Last Name on the Last Name field on TakeOver$")
    public void enterSpecialCharInLastNameOnTakeOver() throws Exception {
        rgmtManageContacts.enterContactLastName(AutomationData.invalidCharacterName);
    }

    /**
     * Enter Special Char in Address Line 1 on the Address Line 1 field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Special Char in Address Line 1 on the Address Line 1 field on TakeOver$")
    public void enterSpecialCharInAddressLine1OnTakeOver() throws Exception {
        rgmtManageContacts.enterContactAddressLine1(AutomationData.invalidCharacterAddress);
    }

    /**
     * Enter Special Char in Address Line 2 on the Address Line 2 field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Special Char in Address Line 2 on the Address Line 2 field on TakeOver$")
    public void enterSpecialCharInAddressLine2OnTakeOver() throws Exception {
        rgmtManageContacts.enterContactAddressLine2(AutomationData.invalidCharacterAddress);
    }

    /**
     * Enter Special Char in City on the City field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Special Char in City on the City field on TakeOver$")
    public void enterSpecialCharInCityOnTakeOver() throws Exception {
        rgmtManageContacts.enterContactCity(AutomationData.invalidCharacter);
    }

    /**
     * Enter Special Char in Province on the Province field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Special Char in Province on the Province field on TakeOver$")
    public void enterSpecialCharInProvinceOnTakeOver() throws Exception {
        rgmtManageContacts.enterContactProvince(AutomationData.invalidCharacter);
    }

    /**
     * Enter Special Char in Postal Code on the Postal Code field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Special Char in Postal Code on the Postal Code field on TakeOver$")
    public void enterSpecialCharInPostalCodeOnTakeOver() throws Exception {
        rgmtManageContacts.enterContactPostalCode(AutomationData.invalidCharacterEmailAddress);
    }

    /**
     * Verify 'First Name' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'First Name' contains special characters Inline Error$")
    public void verifyFirstNameSpecialCharError() throws Exception {
        rgmtManageContacts.verifySpecialCharFirstNameInLineError();
    }

    /**
     * Verify 'Middle Name' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'Middle Name' contains special characters Inline Error$")
    public void verifyMiddleNameSpecialCharError() throws Exception {
        rgmtManageContacts.verifySpecialCharMiddleNameInLineError();
    }

    /**
     * Verify 'Last Name' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'Last Name' contains special characters Inline Error$")
    public void verifyLastNameSpecialCharError() throws Exception {
        rgmtManageContacts.verifySpecialCharLastNameInLineError();
    }

    /**
     * Verify 'Address Line 1' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'Address Line 1' contains special characters Inline Error$")
    public void verifyAddressLine1SpecialCharError() throws Exception {
        rgmtManageContacts.verifySpecialCharAddressLine1InLineError();
    }

    /**
     * Verify 'Address Line 2' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'Address Line 2' contains special characters Inline Error$")
    public void verifyAddressLine2SpecialCharError() throws Exception {
        rgmtManageContacts.verifySpecialCharAddressLine2InLineError();
    }

    /**
     * Verify 'City' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'City' contains special characters Inline Error$")
    public void verifyCitySpecialCharError() throws Exception {
        rgmtManageContacts.verifySpecialCharCityInLineError();
    }

    /**
     * Verify 'State' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'State' contains special characters Inline Error$")
    public void verifyStateSpecialCharError() throws Exception {
        rgmtManageContacts.verifySpecialCharStateInLineError();
    }

    /**
     * Verify 'Postal Code' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'Postal Code' contains special characters Inline Error$")
    public void verifyPostalCodeSpecialCharError() throws Exception {
        rgmtManageContacts.verifySpecialCharPostalCodeInLineError();
    }

    /**
     * Remove all non required fields text
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Remove all non required fields text$")
    public void removeAllNonRequiredFieldsText() throws Exception {
        rgmtManageContacts.removeAllNonRequired();
    }

    /**
     * Enter a random First name on the required First name field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter a random First name on the required First name field on TakeOver$")
    public void enterRandomFirstNameOnTakeOver() throws Exception {
        Faker faker = AutomationData.getFakeData();
        rgmtManageContacts.enterContactFirstName(faker.name().firstName());
    }

    /**
     * Enter a random Last name on the required Last name field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter a random Last name on the required Last name field on TakeOver$")
    public void enterRandomLastNameOnTakeOver() throws Exception {
        Faker faker = AutomationData.getFakeData();
        rgmtManageContacts.enterContactLastName(faker.name().lastName());
    }

    /**
     * Enter a random Address on the required Address field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter a random Address on the required Address field on TakeOver$")
    public void enterRandomAddressOnTakeOver() throws Exception {
        Faker faker = AutomationData.getFakeData();
        rgmtManageContacts.enterContactAddressLine1(faker.address().streetAddress());
    }

    /**
     * Enter a random City on the required City field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter a random City on the required City field on TakeOver$")
    public void enterRandomCityOnTakeOver() throws Exception {
        Faker faker = AutomationData.getFakeData();
        rgmtManageContacts.enterContactCity(faker.address().city());
    }

    /**
     * Verify 'Step 3' page in Add Contact TakeOver
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'Step 3' page in Add Contact TakeOver$")
    public void verifyStep3PageInAddContactTakeOver() throws Exception {
         rgmtManageContacts.verifyStep3PageAddContact();
    }

    /**
     * Verify 'Step 3' page in Add Contact TakeOver for country
     * @param countryName - Country Name to select
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'Step 3' page in Add Contact TakeOver for country ([^\"]*)$")
    public void verifyStep3PageInAddContactTakeOverForCountry(String countryName) throws Exception {
        rgmtManageContacts.verifyStep3PageBankDetailsAddContact(countryName);
    }

    /**
     * Verify 'IFSC Code' mandatory Inline ErrorRemove all fields text
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'IFSC Code' mandatory Inline Error$")
    public void verifyIFSCCodeMandatoryError() throws Exception {
        rgmtManageContacts.verifyMandatoryIFSCCodeError();
    }

    /**
     * Verify 'Account Number' mandatory Inline Error
     *
     * @throws Exception
     */
    @QAFTestStep
    @Then("^Verify 'Account Number' mandatory Inline Error$")
    public void verifyAccountNumberMandatoryError() throws Exception {
        rgmtManageContacts.verifyMandatoryAccountNumberError();
    }

    /**
     * Enter Special Char in IFSC Code on the IFSC Code field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Special Char in IFSC Code on the IFSC Code field on TakeOver$")
    public void enterSpecialCharInIFSCCodeOnTakeOver() throws Exception {
        rgmtManageContacts.enterContactIFSCCode(AutomationData.invalidCharacter);
    }

    /**
     * Enter Special Char in Account Number on the Account Number field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Special Char in Account Number on the Account Number field on TakeOver$")
    public void enterSpecialCharInAccountNumberOnTakeOver() throws Exception {
        rgmtManageContacts.enterContactAccountNumber(AutomationData.invalidCharacter);
    }

    /**
     * Verify 'IFSC Code' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'IFSC Code' contains special characters Inline Error$")
    public void verifyIFSCCodeSpecialCharError() throws Exception {
        rgmtManageContacts.verifySpecialCharIFSCCodeInLineError();
    }

    /**
     * Verify 'Account Number' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'Account Number' contains special characters Inline Error$")
    public void verifyAccountNumberSpecialCharError() throws Exception {
        rgmtManageContacts.verifySpecialCharAccountNumberInLineError();
    }

    /**
     * Verify after 'IFSC Code' contains special characters Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify after 'IFSC Code' contains special characters Inline Error$")
    public void verifyAfterIFSCCodeSpecialCharError() throws Exception {
        rgmtManageContacts.verifyAfterSpecialCharIFSCCodeInLineError();
    }

    /**
     * Click on Verify Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Verify Button$")
    public void clickOnVerifyButton() throws Exception {
        rgmtManageContacts.clickOnVerifyButton();
    }

    /**
     * Enter wrong IFSC Code on the IFSC Code field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter wrong IFSC Code on the IFSC Code field on TakeOver$")
    public void enterWrongIFSCCodeOnField() throws Exception {
         rgmtManageContacts.enterContactIFSCCode(LocaleWeb.RGMT.rgmtInvalidIFSCCODE);
    }

    /**
     * Enter Receiver Bank information
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Receiver Bank information$")
    public void enterBankInformation() throws Exception {
        rgmtManageContacts.enterBankInfo();
    }

    /**
     * Enter random Account Number on the Account Number field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter random Account Number on the Account Number field on TakeOver$")
    public void enterRandomAccountNumbeOnField() throws Exception {
        Faker faker = AutomationData.getFakeData();
        long accountNumber = faker.number().randomNumber();
        String randomAccountNumber = Long.toString(accountNumber);
        rgmtManageContacts.enterContactAccountNumber(randomAccountNumber);
    }

    /**
     * Verify after wrong 'IFSC Code' Inline Error
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify wrong 'IFSC Code' Inline Error$")
    public void verifyWrongIFSCCodeInlineError() throws Exception {
        rgmtManageContacts.verifyWrongIFSCCodeInlineError();
    }

    /**
     * Enter IFSC Code on the IFSC Code field on TakeOver
     * @param number - IFSC Code
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter IFSC Code on the IFSC Code field for country info (\\d+)$")
    public void enterIFSCCodeOnField(int number) throws Exception {
        String[] countryInfo = AutomationData.getCountryInfo(number).split("/");
        String countryBIC = countryInfo[2];
        rgmtManageContacts.enterContactIFSCCode(countryBIC);
    }

    /**
     * Enter Account Number on the Account Number field on TakeOver
     * @param number - Account Number
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Account Number on the Account Number field for country info (\\d+)$")
    public void enterAccountNumberOnField(int number) throws Exception {
        String[] countryInfo = AutomationData.getCountryInfo(number).split("/");
        String countryBAN = countryInfo[1];
        rgmtManageContacts.enterContactAccountNumber(countryBAN);
    }

    /**
     * Verify 'Step 4' page in Add Contact TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'Step 4' page in Add Contact TakeOver$")
    public void verifyStep4PageInAddContactTakeOver() throws Exception {
        rgmtManageContacts.verifyStep4Page(true, false);
    }

    /**
     * Verify 'Step 4' page in Add Contact TakeOver for Country
     * @param countryName - Country name ot select
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'Step 4' page in Add Contact TakeOver for country ([^\\\"]*)$")
    public void verifyStep4PageInAddContactTakeOverForCountry(String countryName) throws Exception {
        rgmtManageContacts.verifyStep4PageForCountry(countryName);
    }

    /**
     * Verify 'Step 4' page in Add Contact Flow
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'Step 4' page in Add Contact Flow$")
    public void verifyStep4PageInAddContactFlow() throws Exception {
         rgmtManageContacts.verifyStep4PageInAddContactFlow();
    }

    /**
     * Reset Contact information Data Object
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Reset Contact information Data Object$")
    public void resetContactInformationDataObject() throws Exception {
        rgmtManageContacts.resetContactInfoData();
    }

    /**
     * Reset Bank information Data Object
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Reset Bank information Data Object$")
    public void resetBankInformationDataObject() throws Exception {
        rgmtManageContacts.resetBankInfoData();
    }

    /**
     * Verify Bank information
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Bank information$")
    public void verifyBankInformation() throws Exception {
        rgmtManageContacts.verifyBankInfo(false);
    }

    /**
     * Click on Add Contact Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Add Contact Button$")
    public void clickOnAddContactButton() throws Exception {
        rgmtManageContacts.clickOnContinueButtonOnTakeOver();
        rgmtContacts.addContactToDataObject();
    }

    /**
     * Verify 'Step 5' page in Add Contact TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify 'Step 5' page in Add Contact TakeOver$")
    public void verifyStep5PageInAddContactTakeOver() throws Exception {
        rgmtManageContacts.verifyStep5Page();
    }

    /**
     * Click All done Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click All done Button$")
    public void clickOnAllDoneButton() throws Exception {
        rgmtManageContacts.clickOnAllDone();
    }

    /**
     * Verify View contact Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify View contact Page$")
    public void verifyViewContactPage() throws Exception {
        rgmtManageContacts.verifyViewContactPage();
    }

    /**
     * Click on Manage Contacts link
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Manage Contacts link$")
    public void clickOnManageContactsLink() throws Exception {
        rgmtManageContacts.clickOnManageContacts();
    }

    /**
     * Click on Manage Contacts link
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Manage Contacts link in View Contact Page$")
    public void clickOnManageContactsLinkInViewContactPage() throws Exception {
        rgmtManageContacts.clickOnManageContactsLink();
    }

    /**
     * Search and Click on Details on a Contact in Manage Contacts Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Search and Click on Details on a Contact in Manage Contacts Tab$")
    public void searchAndClickOnDetailsOnContact() throws Exception {
        rgmtManageContacts.searchAndClickOnDetails();
    }

    /**
     * Verify Step 1 page in Edit Contact TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Step 1 page in Edit Contact TakeOver$")
    public void verifyStep1PageInEditContactTakeOver() throws Exception {
        rgmtManageContacts.verifyStep1PageInEditContact();
    }

    /**
     * Remove all fields text
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Remove all fields text$")
    public void removeAllFieldsText() throws Exception {
        rgmtManageContacts.removeAllFields();
    }

    /**
     * Update random Address on the required Address field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Update random Address on the required Address field on TakeOver$")
    public void updateRandomAddressOnRequiredAddressField() throws Exception {
        List<JSONObject> contactList = rgmtContacts.getAddedStatusTransactions();
        Faker faker = AutomationData.getFakeData();
        rgmtManageContacts.updateContactAddress((String) contactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getAddressKey()),faker.address().streetAddress());
    }

    /**
     * Update random City on the required City field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Update random City on the required City field on TakeOver$")
    public void updateRandomCityOnRequiredCityField() throws Exception {
        List<JSONObject> contactList = rgmtContacts.getAddedStatusTransactions();
        Faker faker = AutomationData.getFakeData();
        rgmtManageContacts.updateContactCity((String) contactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getAddressKey()),faker.address().city());
    }

    /**
     * Verify Step 2 page in Edit Contact TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Step 2 page in Edit Contact TakeOver$")
    public void verifyStep2PageInEditContactTakeOver() throws Exception {
        rgmtManageContacts.verifyStep2PageInEditContact();
    }

    /**
     * Click on Edit Button on Edit Contact Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Edit Button on Edit Contact Page$")
    public void clickOnEditButtonOnEditContactPage() throws Exception {
        rgmtManageContacts.clickOnEditButton();
    }

    /**
     * Remove IFSC Code and Account Number
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Remove IFSC Code and Account Number$")
    public void removeIFSCCodeAndAccountNumber() throws Exception {
        rgmtManageContacts.removeIFSCCodeAndAccountNumber();
    }

    /**
     * Verify Step 3 page in Edit Contact TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Step 3 page in Edit Contact TakeOver$")
    public void verifyStep3PageInEditContactTakeOver() throws Exception {
        rgmtManageContacts.verifyStep3PageInEditContact();
    }

    /**
     * Click on Edit Contact Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Edit Contact Button$")
    public void clickOnEditContactButton() throws Exception {
        rgmtManageContacts.clickOnContinueButtonOnTakeOver();
    }

    /**
     * Verify Step 4 page in Edit Contact TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Step 4 page in Edit Contact TakeOver$")
    public void verifyStep4PageInEditContactTakeOver() throws Exception {
        rgmtManageContacts.verifyStep4PageInEditContact();
    }

    /**
     * Click on View Updated Contact Button
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on View Updated Contact Button$")
    public void clickOnViewUpdatedContactButton() throws Exception {
        rgmtManageContacts.clickOnAllDone();
    }

    /**
     * Click on Delete Contact Button on View contact Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Delete Contact Button on View contact Page$")
    public void clickOnDeleteContactButtonOnViewContactPage() throws Exception {
        rgmtManageContacts.clickOnDeleteContactButton();
    }

    /**
     * Click on Keep Button on Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Keep Button on Banner$")
    public void clickOnKeepButtonOnBanner() throws Exception {
        rgmtManageContacts.clickOnKeepButton();
    }

    /**
     * Click on Delete Button on Banner
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Delete Button on Banner$")
    public void clickOnDeleteButtonOnBanner() throws Exception {
        List<JSONObject> rgmtContactList = rgmtContacts.getAddedStatusTransactions();
        rgmtManageContacts.clickOnDeleteButton((String) rgmtContactList.get(rgmtContacts.getLastContactIndex()).get(rgmtContacts.getNameKey()));
    }

    /**
     * Verify not seen Deleted Contact on Manage Contacts Tab
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify not seen Deleted Contact on Manage Contacts Tab$")
    public void verifyNotSeenDeletedContactOnManageContactsTab() throws Exception {
        rgmtManageContacts.verifyNotSeenDeletedContact();
    }

    /**
     * Enter a random State/Province on the required City field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter a random State/Province on the required State/Province field on TakeOver$")
    public void enterRandomStateProvinceOnTheRequiredField() throws Exception {
        Faker faker = AutomationData.getFakeData();
        rgmtManageContacts.enterRandomStateProvince(faker.address().state());
    }

    /**
     * Enter a random Postal/Zip Code on the required Postal/Zip Code field on TakeOver
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter a random Postal/Zip Code on the required Postal/Zip Code field on TakeOver$")
    public void enterRandomPostalZipCodeOnTheRequiredField() throws Exception {
        Faker faker = AutomationData.getFakeData();
        rgmtManageContacts.enterRandomPostalZipCode(faker.address().zipCode());
    }

    /**
     * Enter Branch Code on the Bank State Branch Code field
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Branch Code on the Bank State Branch Code field$")
    public void enterBranchCodeOnField() throws Exception {
        rgmtManageContacts.enterBranchCode(LocaleWeb.RGMT.rgmtBranchSampleCode);
    }

    /**
     * Click on Add Contact Button on Overview Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Click on Add Contact Button on Overview Page$")
    public void clickAddContactButtonOnOverviewPage() throws Exception {
        rgmtManageContacts.clickAddContactOnOverviewPage();
    }

    /**
     * Enter Other Mandatory Receiver Details
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Other Mandatory Receiver Details$")
    public void enterOtherMandatoryReceiverDetailsInAddContact() throws Exception {
        rgmtManageContacts.enterOtherMandatoryReceiverDetails();
    }

    /**
     * Enter data in Sender Information Page
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter data in Sender Information Page$")
    public void enterDataInSenderInformationPage() throws Exception {
        rgmtManageContacts.enterSenderInfo();
    }

    /**
     * Enter Invalid Data in Other Mandatory Receiver Details
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Enter Invalid Data in Other Mandatory Receiver Details$")
    public void enterInvalidDataInOtherMandatoryReceiverDetailsInAddContact() throws Exception {
        rgmtManageContacts.enterInvalidDataInOtherMandatoryReceiverDetails();
    }

    /**
     * Verify Inline Errors of Special Characters for Other Mandatory Receiver Details
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Inline Errors of Special Characters for Other Mandatory Receiver Details$")
    public void verifyInlineErrsSpecialCharForOtherMandateReceiverDetails() throws Exception {
        rgmtManageContacts.verifyInlineErrorsForSpecialCharOtherMandatoryReceiverDetails();
    }

    /**
     * Verify Inline Errors of Other Mandatory Receiver Details
     * <p>
     * throws Exception
     */
    @QAFTestStep
    @When("^Verify Inline Errors for Other Mandatory Receiver Details$")
    public void verifyInlineErrorsForOtherMandatoryReceiverDetails() throws Exception {
        rgmtManageContacts.verifyInlineErrorsForOtherMandatoryReceiverDetails();
    }
}