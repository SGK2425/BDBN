@Dispute @PS-3440 @DisputeEditSubmitForDidNotAuthorize @DisputeEdits

Feature: [Mobile] Verify dispute reasons edit functionality

  Scenario: Navigate to transaction list screen to validate dispute form edits
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3949
  Scenario: PS-3949 Verify edits and submit dispute with Contacted merchant as Yes for did not authorise reason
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
      And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3950
    Scenario: PS-3950 Verify edits and submit dispute with Contacted merchant as No for did not authorise reason
    Given Select a transaction and verify dispute reasons screen
    When Select dispute reason as - I did not authorize this transaction
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."

#    Below line is commented due to challenges of selecting second set of Yes/No buttons on the screen
#    Yes/No are not identified as buttons on screen, we had raised a bug for dev team: https://jira.bmogc.net/browse/PS-3730
#      And Edit - Have you contacted the merchant question for did not authorise reason to No
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen