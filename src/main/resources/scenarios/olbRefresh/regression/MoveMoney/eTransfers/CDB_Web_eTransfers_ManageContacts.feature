@Web-Regression-eTransfer-ManageContacts @BDBN-1733 @BDBN-6716 @BDBN-5003 @BDBN-1820 @BDBN-1819 @BDBN-1821 @BDBN-9207
Feature: CDB - Web - Regression - eTransfers - Manage Contacts

    Scenario: Pre-Condition - Login with E-Transfer Card - Manage Contacts
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : Get EMT Recipient List V02
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed
        And Click on Manage Contacts Tab on ETransfer

    @ManageContacts001
    Scenario: Verify Sorting for Manage Contacts Table
      Given Verify Columns in Manage Contacts Table
      Then Verify Default sorting for Manage Contacts table
        And Verify ascending sorting for Contact on Manage Contacts table
        And Verify descending sorting for Contact on Manage Contacts table
        And Verify ascending sorting for Email Address on Manage Contacts table
        And Verify descending sorting for Email Address on Manage Contacts table
        And Verify ascending sorting for Preferred Language on Manage Contacts table
        And Verify descending sorting for Preferred Language on Manage Contacts table

    @ManageContacts002
    Scenario: Verify Contacts on Manage Contacts Table
      Then Verify Contacts on Manage Contacts Table

    #Add Contact Inline Error validations
    @ADDCONTACTERR005
    Scenario: Add contact - Mandatory email and Name
      Given Reset EMT Contact Data Object
        And Click on Add Contact Button on Manage Contacts Tab
      When Verify Add Contact TakeOver
        And Click on Add Contact Button on takeOver
      Then Verify 'Contact Name' mandatory Inline Error
        And Verify 'Contact Email' mandatory Inline Error

    @ADDCONTACTERR006
    Scenario: Add contact - Special characters on email and Name
      Given Enter Special Char in Name on the Name field on TakeOver
        And Enter Special Char on the Email field on TakeOver
      When Click on Add Contact Button on takeOver
      Then Verify 'Contact Name' contains special characters Inline Error
        And Verify 'Contact Email' contains special characters Inline Error

    @ADDCONTACTERR007
    Scenario: Add contact - Duplicate Name Banner Error
      Given Enter 'Duplicate Name' on Name field on TakeOver
        And Enter a random email on the email on TakeOver
      When Click on Add Contact Button on takeOver
      Then Verify 'Duplicate Recipient Name' error Banner on TakeOver

    @ADDCONTACTERR008
    Scenario: Add contact - Duplicate email Banner Error
      Given Enter a random name on the name on TakeOver
        And Enter 'Duplicate Email' on email field on TakeOver
      When Click on Add Contact Button on takeOver
      Then Verify 'Duplicate Recipient Email' error Banner on TakeOver

    #Add Contact
    @ManageContacts003
    Scenario: Add contact from Manage Contacts Tab
      Given Reset EMT Contact Data Object
        And Enter a random name on the name on TakeOver
        And Enter a random email on the email on TakeOver
      When Click on Add Contact Button and Reset Object on takeOver
        And Verify snack bar alert is seen
      Then Search and Click on DETAILS on a Contact on Manage Contacts Table
        And Verify Contact Details Page

    #EDIT Contact Inline Error validations
    @EDITCONTACTERR001
    Scenario: Edit contact - Mandatory email and Name
      Given Click on Edit Contact Button on Contact Details Page
        And Verify Edit Contact TakeOver
        And Clear contact name field on TakeOver
        And Clear contact email field on TakeOver
      When Click on Add Contact Button on takeOver
      Then Verify 'Contact Name' mandatory Inline Error
        And Verify 'Contact Email' mandatory Inline Error

    @EDITCONTACTERR002
    Scenario: Edit contact - Special characters on email and Name
      Given Enter Special Char in Name on the Name field on TakeOver
        And Enter Special Char on the Email field on TakeOver
      When Click on Add Contact Button on takeOver
      Then Verify 'Contact Name' contains special characters Inline Error
        And Verify 'Contact Email' contains special characters Inline Error

    @EDITCONTACTERR003
    Scenario: Edit contact - Duplicate Name Banner Error
      Given Enter 'Duplicate Name' on Name field on TakeOver
        And Enter a random email on the email on TakeOver
      When Click on Add Contact Button on takeOver
      Then Verify 'Duplicate Recipient Name' error Banner on TakeOver

    @EDITCONTACTERR004
    Scenario: Edit contact - Duplicate email Banner Error
      Given Enter a random name on the name on TakeOver
        And Enter 'Duplicate Email' on email field on TakeOver
      When Click on Add Contact Button on takeOver
      Then Verify 'Duplicate Recipient Email' error Banner on TakeOver

    #Edit Contact
    @ManageContacts004
    Scenario: Edit contact on Details Page
      Given Update Random name for contact
        And Update Random Email for contact
        And Update language other than default contact language
      When Click on Add Contact Button on takeOver
      Then Verify snack bar alert is seen
        And Verify Contact Details Page

    #Delete Contact
    @ManageContacts005
    Scenario: Delete contact and click on Keep button on Details Page
      Given Click on Delete Contact Button on Contact Details Page
      When Click on Keep Contact Button on Confirmation Banner
        And Click on Manage Contacts Bread Crumb link on Contact Details Page
      Then Search and Click on DETAILS on a Contact on Manage Contacts Table

    @ManageContacts006
    Scenario: Delete contact and confirm from Details Page
      Given Click on Delete Contact Button on Contact Details Page
      When Click on Delete Contact Button on Confirmation Banner
        And Verify snack bar alert is seen
      Then Verify Deleted Contact not seen on Manage Contacts Table

    Scenario: Clean-up Delete newly added EMT Recipient & Auto Deposit Registrations
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : Get EMT Recipient List V02
      Then BOS - Delete the newly Added Recipient