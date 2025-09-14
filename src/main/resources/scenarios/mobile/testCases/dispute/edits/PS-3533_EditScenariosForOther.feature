@Dispute @PS-3533 @DisputeEditsForOther @DisputeEdits

Feature: [Mobile] Verify dispute reasons edit functionality

  Scenario: Navigate to transaction list screen to validate dispute form edits
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3932
  Scenario: PS-3932 - Verify edit details in Dispute form for reason - "Other"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - Other
      And Verify Have you contacted the merchant screen and select - Yes
      And Enter message to How have you attempted field "Called up the merchant and raised ticket"
      And Enter message to describe your dispute with merchant "Have dealt with merchant earlier and provided billing details"
      And Select a random yet valid calendar date
      And Select next button
      And Edit - How have you attempted to resolve the situation with them so far question
      And Edit - Please describe your dispute with the merchant in as much detail as possible question
    Then Verify all the dispute details displayed under review screen

  @PS-3933
  Scenario: PS-3933 - Verify edits for Dispute reason - Other when have you contacted the merchant selected No
    Given Dispute review screen is displayed
    When Edit - Have you contacted the merchant question for Other and select No
      And Edit - Please describe your dispute with the merchant in as much detail as possible question
      And Edit - What date did you attempt a resolution question
    Then Verify all the dispute details displayed under review screen
     And Submit dispute form and verify confirmation screen and dismiss screen