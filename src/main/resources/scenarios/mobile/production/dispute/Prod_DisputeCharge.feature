@Prod-DisputeCharge
Feature: Production - Verify Dispute A Charge By Editing Editing Questions and Reason

  Scenario: Verify all Dispute Reasons available for disputable transaction
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
      And Verify recent transactions and select transaction filter as necessary
      And Confirm the transaction list screen is displayed
    When Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
    Then Verify all dispute reasons displayed as expected

  Scenario: Verify error messages for dispute reason - I'm still being charged for a cancelled subscription or recurring charge
    Given Select dispute reason as - I'm still being charged for a cancelled subscription or recurring charge
    When Verify error for have you contacted the merchant question No
      And Verify error for What date did you make the cancellation question
      And Verify error for What was your method of cancellation question
      And Verify error for Do you have proof of cancellation question
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    Then Verify all the dispute details displayed under review screen

  Scenario: Verify Edit form via Review Screen for dispute reason - I'm still being charged for a cancelled subscription or recurring charge
    Given Dispute review screen is displayed
    When Edit - Have you contacted the merchant question and select Yes
      And Edit - What date did you make the cancellation question
      And Edit - What was your method of cancellation and select - Other
      And Edit - Do you have proof of cancellation question as No
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen

  Scenario: Verify Submit Dispute for reason - "I'm still being charged for a cancelled subscription or recurring charge"
    Given Submit dispute form
    When Verify dispute confirmation screen content and select all done
    Then Confirm the transaction list screen is displayed
