@PS-3458 @DisputeCancelledSubscription @Dispute
Feature: PS-3458 - [Mobile] Submit a Dispute for reason - "I'm still being charged for a cancelled subscription or recurring charge"

  @PS-3666
  Scenario: PS-3666 - Verify Credit Card transaction list for reason - "I'm still being charged for a cancelled subscription or recurring charge"
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3666
  Scenario: PS-3666 - Verify enter details in Dispute form and Verify Review Screen for reason - "I'm still being charged for a cancelled subscription or recurring charge"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I'm still being charged for a cancelled subscription or recurring charge
      And Verify Have you contacted the merchant screen and select - Yes
      And Select a random yet valid calendar date
      And Select next button
      And Verify Cancellation method screen and select Cancellation method as - Email
      And Verify Do you have proof of Cancellation screen and select - Yes
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    Then Verify all the dispute details displayed under review screen

  @PS-3666
  Scenario: PS-3666 - Verify Submit Dispute for reason - "I'm still being charged for a cancelled subscription or recurring charge"
    Given Submit dispute form
    When Verify dispute confirmation screen content and select all done
    Then Confirm the transaction list screen is displayed
