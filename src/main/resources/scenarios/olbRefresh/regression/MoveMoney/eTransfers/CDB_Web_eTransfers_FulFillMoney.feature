@Web-Regression-FulFillMoney @BDBN-1610 @BDBN-1806 @BDBN-1704 @BDBN-1706 @BDBN-1705 @BDBN-1816 @BDBN-9207
Feature: Regression - FullFill Money Forms / Review / Send and Confirm

  @Fulfill001
  Scenario: Navigate to FulFill Money Form via Bridge link or FulFill link
    Given BOS - Sign In : Switch to Another EMT User
      And CHS - EMT: Get and Save EMT Profile ID
      And CHS - EMT: Setup: Cancel pending Money Requests that were initiated before "4" hours
    Then Send a Money Request via API and use token to Navigate to FulFill Money Form

  @Fulfill002
  Scenario: Verify FullFill Money form, Enter Details and Proceed to Review
    Given BOS - Sign In : Switch to Original User
      And BOS: Get Details for the money fulfill request for the token
      And Login customer with card number
    When Verify FulFill Money form and Inline Errors
    Then Select Account in FulFill Money form and Proceed to Review

  @Fulfill003
  Scenario: Verify Review Screen, Proceed to Confirmation
    Given Verify FulFill Money Review screen and Select Accept Request

  @Fulfill004
  Scenario: Verify Confirmation Screen and Dismiss it
    Given Wait and Verify FulFill Money Confirmation screen
    Then Dismiss FulFill Money Confirmation and Wait for Account Summary

  @FulfillErr001
  Scenario: Verify Fulfill EMT Landing page Error when logged in the same user requested
    Given BOS - Sign In : Switch to Original User
      And CHS - EMT: Setup: Cancel pending Money Requests that were initiated before "4" hours
      And Send a Money Request via API and use token to Navigate to FulFill Money Form
      And Login customer with card number
    When Verify Tabs on ETransfer screen
    Then Verify 'Request is being responded to by the same bank card that sent it' Error Landing page

  @FulfillErr002
  Scenario: Verify FullFill EMT Landing page Error when using Invalid Token
    Given Use an Invalid token to Navigate to FulFill Money Form
      And Login customer with card number
    When Verify Tabs on ETransfer screen
    Then Verify 'Invalid Fulfill Token' Error Landing page

  @FulfillMoneySmallBusiness
  Scenario: Verify FullFill EMT navigate to Online Banking for business
    Given Use an Invalid token to Navigate to FulFill Money Form
    When Click on 'Continue' on Online Banking for business tile
    Then Verify Online Banking for business page can be opened from Fulfill Deeplink
