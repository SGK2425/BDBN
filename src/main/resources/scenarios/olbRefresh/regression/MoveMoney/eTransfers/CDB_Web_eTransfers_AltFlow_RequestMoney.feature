@Web-Regression-eTransfer-AltFlow-RequestMoney @BDBN-10204 @BDBN-1712 @BDBN-8908

Feature: CDB - Web - Regression - eTransfers - Landing Page

    Scenario: Pre-Condition - Login with E-Transfer Card - Landing Page
      Given CHS - EMT: Get and Save EMT Profile ID
        And CHS - EMT: Setup: Cancel pending Money Requests that were initiated before "4" hours
        And CHS - EMT: Setup: Ensure undesired EMT contacts are deleted
        And CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts
        And BOS - EMT : init Send EMT Money Request
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed

    @AddContact002
    Scenario: Add contact from Send or Request Money Tab
      Given Click on Add Contact link on Send or Request Money Tab
        And Enter a random name on the name on TakeOver
        And Enter a random email on the email on TakeOver
      When Click on Add Contact Button and Reset Object on takeOver
      Then Click on 'Request Money' Button on Success Modal

    Scenario: Verify Request Money Form
      Given Wait for Request money form to Load
        And Verify contact card on Request money form

    Scenario: Edit Contact from Request Money Takeover
      Given Click 'Edit' on Contact card
      When Verify Edit Contact TakeOver
      Then Update Random name for contact
        And Update Random Email for contact
        And Update language other than default contact language
        And Click on Update Contact Button on Edit Contact from Request Money takeOver

    Scenario: Request Money for the updated contact
      Given Wait for Request money form to Load
        And Verify contact card on Request money form
        And Select Deposit into Account index "0" on Request Money Form
        And Enter amount "0.01" in Request Money form
        And Enter message "Request For Money via Automated Cases .... because you are special. Please do not fulfill" in Request Money form
      When Select Continue Button on Request Money Form
        And Verify Verification Screen Content
        And Select Send Request Button
      Then Verify Confirmation Screen Content and Select All done Button

    Scenario: Cancel Money request sent in History
      Given Click on E Transfer HistoryTab on ETransfer
      When Click on Money You Requested Tab
        And Verify Columns in Money You Requested Table
        And Verify Money Request created in session on Money Requests Table Details Page
      Then Click on Cancel on Details Page
        And Verify Cancel Money Request takeOver values
        And Click Cancel Request on Cancel Money Request takeOver
        And Verify snack bar alert is seen

    Scenario: Clean-up Delete newly added EMT Recipient
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : Get EMT Recipient List V02
      When BOS - EMT : Get EMT Money Request History
      Then BOS - EMT : Cancel newly created EMT Money Request
        And BOS - Delete the newly Added Recipient