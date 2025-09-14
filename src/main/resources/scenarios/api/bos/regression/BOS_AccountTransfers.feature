@BOS-AccountTransfers
Feature: BOS API - Account Transfers within BMO

  Scenario: BOS API - Account Transfers - Init Transfer
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Account Transfers : Init Transfer

  Scenario: BOS API - Account Transfers - Transfer V02 - Once
    Given BOS - Account Transfers : Transfer V02

  Scenario: BOS API - Account Transfers - Transfer V02 - Recurring
    Given BOS - Account Transfers : Transfer V02 - Default Recurring Transfer

  Scenario: BOS API - Account Transfers - Get Transfer History
    Given BOS - Account Transfers : Get Transfer History

  Scenario: BOS API - Account Transfers - Get Scheduled Transfer List
    Given BOS - Account Transfers : Get Scheduled Transfer List

  Scenario: BOS API - Account Transfers - Cancel Scheduled Transfer
    Given BOS - Account Transfers : Cancel All Scheduled Transfers Created in Session

  Scenario: BOS API - Account Transfers - Transfer Cross Currency Credit Acct (NEW)
    Given BOS - Account Transfers : Transfer Cross Currency Credit Acct
      And BOS - Account Transfers : Transfer Cross Currency Credit Acct - 400 Error
      And BOS - Account Transfers : Transfer Cross Currency Credit Acct - Unknown Error

  Scenario: BOS API - Account Transfers - Exchange Rate
    Given BOS - Account Transfers : Exchange Rate