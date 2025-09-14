@BOS-BankSecureForms
Feature: BOS API - Bank Secure Forms within BMO

  Scenario: BOS API - Bank Secure Forms Init Consolidate Statement
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Secure Forms - Bank Secure Forms Init Consolidate Statement
    Then BOS - Secure Forms - Init Consolidate Statement Unknown message

  Scenario: BOS API - Bank Secure Forms Consolidate Statement
    Given BOS - Secure Forms - Bank Secure Forms Consolidate Statement
    Then BOS - Secure Forms - Consolidate Statement Unknown message
    Then BOS - Secure Forms - Consolidate Statement "400" message

  Scenario: BOS API - Bank Secure Forms Investigate Bill Payment
    Given BOS - Secure Forms - Bank Secure Forms Investigate Bill Payment
    Then BOS - Secure Forms - Investigate Bill Payment Unknown message

  Scenario: BOS API - Bank Secure Forms Stop Single Cheque
    Given BOS - Secure Forms - Bank Secure Forms Stop Single Cheque Payment
    Then BOS - Secure Forms - Stop Single Cheque Payment Unknown message

  Scenario: BOS API - Bank Secure Forms Stop Series Cheque
    Given BOS - Secure Forms - Bank Secure Forms Stop Series Cheque Payment
    Then BOS - Secure Forms - Stop Series Cheque Payment Unknown message

  Scenario: BOS API - Bank Secure Forms Stop PreAuthorized Debit Payment
    Given BOS - Secure Forms - Bank Secure Forms Stop PreAuthorized Debit Payment
    Then BOS - Secure Forms - Stop PreAuthorized Debit Payment Unknown message

  Scenario: BOS API - Credit Card Secure Forms Init BillPayment
    Given BOS - Sign In : Verify Credential and Authenticate
    Given BOS - Secure Forms - Init BillPayment
    Then BOS - Secure Forms - Init BillPayment Unknown error message

  Scenario: BOS API - Bank Secure Forms Init BillPayment
    Given BOS - Sign In : Verify Credential and Authenticate
    Given BOS - Secure Forms - Init BillPayment
    Then BOS - Secure Forms - Init BillPayment Unknown error message

  Scenario: BOS API - Purchase Secure Forms Init Get FxRate (NEW)
    Given BOS - Secure Forms - Bank Secure Forms Get FxRate
    Then BOS - Secure Forms - Bank Secure Forms Get FxRate Unknown message

  Scenario: BOS API - Purchase Secure Forms Order Cheque Image (NEW)
    Given BOS - Secure Forms - Bank Secure Forms Order Cheque Image
    Then BOS - Secure Forms - Bank Secure Forms Order Cheque Image Unknown message