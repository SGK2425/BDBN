@Web-Regression-ReceiveMoney @BDBN-1817 @BDBN-1599 @BDBN-1777 @BDBN-1603 @BDBN-1605 @BDBN-2031 @BDBN-1605 @BDBN-1816 @BDBN-9207
Feature: Regression - Request Money Forms / Review / Deposit and Confirm

  @ReceiveEMT001
  Scenario: Navigate to Receive Money Form via Bridge link or Receive link
    Given BOS - Sign In : Switch to Another EMT User
      And CHS - EMT: Get and Save EMT Profile ID
      And CHS - EMT: Cancel all pending Money Transfers
    When Send a Money Transfer via API and use token to Navigate to Receive Money Form

  @ReceiveEMT002
  Scenario: Verify Receive Money form, Enter Details and Proceed to Review
    Given BOS - Sign In : Switch to Original User
      And BOS: Get Details for the money received request for the token
      And Login customer with card number
    When Verify Receive Money form and Inline Errors
    Then Enter details in Receive Money form and Proceed to Review

  @ReceiveEMT003
  Scenario: Verify Review Screen, Proceed to Confirmation
    Given Verify Receive Money Review screen and Select Deposit Money

  @ReceiveEMT004
  Scenario: Verify Confirmation Screen, Navigate to AutoDeposit form and Dismiss it
    Given Wait and Verify Receive Money Confirmation screen
    #TODO: Uncomment the below steps post https://jira.bmogc.net/browse/BDBN-12623
    #When Select 'Setup Now' to get to Auto Deposit Registration form.
    #Then Verify Autodeposit Registration form
      #And Click Cancel to Close Autodeposit Registration Form
      #And Wait for Interac eTransfer landing page is displayed
    When Dismiss Receive Money Confirmation and Wait for Account Summary
    Then Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed

  @ReceiveEMT005
  Scenario: Navigate to ETransfer History and verify Received details
    Given Click on E Transfer HistoryTab on ETransfer
    When Click on Money You Received Tab
      And Verify Columns in Money You Received Table
    Then Verify money you received details in Money received history
      And Click on e-Transfer History breadcrumb link

  @ReceiveErr001
  Scenario: Verify Receive EMT Landing page Error when logged in the same user that sent Money transfer
    Given BOS - Sign In : Switch to Original User
      And CHS - EMT: Cancel all pending Money Transfers
      And Send a Money Transfer via API and use token to Navigate to Receive Money Form
      And Login customer with card number
    When Verify Tabs on ETransfer screen
    Then Verify 'Sent Money is being received to by the same bank card that sent it' Error Landing page

  @ReceiveErr002
  Scenario: Verify Receive EMT Landing page Error when using Invalid Token
    Given Use an Invalid token to Navigate to Receive Money Form
      And Login customer with card number
    When Verify Tabs on ETransfer screen
    Then Verify 'Invalid Receive Token' Error Landing page

  @ReceiveMoneySmallBusiness
  Scenario: Verify Receive EMT navigate to Online Banking for business
    Given Use an Invalid token to Navigate to Receive Money Form
    When Click on 'Continue' on Online Banking for business tile
    Then Verify Online Banking for business page can be opened from Receive Deeplink