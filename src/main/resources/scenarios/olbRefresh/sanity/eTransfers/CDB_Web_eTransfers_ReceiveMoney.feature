@Web-Sanity-ReceiveMoney

Feature: Sanity - Request Money Forms / Review / Deposit and Confirm

    @CDB_SAN_ReceiveMoney_0001
  Scenario: Navigate to Receive Money Form via Bridge link or Receive link
    Given BOS - Sign In : Switch to Another EMT User
      And CHS - EMT: Get and Save EMT Profile ID
      And CHS - EMT: Cancel all pending Money Transfers
    When Send a Money Transfer via API and use token to Navigate to Receive Money Form

    @CDB_SAN_ReceiveMoney_0002
  Scenario: Verify Receive Money form, Enter Details and Proceed to Review
    Given BOS - Sign In : Switch to Original User
      And BOS: Get Details for the money received request for the token
      And Login customer with card number
    When Verify Receive Money form and Inline Errors
    Then Enter details in Receive Money form and Proceed to Review

        @CDB_SAN_ReceiveMoney_0003
  Scenario: Verify Review Screen, Proceed to Confirmation
    Given Verify Receive Money Review screen and Select Deposit Money

    @CDB_SAN_ReceiveMoney_0004
  Scenario: Verify Confirmation Screen, Navigate to AutoDeposit form and Dismiss it
    Given Wait and Verify Receive Money Confirmation screen