@Dispute @PS-3517 @DisputeEditsForNeverReceivedRefund @DisputeEdits

Feature: [Mobile] Verify dispute reasons edit functionality

  Scenario: Navigate to transaction list screen to validate dispute form edits
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3930
  Scenario: PS-3930 - Verify edit details in Dispute form for reason - "I never received the refund I was promised"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I never received the refund I was promised
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Do you have documentation screen and select - Yes, and Verify Heads Up text
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Edit - Have you contacted the merchant question and select No
      And Edit - Do you have documentation like a receipt, statement or invoice to support your dispute - No
    Then Verify unable to dispute flow window and dismiss

  @PS-3931
  Scenario: PS-3931 - Verify and edit do you have documentation - Yes and submit dispute
    Given Confirm the transaction list screen is displayed
      And Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I never received the refund I was promised
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Do you have documentation screen and select - Yes, and Verify Heads Up text
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Edit - Have you contacted the merchant question and select No
      And Edit - Do you have documentation like a receipt, statement or invoice to support your dispute - Yes
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen
