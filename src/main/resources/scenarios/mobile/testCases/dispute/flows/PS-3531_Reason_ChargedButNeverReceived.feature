@PS-3531 @DisputeChargedButNoMerchandise @Dispute
Feature: PS-3531 - [Mobile] Submit a Dispute for reason - "I was charged but never received the merchandise"

  @PS-3531
  Scenario: PS-3531 - Verify Credit Card transaction list for reason - "I was charged but never received the merchandise"
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3531
  Scenario: PS-3531 - Verify enter details in Dispute form and Verify Review Screen for reason - "I was charged but never received the merchandise"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I was charged but never received the merchandise or service
      And Verify Have you contacted the merchant screen and select - Yes
      And Enter message to How have you attempted field "Called up the merchant and raised ticket"
      And Enter message to What was expected but not provided "Expected an headset and 2 speakers"
      And Select a random yet valid calendar date
      And Select next button
    Then Verify all the dispute details displayed under review screen

  @PS-3531
  Scenario: PS-3531 - Verify Submit Dispute for reason - "I was charged but never received the merchandise"
    Given Submit dispute form
    When Verify dispute confirmation screen content and select all done
    Then Confirm the transaction list screen is displayed