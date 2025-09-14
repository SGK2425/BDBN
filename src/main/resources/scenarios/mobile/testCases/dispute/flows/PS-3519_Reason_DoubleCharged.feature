@PS-3519 @DisputeDoubleCharged @Dispute
Feature: PS-3519 - [Mobile] Submit a Dispute for reason - "I was double charged"

  @PS-3702
  Scenario: PS-3702 - Verify Credit Card transaction list for reason - "I was double charged"
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3702
  Scenario: PS-3702 - Verify No Proof of receipt / documentation unable to dispute for reason - "I was double charged"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I was double-charged/I used another payment method
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Did you use another Payment method screen and select - Another credit card
      And Verify Do you have documentation screen and select - No
    Then Verify unable to dispute flow window and dismiss
      And Confirm the transaction list screen is displayed

  @PS-3702
  Scenario: PS-3702 - Verify enter details in Dispute form and Verify Review Screen for reason - "I was double charged"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I was double-charged/I used another payment method
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Did you use another Payment method screen and select - Another credit card
      And Verify Do you have documentation screen and select - Yes, and Verify Heads Up text
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    Then Verify all the dispute details displayed under review screen

  @PS-3702
  Scenario: PS-3702 - Verify Submit Dispute for reason - "I was double charged"
    Given Submit dispute form
    When Verify dispute confirmation screen content and select all done
    Then Confirm the transaction list screen is displayed