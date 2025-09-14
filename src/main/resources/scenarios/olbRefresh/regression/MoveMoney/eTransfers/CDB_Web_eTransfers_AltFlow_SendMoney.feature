@Web-Regression-eTransfer-AltFlow-SendMoney @BDBN-10204 @BDBN-1712 @BDBN-8908 @CDB2-4686

Feature: CDB - Web - Regression - eTransfers - Landing Page

    Scenario: Pre-Condition - Login with E-Transfer Card - Landing Page
      Given CHS - EMT: Get and Save EMT Profile ID
        And BOS - EMT : init Send EMT
      And BOS - Entitlements - Bank Entitlements Success message
        And CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
      When User Click on Bank account with enabled E-Transfer link on Account Summary Page
      And Wait For Account Details Screen to Load
      And Verify and click on E-Transfer link on overview page
        And Wait for Interac eTransfer landing page is displayed


  @PreExistingContact001
  Scenario: Verify send money form by selecting contact
    Given Click on "1" Contact Card
      And Click Send Money on "1" Contact Card
      And Wait for Send Money form to load
    Then Verify Send Money from account is preselected from overview values
    And Click 'Cancel' on Send Money Form TakeOver
    And Wait for Interac eTransfer landing page is displayed

    @AddContact001
    Scenario: Add contact from Send or Request Money Tab
      Given Click on Add Contact link on Send or Request Money Tab
        And Enter a random name on the name on TakeOver
        And Enter a random email on the email on TakeOver
      When Click on Add Contact Button and Reset Object on takeOver
      Then Click on 'Send Money' Button on Success Modal

    Scenario: Verify Send Money Form
      Given Wait for Send Money form to load
        And Verify Send Money form with empty fields

    Scenario: Edit Contact from Send Money Takeover
      Given Click 'Edit' on Contact card
      When Verify Edit Contact TakeOver
      Then Update Random name for contact
        And Update Random Email for contact
        And Update language other than default contact language
        And Click on Update Contact Button on Edit Contact from Send Money takeOver

    Scenario: Send Money review screen for the updated contact
      Given Wait for Send Money form to load
        And Verify Send Money form with empty fields
        And Enter amount "0.40" in Send Money form
        And  Select From your Account on Send Money Form
        And Enter message "Sending you some money via Automated Cases... just because you are special" in Send Money form
        And Input Security question and answer on Send Money Form
      When Select Continue Button on Send Money Form
      Then Wait for Review and Confirm screen to load

    Scenario: Verify send money verification / review screen and proceed to confirmation
      Given Verify Send Money review screen displayed as expected
      When Send Money details displayed on review screen matches with user input on Send Money form
      Then Submit the Review and confirm details

    Scenario: Verify send money confirmation screen with details
      Given Send Money Confirmation screen is displayed
      When Verify details displayed on Send Money confirmation screen are as expected
      Then Select 'All Done' in Send Money Confirmation screen

    Scenario: Verify money transfers sent in History and cancel transfer
      Given Verify Tabs on ETransfer screen
        And Click on E Transfer HistoryTab on ETransfer
        And Click on Money You Sent Tab
        And Search and verify Details page for created transaction on money you sent table
        And Click on Cancel link on Details page for money you sent
      When Verify Cancel E-Transfer form and Inline Errors
        And Select account and enter message "Automation Test Cancel" on Cancel Money Request form and proceed to review
        And Verify Cancel Money Transfer Review screen
        And Click on Cancel E Transfer Button on Review Screen
      Then Wait and Verify Cancel Money Transfer Confirmation screen

    @EMT0008
    Scenario: Clean-up Delete newly added EMT Recipient
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
      When BOS - EMT : Get EMT Recipient List V02
        And BOS - EMT : Get EMT Transaction History V03
      And BOS - Delete the newly Added Recipient
      Then BOS - EMT : Cancel money you sent transfer
