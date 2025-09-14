@Web-Sanity-FulFillMoney

Feature: Sanity - FullFill Money Forms / Review / Send and Confirm

    @CDB_SAN_FulFillMoney_0001
  Scenario: Navigate to FulFill Money Form via Bridge link or FulFill link
    Given BOS - Sign In : Switch to Another EMT User
      And CHS - EMT: Get and Save EMT Profile ID
    Then Send a Money Request via API and use token to Navigate to FulFill Money Form

    @CDB_SAN_FulFillMoney_0002
  Scenario: Verify FullFill Money form, Enter Details and Proceed to Review
    Given BOS - Sign In : Switch to Original User
      And BOS: Get Details for the money fulfill request for the token
      And Login customer with card number
    When Verify FulFill Money form and Inline Errors
    Then Select Account in FulFill Money form and Proceed to Review

    @CDB_SAN_FulFillMoney_0003
  Scenario: Verify Review Screen, Proceed to Confirmation
    Given Verify FulFill Money Review screen and Select Accept Request

    @CDB_SAN_FulFillMoney_0004
  Scenario: Verify Confirmation Screen and Dismiss it
    Given Wait and Verify FulFill Money Confirmation screen
    Then Dismiss FulFill Money Confirmation and Wait for Account Summary