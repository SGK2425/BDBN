@Web-Regression-EMT-Alt-NoDebit @BDBN-1823 @BDBN-10087
Feature: Regression - Non Debit Account - Receive/Fulfill DeepLink Flows

  ##FULFILL Deeplink Alternative Path for the non debit Account flow
  Scenario: Navigate to FulFill Money Form via Bridge link or FulFill link
    Given BOS - Sign In : Switch to Another EMT User
      And CHS - EMT: Get and Save EMT Profile ID
      And CHS - EMT:  Cancel all pending Money Requests
    Then Send a Money Request via API and use token to Navigate to FulFill Money Form

  @DEEPLINKALTFLOW002
  Scenario: Verify FullFill Money form, Enter Details and Proceed to Review
    Given BOS - Sign In : Switch to Original User
      And BOS: Get Details for the money fulfill request for the token
    When Login customer with card number
      And Verify Tabs on ETransfer screen
    Then Verify 'Open an account' state ETransfer Landing page