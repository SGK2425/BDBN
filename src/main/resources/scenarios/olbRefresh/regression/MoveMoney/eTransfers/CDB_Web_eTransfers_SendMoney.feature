@Web-Regression-SendMoney @BDBN-1481 @BDBN-1533 @BDBN-1534 @BDBN-1582 @BDBN-1582 @BDBN-1775 @BDBN-9207
Feature: Regression - Send Money Forms / Review / Submit and Cancel Money Transfer via EMT History

  Scenario: Pre-Condition - Ensure EMT Contacts available
    Given CHS - EMT: Get and Save EMT Profile ID
      And CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts
      And BOS - EMT : init Send EMT

  @SendMoney001
  Scenario: Verify send money form by selecting contact
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed
      And Click on Send or Request Money Tab on ETransfer
      And Click on "2" Contact Card
      And Click Send Money on "2" Contact Card
      And Wait for Send Money form to load
      And Verify Send Money form with empty fields
      And Verify Send Money form with empty Security Question Answer fields
      And Select Continue Button on Send Money Form
    Then Verify Amount,Account and Security Question Answer Empty In-Line error

  @SendMoney002
  Scenario: Amount Max Limit Inline Error
    Given Enter amount "30000.15" in Send Money form
    When Select Continue Button on Send Money Form
#  TO DO Implement Dynamically day limit amount changes per transaction of 0.40 less from initial 5000 limit
    Then Verify Amount Max limit In-Line error on Send Money Form

  @SendMoney003
  Scenario: Invalid Security Question and Answer Inline Error
    Given Input Invalid values in Security question and answer on Send Money Form
    When Select Continue Button on Send Money Form
    Then Verify Invalid Security Question and Answer In-Line error on Send Money Form

  @SendMoney004
  Scenario: Mismatched Answer Inline Error
    Given Input Mismatched values in reanswer on Send Money Form
    When Select Continue Button on Send Money Form
    Then Verify Mismatched Answer In-Line error on Send Money Form

  @SendMoney005
  Scenario: Question and Answer same Inline Error
    Given Input same values in question and answer on Send Money Form
    When Select Continue Button on Send Money Form
    Then Verify Same Question and Answer In-Line error on Send Money Form

  @SendMoney006
  Scenario: Verify send money form with values and proceed to review
    Given Enter amount "0.40" in Send Money form
    When Select From your Account on Send Money Form
      And Enter message "Sending you some money via Automated Cases... just because you are special" in Send Money form
      And Input Security question and answer on Send Money Form
      And Select Continue Button on Send Money Form
    Then Wait for Review and Confirm screen to load

  @SendMoney007
  Scenario: Verify send money verification / review screen and proceed to confirmation
    Given Verify Send Money review screen displayed as expected
    When Send Money details displayed on review screen matches with user input on Send Money form
    Then Submit the Review and confirm details

  @SendMoney008
  Scenario: Verify send money confirmation screen with details
    Given Send Money Confirmation screen is displayed
    When Verify details displayed on Send Money confirmation screen are as expected
    Then Select 'All Done' in Send Money Confirmation screen

  @SendMoneyReminder001
  Scenario: Send Reminder from details Page 3 times
    Given Verify Tabs on ETransfer screen
      And Click on E Transfer HistoryTab on ETransfer
      And Click on Money You Sent Tab
      And Search and verify Details page for created transaction on money you sent table
      And Click on Send Reminder link on Details page for money you sent
    When Confirm Send Reminder on Money you Sent Banner
    Then Verify snack bar alert is seen
      And Click on Send Reminder link on Details page for money you sent
      And Confirm Send Reminder on Money you Sent Banner
      And Verify snack bar alert is seen
      And Click on Send Reminder link on Details page for money you sent
      And Confirm Send Reminder on Money you Sent Banner
      And Verify snack bar alert is seen

  @SendMoneyReminder002
  Scenario: Send 1 more Reminder from table
    Given Click on e-Transfer History breadcrumb link
      And Click on Send Reminder on Money you Sent Table List
    When Confirm Send Reminder on Money you Sent Banner
    Then Verify snack bar alert is seen

  @SendMoney009
  Scenario: Verify money transfers sent in History and cancel transfer
    Given Search and verify Details page for created transaction on money you sent table
      And Click on Cancel link on Details page for money you sent
    When Verify Cancel E-Transfer form and Inline Errors
      And Select account and enter message "Automation Test Cancel" on Cancel Money Request form and proceed to review
      And Verify Cancel Money Transfer Review screen
      And Click on Cancel E Transfer Button on Review Screen
    Then Wait and Verify Cancel Money Transfer Confirmation screen

    Scenario: Clean up in case UI transaction
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
      When BOS - EMT : Get EMT Transaction History V03
      Then BOS - EMT : Cancel money you sent transfer