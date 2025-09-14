@BOS-MortgageSecureForms
Feature: BOS API - Mortgage Secure Forms

  Scenario: BOS API - Init Lump Sum Payment (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Secure Forms - Mortgage Secure Form Init LumpSumPayment
    And BOS - Secure Forms - Mortgage Secure Form Init LumpSumPayment Unknown message

  Scenario: BOS API - Lump Sum Payment (NEW)
    Then BOS - Secure Forms - Mortgage Secure Form LumpSumPayment
    And BOS - Secure Forms - Mortgage Secure Form LumpSumPayment Unknown message

  Scenario: BOS API - Skip Payment (NEW)
    Then BOS - Secure Forms - Mortgage Secure Form Skip Payment
    And BOS - Secure Forms - Mortgage Secure Form Skip Payment Unknown message

  Scenario: BOS API - Increase Payments (NEW)
    Then BOS - Secure Forms - Mortgage Secure Form Increase Payments
    And BOS - Secure Forms - Mortgage Secure Form Increase Payments Unknown message