@Web-Regression-SendMoney-AutoDeposit @BDBN-1726 @BDBN-1712
Feature: Regression - Send Money Forms / Review / Submit - AutoDeposit Flow

  Scenario: Pre-Condition - Ensure AutoDeposit EMT Contacts available
    Given CHS - EMT: Get and Save EMT Profile ID
      And BOS - EMT : init Send EMT
      And BOS - EMT : Get EMT Recipient List V02
      And BOS - Delete the automation autodeposit Recipient if already exist
      And CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts
      And Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed

  Scenario: Add contact from Send or Request Money Tab
    Given Click on Add Contact link on Send or Request Money Tab
      And Enter a random name on the name on TakeOver
      And Enter a random email on the email on TakeOver
    When Click on Add Contact Button and Reset Object on takeOver
    Then Click on 'Send Money' Button on Success Modal

  Scenario: Verify Send Money Form
    Given Wait for Send Money form to load
    Then Verify Send Money form with empty fields

  Scenario: Edit Contact to auto deposit Email from Send Money Takeover
    Given Click 'Edit' on Contact card
    When Verify Edit Contact TakeOver
    Then Update Automation AutoDeposit Name for the contact
      And Update Automation AutoDeposit Email for the contact
      And Update language other than default contact language
      And Click on Update Contact Button on Edit Contact from Send Money takeOver

  @SendAutoDeposit001
  Scenario: Verify send money for auto deposit updated contact
    Given BOS - Sign In : Verify Credential and Authenticate
      And CHS - EMT: Get and Save EMT Profile ID
      And BOS - EMT : init Send EMT
      And Fetch the autoDeposit Contact Details
      And Wait for Send Money form to load
    When Verify Send Money form with empty fields
      And Select Continue Button on Send Money Form
    Then Verify Amount,Account Empty In-Line error

  @SendAutoDeposit002
  Scenario: Amount Max Limit Inline Error
    Given Enter amount "30000.15" in Send Money form
    When Select Continue Button on Send Money Form
    Then Verify Amount Max limit In-Line error on Send Money Form

  @SendAutoDeposit003
  Scenario: Verify send money form with values and proceed to review
    Given Enter amount "0.40" in Send Money form
    When Select From your Account on Send Money Form
      And Enter message "Sending you some money via Automated Cases... just because you are special" in Send Money form
      And Select Continue Button on Send Money Form
    Then Wait for Review and Confirm screen to load

  @SendAutoDeposit004
  Scenario: Verify send money verification / review screen and proceed to confirmation
    Given Verify Send Money review screen displayed as expected
    When Send Money details displayed on review screen matches with user input on Send Money form
    Then Submit the Review and confirm details

  @SendAutoDeposit005
  Scenario: Verify send money confirmation screen
    Given Send Money Confirmation screen is displayed
    When Verify details displayed on Send Money confirmation screen are as expected
    Then Select 'All Done' in Send Money Confirmation screen

  @SendAutoDeposit006
  Scenario: Verify Money you sent Details Page
    Given Wait for Interac eTransfer landing page is displayed
    When Click on E Transfer HistoryTab on ETransfer
      And Click on Money You Sent Tab
    Then Verify Auto Deposit Details on money you sent table