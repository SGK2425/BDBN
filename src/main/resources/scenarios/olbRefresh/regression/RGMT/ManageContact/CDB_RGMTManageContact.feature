@Web-Regression-RGMT-ManageContact
Feature: CDB - Web - Regression - RGMT - Manage Contacts
    
    @RGMT_MC_0001 
    Scenario: Pre-Condition - Login with Debit Card - Manage Contacts
        Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - RMGT : Get RetrieveRDMDataset
        And BOS - RMGT : Get RGMT Recipient List
        And Launch app and Verify Home Screen
        And Login customer with card number
        And Wait For Account Summary Screen to Load
        When Click on RGMT Link
        Then Wait for Global Money Transfer page to load
        And Click on Manage Contacts Tab on RGMT

    @RGMT_MC_0002
    Scenario: Verify Sorting for Manage Contacts Table on RGMT
        Given Verify Columns in Manage Contacts Table on RGMT
        Then Verify Default sorting for Manage Contacts Table on RGMT
        And Verify ascending sorting for Contact name on Manage Contacts Table
        And Verify descending sorting for Contact name on Manage Contacts Table
        And Verify ascending sorting for Bank name on Manage Contacts Table
        And Verify descending sorting for Bank name on Manage Contacts Table
        And Verify ascending sorting for Country on Manage Contacts Table
        And Verify descending sorting for Country on Manage Contacts Table

    @RGMT_MC_0003
    Scenario: Verify Contacts on Manage Contacts Table in RGMT
       Given Verify Contacts on Manage Contacts Table in RGMT

    @RGMT_MC_0004
    Scenario: Add country - Mandatory select country
        Given Click on Add Contact Button on Manage Contacts
        When Verify Step 1 page in Add Contact TakeOver
        Then Click on Continue Button on takeOver
        And Verify 'Country' mandatory Inline Error

    @RGMT_MC_0004
    Scenario: Add country and contact
        Given Select country India
        When Click on Continue Button on takeOver
        Then Verify 'What need from add contact' page in Add Contact TakeOver
        And Click on Enter Info Button on takeOver
        And Verify 'Step 2' page in Add Contact TakeOver

    @RGMT_MC_0004
    Scenario: Add country and contact - All mandatory requirement
        Given Click on Continue Button on takeOver
        Then Verify 'First Name' mandatory Inline Error
        And Verify 'Last Name' mandatory Inline Error
        And Verify 'Address line 1' mandatory Inline Error
        And Verify 'City' mandatory Inline Error
        And Verify Inline Errors for Other Mandatory Receiver Details

    @RGMT_MC_0004
    Scenario: Add country and contact - Special characters for all field
        Given Enter Special Char in First Name on the First Name field on TakeOver
        And Enter Special Char in Middle Name on the Middle Name field on TakeOver
        And Enter Special Char in Last Name on the Last Name field on TakeOver
        And Enter Special Char in Address Line 1 on the Address Line 1 field on TakeOver
        And Enter Special Char in Address Line 2 on the Address Line 2 field on TakeOver
        And Enter Special Char in City on the City field on TakeOver
        And Enter Special Char in Province on the Province field on TakeOver
        And Enter Special Char in Postal Code on the Postal Code field on TakeOver
        And Enter Invalid Data in Other Mandatory Receiver Details
        When Click on Continue Button on takeOver
        Then Verify 'First Name' contains special characters Inline Error
        And Verify 'Middle Name' contains special characters Inline Error
        And Verify 'Last Name' contains special characters Inline Error
        And Verify 'Address Line 1' contains special characters Inline Error
        And Verify 'Address Line 2' contains special characters Inline Error
        And Verify 'City' contains special characters Inline Error
        And Verify 'State' contains special characters Inline Error
        And Verify 'Postal Code' contains special characters Inline Error
        And Verify Inline Errors of Special Characters for Other Mandatory Receiver Details

    @RGMT_MC_0004
    Scenario: Add country and contact - On the required field
        Given Reset Contact information Data Object
        And Remove all non required fields text
        And Enter a random First name on the required First name field on TakeOver
        And Enter a random Last name on the required Last name field on TakeOver
        And Enter a random Address on the required Address field on TakeOver
        And Enter a random City on the required City field on TakeOver
        And Enter Other Mandatory Receiver Details
        When Click on Continue Button on takeOver
        Then Verify 'Step 3' page in Add Contact TakeOver

    @RGMT_MC_0004
    Scenario: Add country and contact - Mandatory IFSC Code and Account Number
        Given Click on Continue Button on takeOver
        Then Verify 'IFSC Code' mandatory Inline Error
        And Verify 'Account Number' mandatory Inline Error

    @RGMT_MC_0004
    Scenario: Add country and contact - Special characters for IFSC Code and Account Number
        Given Enter Special Char in IFSC Code on the IFSC Code field on TakeOver
        And Enter Special Char in Account Number on the Account Number field on TakeOver
        And Click on Continue Button on takeOver
        And Verify 'IFSC Code' contains special characters Inline Error
        And Verify 'Account Number' contains special characters Inline Error
        When Click on Verify Button
        Then Verify after 'IFSC Code' contains special characters Inline Error

    @RGMT_MC_0004
    Scenario: Add country and contact - Wrong IFSC Code and Account Number
        Given Enter wrong IFSC Code on the IFSC Code field on TakeOver
        And Enter random Account Number on the Account Number field on TakeOver
        When Click on Verify Button
        And Click on Continue Button on takeOver
        Then Verify wrong 'IFSC Code' Inline Error

    @RGMT_MC_0004
    Scenario: Add country and contact from Manage Contacts Tab
        Given Reset Bank information Data Object
        And Enter Receiver Bank information
        And BOS - RGMT : Get RGMT Bank Details for country
        And Verify Bank information
        And Click on Continue Button on takeOver
        And Verify 'Step 4' page in Add Contact Flow
        And Click on Add Contact Button
        And Authenticate with OTP
        And Verify 'Step 5' page in Add Contact TakeOver
        And Click All done Button
        When Click on Manage Contacts link
        And Search and Click on Details on a Contact in Manage Contacts Tab
        Then Verify View contact Page

    @RGMT_MC_0005
    Scenario: Edit contact - All mandatory requirement
        Given Click on Edit Button on Edit Contact Page
        And Verify Step 1 page in Edit Contact TakeOver
        And Remove all fields text
        When Click on Continue Button on takeOver
        Then Verify 'Address line 1' mandatory Inline Error
        And Verify 'City' mandatory Inline Error
        And Verify Inline Errors for Other Mandatory Receiver Details

    @RGMT_MC_0005
    Scenario: Edit contact - Special characters for all field
        Given Enter Special Char in Address Line 1 on the Address Line 1 field on TakeOver
        And Enter Special Char in Address Line 2 on the Address Line 2 field on TakeOver
        And Enter Special Char in City on the City field on TakeOver
        And Enter Special Char in Province on the Province field on TakeOver
        And Enter Special Char in Postal Code on the Postal Code field on TakeOver
        And Enter Invalid Data in Other Mandatory Receiver Details
        When Click on Continue Button on takeOver
        Then Verify 'Address Line 1' contains special characters Inline Error
        And Verify 'Address Line 2' contains special characters Inline Error
        And Verify 'City' contains special characters Inline Error
        And Verify 'State' contains special characters Inline Error
        And Verify 'Postal Code' contains special characters Inline Error
        And Verify Inline Errors of Special Characters for Other Mandatory Receiver Details

    @RGMT_MC_0005
    Scenario: Edit contact - On the required field
        Given Remove all fields text
        And Update random Address on the required Address field on TakeOver
        And Update random City on the required City field on TakeOver
        And Enter Other Mandatory Receiver Details
        And Click on Continue Button on takeOver
        When Click on Verify Button
        And BOS - RGMT : Get RGMT Bank Details for country
        Then Verify Step 2 page in Edit Contact TakeOver

    @RGMT_MC_0005
    Scenario: Edit contact - Mandatory IFSC Code and Account Number
        Given Remove IFSC Code and Account Number
        Then Verify 'IFSC Code' mandatory Inline Error
        And Verify 'Account Number' mandatory Inline Error

    @RGMT_MC_0005
    Scenario: Edit contact - Special characters for IFSC Code and Account Number
        Given Enter Special Char in IFSC Code on the IFSC Code field on TakeOver
        And Enter Special Char in Account Number on the Account Number field on TakeOver
        When Click on Continue Button on takeOver
        Then Verify 'IFSC Code' contains special characters Inline Error
        And Verify 'Account Number' contains special characters Inline Error

    @RGMT_MC_0005
    Scenario: Edit contact - Wrong IFSC Code and Account Number
        Given Enter wrong IFSC Code on the IFSC Code field on TakeOver
        And Enter random Account Number on the Account Number field on TakeOver
        When Click on Verify Button
        And Click on Continue Button on takeOver
        Then Verify wrong 'IFSC Code' Inline Error

    @RGMT_MC_0005
    Scenario: Edit contact on Details Page
        Given Enter Receiver Bank information
        And Click on Verify Button
        And BOS - RGMT : Get RGMT Bank Details for country
        And Verify Bank information
        And Click on Continue Button on takeOver
        And Verify Step 3 page in Edit Contact TakeOver
        And Click on Edit Contact Button
        And Authenticate with OTP
        And Verify Step 4 page in Edit Contact TakeOver
        When Click on View Updated Contact Button
        Then Verify View contact Page

    @RGMT_MC_0006
    Scenario: Delete contact and click on Keep button on View contact Page
        Given Click on Delete Contact Button on View contact Page
        When Click on Keep Button on Banner
        Then Verify View contact Page
        And clickOnManageContactsLinkInViewContactPage
        And Search and Click on Details on a Contact in Manage Contacts Tab

    @RGMT_MC_0006
    Scenario: Delete contact and confirm from Details Page
        Given Click on Delete Contact Button on View contact Page
        When Click on Delete Button on Banner
        Then Verify not seen Deleted Contact on Manage Contacts Tab