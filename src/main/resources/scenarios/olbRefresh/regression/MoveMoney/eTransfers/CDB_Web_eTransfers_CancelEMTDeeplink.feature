@Web-Regression-CancelEMTDeeplink @BDBN-1611 @BDBN-5426 @BDBN-5425 @BDBN-1825 @BDBN-8997 @BDBN-1714 @BDBN-1816
Feature: Regression - Deeplink - Cancel Request Money Forms / Review / Confirm

  Scenario: Navigate to Cancel Money Request Form via Bridge link or Cancel link
    Given CHS - EMT: Get and Save EMT Profile ID
      And CHS - EMT: Cancel all pending Money Transfers
    When Send a Money Transfer via API and use token to Navigate to Cancel Money Form

  @CancelEMT001
  Scenario: Verify Cancel Money Transfer form, Enter Details and Proceed to Review
    Given Login customer with card number
    When Verify Cancel E-Transfer form and Inline Errors
    Then Select account and enter message "Automation Test Cancel" on Cancel Money Request form and proceed to review

  @CancelEMT002
  Scenario: Verify Cancel Money Transfer Review Screen, Proceed to Confirmation
    Given Verify Cancel Money Transfer Review screen
    Then Click on Cancel E Transfer Button on Review Screen

  @CancelEMT003
  Scenario: Verify Confirmation Screen
    Given Wait and Verify Cancel Money Transfer Confirmation screen

  Scenario: Clean up in case UI transaction
    Given BOS - Sign In : Verify Credential and Authenticate
      And BOS - EMT : Get EMT Profile
    When BOS - EMT : Get EMT Transaction History V03
    Then BOS - EMT : Cancel money you sent transfer

  @CancelErr001
  Scenario: Verify Cancel EMT Landing page Error when using Invalid Token
    Given Use an Invalid token to Navigate to Cancel Money Transfer Form
      And Login customer with card number
    When Verify Tabs on ETransfer screen
    Then Verify 'Invalid Cancel Money Transfer Token' Error Landing page

  @CancelMoneySmallBusiness
  Scenario: Verify Cancel EMT navigate to Online Banking for business
    Given Use an Invalid token to Navigate to Cancel Money Transfer Form
    When Click on 'Continue' on Online Banking for business tile
    Then Verify Online Banking for business page can be opened from Cancel Deeplink