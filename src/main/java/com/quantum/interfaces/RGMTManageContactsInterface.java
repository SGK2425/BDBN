package com.quantum.interfaces;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import cucumber.api.java.en.When;
import org.openqa.selenium.WebElement;

public interface RGMTManageContactsInterface {

	/**
	 * Click on Manage Contacts TAB on RGMT
	 *
	 * @throws Exception
	 */
	void clickOnRGMTManageContactsTabOnRGMT() throws Exception;

	/**
	 * Verify columns on Manage Contacts Table on RGMT
	 *
	 * @throws Exception
	 */
	void verifyColumnsRGMTManageContactsTableOnRGMT() throws Exception;

	/**
	 * Verify Default sorting on Manage Contacts Table on RGMT
	 *
	 * @throws Exception
	 */
	void verifyDefaultSortingManageContactsTableOnRGMT() throws Exception;

	/**
	 * Verify ascending sorting for Contact name on Manage Contacts Table
	 *
	 * @throws Exception
	 */
	void verifyAscSortContactNameOnManageContactsTable() throws Exception;

	/**
	 * Verify descending sorting for Contact name on Manage Contacts Table
	 *
	 * @throws Exception
	 */
	void verifyDscSortContactNameOnManageContactsTable() throws Exception;

	/**
	 * Verify ascending sorting for Bank name on Manage Contacts Table
	 * @return
	 *
	 * @throws Exception
	 */
	void verifyAscSortBankNameOnManageContactsTable() throws Exception;

	/**
	 * Verify descending sorting for Bank name on Manage Contacts Table
	 * @return
	 *
	 * @throws Exception
	 */
	void verifyDscSortBankNameOnManageContactsTable() throws Exception;

	/**
	 * Verify ascending sorting for Country on Manage Contacts Table
	 * @return
	 *
	 * @throws Exception
	 */
	void verifyAscSortCountryOnManageContactsTable() throws Exception;

	/**
	 * Verify descending sorting for Country on Manage Contacts Table
	 * @return
	 *
	 * @throws Exception
	 */
	void verifyDscSortCountryOnManageContactsTable() throws Exception;

	/**
	 * Verify the List of Contacts for the Customer on Manage Contacts Tab in RGMT
	 * @return
	 *
	 * @throws Exception
	 */
	void verifyContactsOnRGMTManageContactsTable()throws Exception;

	/**
	 * Click on Add Contact Button on Manage Contacts
	 * @return
	 *
	 * @throws Exception
	 */
	void clickOnAddContactButton() throws Exception;

	/**
	 * Verify 'Step 1' page in Add Contact TakeOver
	 * <p>
	 * throws Exception
	 */
	void verifyStep1PageAddContact() throws Exception;

	/**
	 * Click on Continue Button on takeOver
	 * <p>
	 * throws Exception
	 */
	void clickOnContinueButtonOnTakeOver() throws Exception;

	/**
	 * Verify 'Country' mandatory Inline Error
	 *
	 * @throws Exception
	 */
	void verifyMandatoryCountryInLineError() throws Exception;

	/**
	 * Select country
	 *
	 * @throws Exception
	 */
	void selectCountry(String countryName) throws Exception;

	/**
	 * Verify 'What need from add contact' page in Add Contact TakeOver
	 *
	 * @throws Exception
	 */
	void verifyWhatNeedFromAddContactPage() throws Exception;

	/**
	 * Click on Enter Info Button on takeOver
	 * <p>
	 * throws Exception
	 */
	void clickOnEnterInfoButton() throws Exception;

	/**
	 * Verify 'Step 2' page in Add Contact TakeOver
	 *
	 * @throws Exception
	 */
	void verifyStep2PageAddContact() throws Exception;

	/**
	 * Verify 'First Name' mandatory Inline Error
	 *
	 * @throws Exception
	 */
	void verifyMandatoryFirstNameInLineError() throws Exception;

	/**
	 * Verify 'Last Name' mandatory Inline Error
	 *
	 * @throws Exception
	 */
	void verifyMandatoryLastNameInLineError() throws Exception;

	/**
	 * Verify 'Address line 1' mandatory Inline Error
	 *
	 * @throws Exception
	 */
	void verifyMandatoryAddressLine1InLineError() throws Exception;


	/**
	 * Verify 'City' mandatory Inline Error
	 *
	 * @throws Exception
	 */
	void verifyMandatoryCityError() throws Exception;

	/**
	 * Enter Special Char in First Name on the First Name field on TakeOver
	 *
	 * @throws Exception
	 */
	void enterContactFirstName(String firstName) throws Exception;

	/**
	 * Enter Special Char in Middle Name on the Middle Name field on TakeOver
	 *
	 * @throws Exception
	 */
	void enterContactMiddleName(String middleName) throws Exception;

	/**
	 * Enter Special Char in Last Name on the Last Name field on TakeOver
	 *
	 * @throws Exception
	 */
	void enterContactLastName(String lastName) throws Exception;

	/**
	 * Enter Special Char in Address Line 1 on the Address Line 1 field on TakeOver
	 *
	 * @throws Exception
	 */
	void enterContactAddressLine1(String addressLine1) throws Exception;

	/**
	 * Enter Special Char in Address Line 2 on the Address Line 2 field on TakeOver
	 *
	 * @throws Exception
	 */
	void enterContactAddressLine2(String addressLine2) throws Exception;

	/**
	 * Enter Special Char in City on the City field on TakeOver
	 *
	 * @throws Exception
	 */
	void enterContactCity(String cityName) throws Exception;

	/**
	 * Enter Special Char in Province on the Province field on TakeOver
	 *
	 * @throws Exception
	 */
	void enterContactProvince(String provinceName) throws Exception;

	/**
	 * Enter Special Char in Postal Code on the Postal Code field on TakeOver
	 *
	 * @throws Exception
	 */
	void enterContactPostalCode(String postalCode) throws Exception;

	/**
	 * Verify 'First Name' contains special characters Inline Error
	 *
	 * throws Exception
	 */
	void verifySpecialCharFirstNameInLineError() throws Exception;

	/**
	 * Verify 'Middle Name' contains special characters Inline Error
	 *
	 * throws Exception
	 */
	void verifySpecialCharMiddleNameInLineError() throws Exception;

	/**
	 * Verify 'Last Name' contains special characters Inline Error
	 *
	 * throws Exception
	 */
	void verifySpecialCharLastNameInLineError() throws Exception;

	/**
	 * Verify 'Address Line 1' contains special characters Inline Error
	 *
	 * throws Exception
	 */
	void verifySpecialCharAddressLine1InLineError() throws Exception;

	/**
	 * Verify 'Address Line 2' contains special characters Inline Error
	 *
	 * throws Exception
	 */
	void verifySpecialCharAddressLine2InLineError() throws Exception;

	/**
	 * Verify 'City' contains special characters Inline Error
	 *
	 * throws Exception
	 */
	void verifySpecialCharCityInLineError() throws Exception;

	/**
	 * Verify 'Postal Code' contains special characters Inline Error
	 *
	 * throws Exception
	 */
	void verifySpecialCharPostalCodeInLineError() throws Exception;

	/**
	 * Verify 'State' contains special characters Inline Error
	 *
	 * throws Exception
	 */
	void verifySpecialCharStateInLineError() throws Exception;

	/**
	 * Verify 'Step 3' page in Add Contact TakeOver
	 *
	 * @throws Exception
	 */
	void verifyStep3PageAddContact(boolean isSWIFTCode) throws Exception;

	/**
	 * Verify 'Step 3' page in Add Contact TakeOver
	 *
	 * @throws Exception
	 */
	void verifyStep3PageAddContact() throws Exception;

	/**
	 * Verify 'Step 3' page in Add Contact TakeOver
	 *
	 * @throws Exception
	 */
	void verifyStep3PageBankDetailsAddContact(String countryName) throws Exception;

	/**
	 * Remove all non required fields text
	 * <p>
	 * throws Exception
	 */
	void removeAllNonRequired() throws Exception;

	/**
	 * Verify 'IFSC Code' mandatory Inline Error
	 *
	 * @throws Exception
	 */
	void verifyMandatoryIFSCCodeError() throws Exception;

	/**
	 * Verify 'Account Number' mandatory Inline Error
	 *
	 * @throws Exception
	 */
	void verifyMandatoryAccountNumberError() throws Exception;

	/**
	 * Enter Special Char in IFSC Code on the IFSC Code field on TakeOver
	 * <p>
	 * throws Exception
	 */
	void enterContactIFSCCode(String IFSCCode) throws Exception;

	/**
	 * Enter Special Char in Account Number on the Account Number field on TakeOver
	 * <p>
	 * throws Exception
	 */
	void enterContactAccountNumber(String accountNumber) throws Exception;

	/**
	 * Verify 'IFSC Code' contains special characters Inline Error
	 * <p>
	 * throws Exception
	 */
	void verifySpecialCharIFSCCodeInLineError() throws Exception;

	/**
	 * Verify 'Account Number' contains special characters Inline Error
	 * <p>
	 * throws Exception
	 */
	void verifySpecialCharAccountNumberInLineError() throws Exception;

	/**
	 * Verify after 'IFSC Code' contains special characters Inline Error
	 * <p>
	 * throws Exception
	 */
	void verifyAfterSpecialCharIFSCCodeInLineError() throws Exception;

	/**
	 * Click on Verify Button
	 * <p>
	 * throws Exception
	 */
	void clickOnVerifyButton() throws Exception;

	/**
	 * Verify wrong 'IFSC Code' Inline Error
	 * <p>
	 * throws Exception
	 */
	void verifyWrongIFSCCodeInlineError() throws Exception;

	/**
	 * Verify 'Step 4' page in Add Contact TakeOver
	 * <p>
	 * throws Exception
	 */
	void verifyStep4Page(boolean isSWIFTCode, boolean isPostalCode) throws Exception;

	/**
	 * Verify 'Step 4' page in Add Contact TakeOver for Country
	 * <p>
	 * throws Exception
	 */
	void verifyStep4PageForCountry(String countryName) throws Exception;

	/**
	 * Verify 'Step 4' page in Add Contact flow
	 * <p>
	 * throws Exception
	 */
	//void verifyStep4PageForCountry() throws Exception;
	void verifyStep4PageInAddContactFlow() throws Exception;

	/**
	 * Reset Contact information Data Object
	 * <p>
	 * throws Exception
	 */
	void resetContactInfoData() throws Exception;

	/**
	 * Reset Bank information Data Object
	 * <p>
	 * throws Exception
	 */
	void resetBankInfoData() throws Exception;

	/**
	 * Verify Bank information
	 * <p>
	 * throws Exception
	 */
	void verifyBankInfo(boolean isPostalCode) throws Exception;

	/**
	 * Verify 'Step 5' page in Add Contact TakeOver
	 * <p>
	 * throws Exception
	 */
	void verifyStep5Page() throws Exception;

	/**
	 * Click All done Button
	 * <p>
	 * throws Exception
	 */
	void clickOnAllDone() throws Exception;

	/**
	 * Verify View contact Page
	 * <p>
	 * throws Exception
	 */
	void verifyViewContactPage() throws Exception;

	/**
	 * Click on Manage Contacts link
	 * <p>
	 * throws Exception
	 */
	void clickOnManageContacts() throws Exception;

	/**
	 * Click on Manage Contacts link
	 * <p>
	 * throws Exception
	 */
	void clickOnManageContactsLink() throws Exception;

	/**
	 * Search and Click on Details on a Contact in Manage Contacts Tab
	 * <p>
	 * throws Exception
	 */
	void searchAndClickOnDetails() throws Exception;

	/**
	 * Verify Step 1 page in Edit Contact TakeOver
	 * <p>
	 * throws Exception
	 */
	void verifyStep1PageInEditContact() throws Exception;

	/**
	 * Remove all fields text
	 * <p>
	 * throws Exception
	 */
	void removeAllFields() throws Exception;

	/**
	 * Verify Step 2 page in Edit Contact TakeOver
	 * <p>
	 * throws Exception
	 */
	void verifyStep2PageInEditContact() throws Exception;

	/**
	 * Click on Edit Button on Edit Contact Page
	 * <p>
	 * throws Exception
	 */
	void clickOnEditButton() throws Exception;

	/**
	 * Update random Address on the required Address field on TakeOver
	 * <p>
	 * throws Exception
	 */
	void updateContactAddress(String existingAddress, String streetAddress) throws Exception;

	/**
	 * Update random City on the required City field on TakeOver
	 * <p>
	 * throws Exception
	 */
	void updateContactCity(String existingCity, String city) throws Exception;

	/**
	 * Remove IFSC Code and Account Number
	 * <p>
	 * throws Exception
	 */
	void removeIFSCCodeAndAccountNumber() throws Exception;

	/**
	 * Verify Step 3 page in Edit Contact TakeOver
	 * <p>
	 * throws Exception
	 */
	void verifyStep3PageInEditContact() throws Exception;

	/**
	 * Verify Step 4 page in Edit Contact TakeOver
	 * <p>
	 * throws Exception
	 */
	void verifyStep4PageInEditContact() throws Exception;

	/**
	 * Click on Delete Contact Button on View contact Page
	 * <p>
	 * throws Exception
	 */
	void clickOnDeleteContactButton() throws Exception;

	/**
	 * Click on Keep Button on Banner
	 * <p>
	 * throws Exception
	 */
	void clickOnKeepButton() throws Exception;

	/**
	 * Verify not seen Deleted Contact on Manage Contacts Tab
	 * <p>
	 * throws Exception
	 */
	void verifyNotSeenDeletedContact() throws Exception;

	/**
	 * Click on Delete Button on Banner
	 * <p>
	 * throws Exception
	 */
	void clickOnDeleteButton(String contactName) throws Exception;

	/**
	 * Enter a random State/Province on the required
	 * <p>
	 * throws Exception
	 */
	void enterRandomStateProvince(String stateProvinceName) throws Exception;

	/**
	 * Enter a random Postal/ZipCode on the required
	 * <p>
	 * throws Exception
	 */
	void enterRandomPostalZipCode(String postalZipCode) throws Exception;

	/**
	 * Enter Branch Code on the Bank State Branch Code field
	 * <p>
	 * throws Exception
	 */
	void enterBranchCode(String branchCode) throws Exception;

	/**
	 * Click on Add Contact Button on Overview Page
	 * <p>
	 * throws Exception
	 */
	void clickAddContactOnOverviewPage() throws Exception;

	/**
	 * Enter Receiver Bank information
	 * <p>
	 * throws Exception
	 */
	void enterBankInfo() throws Exception;

	/**
	 * Enter Receiver Phone Number
	 * <p>
	 * throws Exception
	 */
	void enterPhoneNumber(String phoneNumber) throws Exception;

	/**
	 * Enter Tax Registration Number
	 * <p>
	 * throws Exception
	 */
	void enterTaxRegistrationNumber(String taxRegistrationNumber) throws Exception;

	/**
	 * Enter Receiver ID Type
	 * <p>
	 * throws Exception
	 */
	void selectReceiverIDType(String iDType) throws Exception;

	/**
	 * Enter Other Mandatory Receiver Details
	 * <p>
	 * throws Exception
	 */
	void enterOtherMandatoryReceiverDetails() throws Exception;

	/**
	 * Enter Receiver Account Type
	 * <p>
	 * throws Exception
	 */
	void selectReceiverAccountType(String accountType) throws Exception;

	/**
	 * select Relationship to this contact
	 * <p>
	 * throws Exception
	 */
	void selectRelationshipToContact(String relationship) throws Exception;

	/**
	 * enter Email address
	 * <p>
	 * throws Exception
	 */
	void enterEmailAddress(String emailAddress) throws Exception;

	/**
	 * select Country Name
	 * <p>
	 * throws Exception
	 */
	void selectReceiverCountry(String countryName) throws Exception;

	/**
	 * Verify Sender Information Page in Add Contact Flow
	 * <p>
	 * throws Exception
	 */
	void verifySenderInformationPageAddContact() throws Exception;

	/**
	 * Enter Sender ID Type in Add Contact Flow
	 * <p>
	 * throws Exception
	 */
	void selectSenderIDType(String idType) throws Exception;

	/**
	 * Enter Sender ID Issuing Country in Add Contact Flow
	 * <p>
	 * throws Exception
	 */
	void selectSenderIDIssuingCountry(String issuingCountry) throws Exception;

	/**
	 * Enter Sender ID Expiration Date in Add Contact Flow
	 * <p>
	 * throws Exception
	 */
	void enterSenderIDExpirationDate(String ExpirationDate) throws Exception;

	/**
	 * Enter Sender ID Number in Add Contact Flow
	 * <p>
	 * throws Exception
	 */
	void enterSenderIDNumber(String iDNumber) throws Exception;

	/**
	 * Enter Sender Information in Add Contact Flow
	 * <p>
	 * throws Exception
	 */
	void enterSenderInfo() throws Exception;

	/**
	 * verify Special Char Mail Address Inline Error
	 * <p>
	 * throws Exception
	 */
	void verifySpecialCharMailAddressInLineError() throws Exception;

	/**
	 * verify Special Char Phone Number Inline Error
	 * <p>
	 * throws Exception
	 */
	void verifySpecialCharPhoneNumberInLineError() throws Exception;

	/**
	 * verify Special Char Tax Registration Number Inline Error
	 * <p>
	 * throws Exception
	 */
	void verifySpecialCharTaxRegistrationNumberInLineError() throws Exception;

	/**
	 * Enter Invalid Data in Other Mandatory Receiver Details
	 * <p>
	 * throws Exception
	 */
	void enterInvalidDataInOtherMandatoryReceiverDetails() throws Exception;

	/**
	 * Enter inline Error for Other Mandatory Receiver Details
	 * <p>
	 * throws Exception
	 */
	void verifyInlineErrorsForOtherMandatoryReceiverDetails() throws Exception;

	/**
	 * Verify Inline errors for Special Characters in Other Mandatory Receiver Details
	 * <p>
	 * throws Exception
	 */
	void verifyInlineErrorsForSpecialCharOtherMandatoryReceiverDetails() throws Exception;

	/**
	 * Verify Inline error for Phone Number
	 * <p>
	 * throws Exception
	 */
	void verifyMandatoryPhoneNumberError() throws Exception;

	/**
	 * Verify Inline error for Phone Number
	 * <p>
	 * throws Exception
	 */
	void verifyMandatoryEmailAddressError() throws Exception;

	/**
	 * Verify Inline error for Email Address
	 * <p>
	 * throws Exception
	 */
	void verifyMandatoryRelationshipError() throws Exception;

	/**
	 * Verify Inline error for ID Type
	 * <p>
	 * throws Exception
	 */
	void verifyMandatoryIdTypeError() throws Exception;

	/**
	 * select Bank Name
	 * <p>
	 * throws Exception
	 */
	void selectBankName(String bankName) throws Exception;

	/**
	 * select Bank Location
	 * <p>
	 * throws Exception
	 */
	void selectBankLocation(String bankLocation) throws Exception;

	/**
	 * select Branch Name
	 * <p>
	 * throws Exception
	 */
	void selectBranchName(String branchName) throws Exception;

	/**
	 * enter Bank Account Number
	 * <p>
	 * throws Exception
	 */
	void enterBankAccountNumber(String bankAccountNumber) throws Exception;

	/**
	 * Select "1" Relationship in DropDown
	 *
	 * @throws Exception
	 */
	void selectRelationshipInDropDown(int index) throws Exception;

	/**
	 * Select "1" IssuingCountry in DropDown
	 *
	 * @throws Exception
	 */
	void selectSenderIDIssuingCountryInDropDown(int index) throws Exception;

}
