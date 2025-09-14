@BOS-AccountDetailsFundsOnHold
Feature: BOS API - Account Details Funds On Hold

  Scenario: BOS - Bank Accounts Details - Bank Accounts Details Funds On Hold
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Bank Accounts Details - Bank Accounts Details Get Account Holds
    And BOS - Bank Accounts Details - Bank Accounts Details Get Account Holds Unknown Message