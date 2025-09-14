@Dispute @PS-3484 @DisputeEditSubmitForChargedWrongAmount @DisputeEdits

Feature: [Mobile] Verify dispute edits and submit functionality for charged wrong amount

  Scenario: Navigate to transaction list screen to validate dispute form edits
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3963
  Scenario: PS-3963 Verify edits for Have you contacted Merchant and submit dispute for Charged wrong amount
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I was charged the wrong amount
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Do you have documentation screen for charged wrong amount and select - Yes
      And Enter amount "10.50" in receipt amount and select next
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    Then Verify all the dispute details displayed under review screen
    When Edit - Have you contacted the merchant question and select No
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3964
  Scenario: PS-3949 Verify edits for receipt amount and submit dispute for Charged wrong amount
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I was charged the wrong amount
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Do you have documentation screen for charged wrong amount and select - Yes
      And Enter amount "10.50" in receipt amount and select next
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    Then Verify all the dispute details displayed under review screen
    When Edit - receipt amount to "20.20" for Do you have documentation like a receipt, statement or invoice
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen