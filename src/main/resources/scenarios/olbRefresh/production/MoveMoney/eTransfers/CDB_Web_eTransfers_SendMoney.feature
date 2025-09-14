@Web-Prod-SendMoney
Feature: Prod - Send Money Forms / Review / Submit and Cancel Money Transfer via EMT History

  Scenario: Pre-Condition - Send Money api checks
    Given BOS - EMT : Sign In and Get EMT Profile
      And BOS - EMT : init Send EMT
    When Launch app and Verify Home Screen
      And Login customer with card number
    Then Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed

  Scenario: Verify send money form by selecting contact
    Given Click on Send or Request Money Tab on ETransfer
      And Click on "3" Contact Card
    When Click Send Money on "3" Contact Card
    Then Wait for Send Money form to load
      And Verify Send Money form with empty fields
      And Verify Send Money form with empty Security Question Answer fields

  Scenario: Verify send money form with values and proceed to review
    Given Enter amount "0.01" in Send Money form
    When Select From your Account on Send Money Form
      And Enter message "Sending you some money via Automated Cases... just because you are special" in Send Money form
      And Input Security question and answer on Send Money Form
      And Select Continue Button on Send Money Form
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
      And Click on Cancel link on money you sent table list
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