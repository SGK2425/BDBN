@BOS-CreditCardSecureForms

Feature: BOS API - Credit Card Secure Forms within BMO

  Scenario: BOS API - Credit Card Secure Forms Decrease Limit
    Given BOS - Sign In : Verify Credential and Authenticate
    When BOS - Secure Forms - Credit Limit Decrease
    Then BOS - Secure Forms - Credit Limit Decrease "400" message
    And BOS - Secure Forms - Credit Limit Decrease Unknown message

  Scenario: BOS API - Credit Card Secure Forms Increase Limit
    Given BOS - Secure Forms - Credit Limit Increase
    Then BOS - Secure Forms - Credit Limit Increase "400" message
    And BOS - Secure Forms - Credit Limit Increase Unknown message

  Scenario: BOS API - Credit Card Secure Forms Init Balance transfer
    Given BOS - Secure Forms - Init Balance transfer
    Then BOS - Secure Forms - Init Balance transfer Unknown error message

  Scenario: BOS API - Credit Card Secure Forms  Balance transfer
    Given BOS - Secure Forms - Balance transfer
    Then BOS - Secure Forms - Balance transfer Unknown error message

  Scenario: BOS API - Secure Forms - Request Statement Copy (NEW)
    Given BOS - Secure Forms : Request Statement Copy
    Then BOS - Secure Forms : Request Statement Copy Invalid Card

  Scenario: BOS API - Secure Forms - Verify Request Statement Copy (NEW)
    Given BOS - Secure Forms : Verify Request Statement Copy
    Then BOS - Secure Forms : Verify Request Statement Copy Invalid Card

