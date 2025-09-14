@BOS-Malicious-MortgageSecureForms
Feature: BOS Malicious Mortgage Secure Forms

  Scenario: BOS - Sign In - Verify Credential and Authenticate
    Given BOS - Sign In : Verify Credential and Authenticate

  Scenario: BOS - BOS Malicious Test - Mortgage Secure Form LumpSumPayment Malicious
    Then BOS - Secure Forms : Mortgage Secure Form LumpSumPayment Malicious

  Scenario: BOS - BOS Malicious Test - Mortgage Secure Form Skip Payment Malicious
    Then BOS - Secure Forms : Mortgage Secure Form Skip Payment Malicious

  Scenario: BOS - BOS Malicious Test - Mortgage Secure Form Increase Payments Malicious
    Then BOS - Secure Forms : Mortgage Secure Form Increase Payments Malicious