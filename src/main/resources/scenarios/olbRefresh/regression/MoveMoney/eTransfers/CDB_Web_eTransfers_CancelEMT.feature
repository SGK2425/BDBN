@Web-Regression-CancelEMT @BDBN-1611 @BDBN-5426 @BDBN-5425 @BDBN-2008 @BDBN-9207
Feature: Regression - Cancel Request Money Forms / Review / Confirm

  Scenario: Pre-Condition - Login with E-Transfer Card - Money You sent Tab
    Given CHS - EMT: Get and Save EMT Profile ID
      And CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts
      And Send a Money Transfer via API
      And Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
    When Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed
      And Click on E Transfer HistoryTab on ETransfer
    Then Click on Money You Sent Tab

  @CancelEMT004
  Scenario: Verify Cancel Money Transfer form/review screen and exit - Table list
    Given Click on Cancel link on money you sent table list
      And Verify Cancel E-Transfer form and Inline Errors
      And Select account and enter message "Automation Test Cancel" on Cancel Money Request form and proceed to review
      And Verify Cancel Money Transfer Review screen
    Then Click on Exit and Close the Review Cancel Transfer screen

  @CancelEMT005
  Scenario: Verify Cancel Money Transfer form/review/confirmation - Details page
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