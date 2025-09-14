@Dispute @PS-3531 @DisputeEditSubmitForChargedButNeverReceived @DisputeEdits

Feature: [Mobile] Verify dispute reasons edit functionality

  Scenario: Navigate to transaction list screen to validate dispute form edits
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3957
  Scenario: PS-3957 Verify edit for How have you attempted and submit dispute with Charged but never received reason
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
      And Edit - How have you attempted to resolve the situation with them so far question
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3958
  Scenario: PS-3958 Verify edit for What was expected and submit dispute with Charged but never received reason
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
      And Edit - What was expected but not provided question
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3959
  Scenario: PS-3959 Verify edit and submit for Have you contacted merchant using Charged but never received reason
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
    When Edit - Have you contacted the merchant question for Charged but never received to - No
      And Navigate to dispute review screen
    Then Verify all the dispute details displayed under review screen
    And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3960
  Scenario: PS-3960 Verify edit and submit for what date did you expect delivery using Charged but never received reason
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
      And Edit - What date did you expect the delivery or service question
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen