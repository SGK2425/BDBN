@Dispute @PS-3440 @DisputeEditsForDidNotAuthorize @DisputeEdits

Feature: [Mobile] Verify dispute reasons edit functionality

  Scenario: PS-3879 - Navigate to transaction list screen to validate dispute form edits
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3916
  Scenario: PS-3916 Verify edit details in Dispute form for reason - "I did not authorize this transaction"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I did not authorize this transaction
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Edit - Have you contacted the merchant question for did not authorise reason to Yes
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen

  @PS-3921
    Scenario: PS-3921 Edit and verify Any additional information that will help us resolve this dispute and submit dispute form
      Given Dispute review screen is displayed
#       Below line is commented due to button (YES/NO) selection for - 'Have you already cancelled CC' is not working when 2 Yes & 2 No buttons present on the screen
#      When edit - Have you contacted the merchant question for did not authorise reason to No
        And Edit - Any additional information that will help us resolve this dispute question
      Then Verify all the dispute details displayed under review screen
        And Submit dispute form and verify confirmation screen and dismiss screen
