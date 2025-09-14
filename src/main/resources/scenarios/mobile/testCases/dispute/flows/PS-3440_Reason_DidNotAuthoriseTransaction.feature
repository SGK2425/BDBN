@PS-3440 @DisputeDidNotAuthorize @Dispute
Feature: PS-3440 - [Mobile] Submit a Dispute for reason - "I did not authorize this transaction"

  @PS-3662
  Scenario: PS-3662 - Verify Credit Card transaction list for reason - "I did not authorize this transaction"
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3662
  Scenario: PS-3662 - Verify enter details in Dispute form and Verify Review Screen for reason - "I did not authorize this transaction"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I did not authorize this transaction
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    Then Verify all the dispute details displayed under review screen

  @PS-3662
  Scenario: PS-3662 - Verify Submit Dispute for reason - "I did not authorize this transaction"
    Given Submit dispute form
    When Verify dispute confirmation screen content and select all done
    Then Confirm the transaction list screen is displayed

