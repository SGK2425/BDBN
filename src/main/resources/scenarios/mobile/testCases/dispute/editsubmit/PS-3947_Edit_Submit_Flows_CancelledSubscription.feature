@Dispute @PS-3947 @DisputeEditSubmitForCancelledSubscription @DisputeEdits

Feature: [Mobile] Verify edit and submit functionality for Charged for Cancelled subscription

  Scenario: PS-3879 - Navigate to transaction list screen to validate dispute form edits
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3944
  Scenario: PS-3944 - Submit dispute with reason Charged for Cancelled subscription when Cancellation method is Email
    Given Select a transaction and verify dispute reasons screen
    When Select dispute reason as - I'm still being charged for a cancelled subscription or recurring charge
      And Verify Have you contacted the merchant screen and select - Yes
      And Select a random yet valid calendar date
      And Select next button
      And Verify Cancellation method screen and select Cancellation method as - Email
      And Verify Do you have proof of Cancellation screen and select - Yes
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Edit - Have you contacted the merchant question and select No
      And Edit - What date did you make the cancellation question
      And Edit - Do you have proof of cancellation question as No
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3945
  Scenario:PS-3945 - Submit dispute with reason Charged for Cancelled subscription when Cancellation method is Online
    Given Select a transaction and verify dispute reasons screen
    When Select dispute reason as - I'm still being charged for a cancelled subscription or recurring charge
      And Verify Have you contacted the merchant screen and select - No
      And Select a random yet valid calendar date
      And Select next button
      And Verify Cancellation method screen and select Cancellation method as - Online
      And Verify Do you have proof of Cancellation screen and select - Yes
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Edit - Have you contacted the merchant question and select Yes
      And Edit - What date did you make the cancellation question
      And Edit - Do you have proof of cancellation question as No
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3946
  Scenario:PS-3946 - Submit dispute with reason Charged for Cancelled subscription when Cancellation method is Phone
    Given Select a transaction and verify dispute reasons screen
    When Select dispute reason as - I'm still being charged for a cancelled subscription or recurring charge
      And Verify Have you contacted the merchant screen and select - Yes
      And Select a random yet valid calendar date
      And Select next button
      And Verify Cancellation method screen and select Cancellation method as - Phone
      And Verify Do you have proof of Cancellation screen and select - Yes
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Edit - Have you contacted the merchant question and select No
      And Edit - What date did you make the cancellation question
      And Edit - Do you have proof of cancellation question as No
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3666
  Scenario:PS-3666 - Submit dispute with reason Charged for Cancelled subscription when Cancellation method is Other
    Given Select a transaction and verify dispute reasons screen
    When Select dispute reason as - I'm still being charged for a cancelled subscription or recurring charge
      And Verify Have you contacted the merchant screen and select - Yes
      And Select a random yet valid calendar date
      And Select next button
      And Verify Cancellation method screen and select Cancellation method as - Other
      And Select next button
      And Verify Do you have proof of Cancellation screen and select - Yes
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Edit - Have you contacted the merchant question and select No
      And Edit - What date did you make the cancellation question
      And Edit - Do you have proof of cancellation question as No
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen