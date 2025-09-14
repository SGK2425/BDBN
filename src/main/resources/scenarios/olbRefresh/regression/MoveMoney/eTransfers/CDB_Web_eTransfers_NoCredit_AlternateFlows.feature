@Web-Regression-EMT-Alt-NoCredit @BDBN-9186 @BDBN-1823 @BDBN-10087
Feature: Regression - Non Credit Account - Auto Deposit Error Banners / Cancel DeepLink Flows

  Scenario: Pre-Condition - Delete all Auto Deposit Registrations
    Given BOS - Sign In : Verify Credential and Authenticate
      And CHS - EMT: Get and Save EMT Profile ID
      And BOS - EMT : Get EMT Profile
      And Get Registered EMT Email Address
    Then CHS - EMT: Delete all AutoDeposit Registrations

  Scenario: Login and Navigate to Interac E-Transfer
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed

  Scenario: Verify your e-Transfer email address
    Given Verify ETransfer Email Address on the Send or Request Money Tab

  @EMTALT001
  Scenario: Click on Add Email from Landing Page
    When Click on Add Email Button in AutoDeposit Settings on Landing Page
    Then Verify 'No Account to Credit' Error Banner on Landing page

  @EMTALT002
  Scenario: Verify Empty state Manage AutoDeposit Page
    When Click on Manage AutoDeposit Tab on ETransfer
    Then Verify No Account To credit Auto Deposit Table Empty State

  Scenario: Add an AutoDeposit from BOS Api
    Given CHS - EMT: Add "1" Auto Deposit Registration
    When Navigate to Account Summary page
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed
    Then Click on Manage AutoDeposit Tab on ETransfer
      And Wait for the AutoDeposit list to load

  @EMTALT003
  Scenario: Add AutoDeposit from Manage AutoDeposit
    When Click on Add Email Button on Manage Auto Deposit Tab
    Then Verify 'No Account to Credit' Error Banner on Manage AutoDeposit Tab

  Scenario: Clean up the autoDeposit added
    Given CHS - EMT: Delete all AutoDeposit Registrations

  ##CANCEL Deeplink Alternative Path for the non credit Account flow
  Scenario: Navigate to Cancel Money Request Form via Bridge link or Cancel link
    Given CHS - EMT: Get and Save EMT Profile ID
    When Send a Money Transfer via API and use token to Navigate to Cancel Money Form

  @DEEPLINKALTFLOW003
  Scenario: Try Cancel Money Transfer form and verify Empty state ETransfer Landing Page
    Given Login customer with card number
      And Verify Tabs on ETransfer screen
      And Verify 'Open an account' state ETransfer Landing page

  ##RECEIVE Deeplink Alternative Path for the non debit Account flow
  Scenario: Navigate to Receive Money Form via Bridge link or Receive link
    Given BOS - Sign In : Switch to Another EMT User
    And CHS - EMT: Get and Save EMT Profile ID
    And CHS - EMT: Cancel all pending Money Transfers
    When Send a Money Transfer via API and use token to Navigate to Receive Money Form

  @DEEPLINKALTFLOW001
  Scenario: Verify Receive Money form, Enter Details and Proceed to Review
    Given BOS - Sign In : Switch to Original User
    When Login customer with card number
    And Verify Tabs on ETransfer screen
    Then Verify 'Open an account' state ETransfer Landing page