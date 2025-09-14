@Dispute @PS-3519 @DisputeEditsForDoubleCharged @DisputeEdits

Feature: [Mobile] Verify dispute reasons edit functionality

  Scenario: Navigate to transaction list screen to validate dispute form edits
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3924
  Scenario: PS-3924 - Verify edit details in Dispute form for reason - "I was double-charged/I used another payment method"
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
      And Edit - Have you contacted the merchant question and select No
      And Edit - Did you use another payment method question as - Debit card
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen

  @PS-3925
  Scenario: PS-3925 - Verify and edit payment method - No, only this BMO credit card
    Given Dispute review screen is displayed
    When Edit - Did you use another payment method question as - BMO credit card
    Then Verify all the dispute details displayed under review screen

  @PS-3926
  Scenario:PS-3926 - Verify and edit payment method - Debit card
    Given Dispute review screen is displayed
    When Edit - Did you use another payment method question as - Debit card
    Then Verify all the dispute details displayed under review screen

  @PS-3927
  Scenario:PS-3927 - Verify and edit Cancellation method - Cash
    Given Dispute review screen is displayed
    When Edit - Did you use another payment method question as - Cash
    Then Verify all the dispute details displayed under review screen
     And Submit dispute form and verify confirmation screen and dismiss screen
