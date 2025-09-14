@BOS-Malicious-CCSecureForms
Feature: BOS Malicious Test

  Scenario: BOS - Sign In - Verify Credential and Authenticate
    Given BOS - Sign In : Verify Credential and Authenticate

  Scenario: BOS - BOS Malicious Test - Verify Request Statement Copy Malicious
    Then BOS - Secure Forms : Verify Request Statement Copy Malicious

  Scenario: BOS - BOS Malicious Test - Request Statement Copy Malicious
    Then BOS - Secure Forms : Request Statement Copy Malicious

  Scenario: BOS - BOS Malicious Test - PreAuth BillPayment Malicious
    Then BOS - Secure Forms : PreAuth BillPayment Malicious

  Scenario: BOS - BOS Malicious Test - Credit Limit Increase Malicious
    Then BOS - Secure Forms : Credit Limit Increase Malicious

  Scenario: BOS - BOS Malicious Test - Credit Limit Decrease Malicious
    Then  BOS - Secure Forms : Credit Limit Decrease Malicious

  Scenario: BOS - BOS Malicious Test - Init PreAuth BillPayment Malicious
    Then  BOS - Secure Forms : Init PreAuth BillPayment Malicious

  Scenario: BOS - BOS Malicious Test - Add Authorized User Malicious
    Then BOS - Secure Forms : Add Authorized User Malicious




