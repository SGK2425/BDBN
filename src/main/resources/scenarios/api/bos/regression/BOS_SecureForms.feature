@BOS-CreditSecureForms
Feature: BOS API -  Credit Card (Linked Debit) Secure Forms within BMO

  Scenario: BOS API - Credit Card Secure Forms PreAuth BillPayment
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Secure Forms - PreAuth BillPayment
    And BOS - Secure Forms - PreAuth BillPayment error message
