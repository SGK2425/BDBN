@BOS-AccountDetails
Feature: BOS API - Account Details

  Scenario: BOS - Bank Accounts Details - Bank Accounts Details Init Download transaction
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Bank Accounts Details - Bank Accounts Details Init Download transactions
      And BOS - Bank Accounts Details - Bank Accounts Details Init Download transactions Unknown Message

  Scenario: BOS - Bank Accounts Details - Bank Accounts Details Download transaction
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Bank Accounts Details - Bank Accounts Details Download transactions
      And BOS - Bank Accounts Details - Bank Accounts Details Download transactions Unknown Message