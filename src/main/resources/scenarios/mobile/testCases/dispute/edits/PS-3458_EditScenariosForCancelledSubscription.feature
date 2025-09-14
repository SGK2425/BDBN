@Dispute @PS-3458 @DisputeEditsForCancelledSubscription @DisputeEdits

Feature: [Mobile] Verify dispute reasons edit functionality

  @PS-3879
  Scenario: PS-3879 - Navigate to transaction list screen to validate dispute form edits
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3917
  Scenario: PS-3917 - Verify edit details in Dispute form for reason - "I'm still being charged for a cancelled subscription or recurring charge"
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
      And Edit - Have you contacted the merchant question and select Yes
      And Edit - What date did you make the cancellation question
      And Edit - What was your method of cancellation and select - Email
      And Edit - Do you have proof of cancellation question as No
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen

  @PS-3918
  Scenario:PS-3918 - Verify and edit Cancellation method - Online
    Given Dispute review screen is displayed
    When Edit - What was your method of cancellation and select - Online
    Then Verify all the dispute details displayed under review screen

  @PS-3919
  Scenario:PS-3919 - Verify and edit Cancellation method - Phone
    Given Dispute review screen is displayed
    When Edit - What was your method of cancellation and select - Phone
    Then Verify all the dispute details displayed under review screen

  @PS-3920
  Scenario:PS-3920 - Verify and edit Cancellation method - Other
    Given Dispute review screen is displayed
    When Edit - What was your method of cancellation and select - Other
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen
