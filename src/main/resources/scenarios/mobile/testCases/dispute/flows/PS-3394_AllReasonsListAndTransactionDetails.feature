@PS-3394 @DisputeReasons @Dispute
Feature: PS-3394 - [Mobile] Transaction Details and All Dispute Reasons List

  @PS-3603
  Scenario: PS-3603 - Verify Credit Card transaction Details
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3603
  Scenario: PS-3603 - Verify All Reasons are shown in list
    Given I landed on the transaction list screen
    When Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
    Then Verify all dispute reasons displayed as expected