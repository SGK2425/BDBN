@PS-2949 @DisputeInlineErrors

Feature: Verify error messages for all dispute reason flows

  @PS-3802
  Scenario: PS-3802 - Select a disputable transaction to validate dispute error messages
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3886
  Scenario: PS-3886 - Verify error messages for dispute reason - I did not authorize this transaction
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
    When Select Dispute this transaction link from transaction details screen
      And Select dispute reason as - I did not authorize this transaction
    Then Verify error for have you contacted the merchant question No
      And Verify error for have you already cancelled credit card and proceed
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Verify review screen is displayed
      And Exit from the dispute flow
      And Confirm the transaction list screen is displayed

  @PS-3887
  Scenario: PS-3887 - Verify error messages for dispute reason - I'm still being charged for a cancelled subscription or recurring charge
    Given Select a transaction from transaction list screen
     And Transaction details screen displayed screen as expected
    When Select Dispute this transaction link from transaction details screen
      And Select dispute reason as - I'm still being charged for a cancelled subscription or recurring charge
    Then Verify error for have you contacted the merchant question No
      And Verify error for What date did you make the cancellation question
      And Verify error for What was your method of cancellation question
      And Verify error for Do you have proof of cancellation question
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Verify review screen is displayed and exit from the dispute flow
      And Confirm the transaction list screen is displayed

  @PS-3884
  Scenario: PS-3884 - Verify error messages for dispute reason - I was charged but never received the merchandise or service
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
    When Select Dispute this transaction link from transaction details screen
      And Select dispute reason as - I was charged but never received the merchandise or service
    Then Verify error for have you contacted the merchant question Yes
      And Verify error for How have you attempted to resolve the situation with them so far question
      And Verify error for What was expected but not provided question
      And Verify error for What date did you expect the delivery or service question
      And Verify review screen is displayed and exit from the dispute flow
      And Confirm the transaction list screen is displayed

  @PS-3883
  Scenario: PS-3883 - Verify error messages for dispute reason - I was double-charged/I used another payment method
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
    When Select Dispute this transaction link from transaction details screen
      And Select dispute reason as - I was double-charged/I used another payment method
      And Verify soft warning screen and select continue
    Then Verify error for have you contacted the merchant question No
      And Verify error for Did you use another payment method question
      And Verify error for Do you have documentation question and select Yes, and Verify Heads Up text
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Verify review screen is displayed and exit from the dispute flow
      And Confirm the transaction list screen is displayed

  @PS-3888
  Scenario: PS-3888 - Verify error messages for dispute reason - I was charged the wrong amount
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
    When Select Dispute this transaction link from transaction details screen
      And Select dispute reason as - I was charged the wrong amount
      And Verify soft warning screen and select continue
    Then Verify error for have you contacted the merchant question No
      And Verify error for Do you have documentation question and select Yes
      And Verify error for receipt amount
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Verify review screen is displayed and exit from the dispute flow
      And Confirm the transaction list screen is displayed

  @PS-3882
  Scenario: PS-3882 - Verify error messages for dispute reason - I never received the refund I was promised
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
    When Select Dispute this transaction link from transaction details screen
      And Select dispute reason as - I never received the refund I was promised
      And Verify soft warning screen and select continue
    Then Verify error for have you contacted the merchant question No
      And Verify error for Do you have documentation question and select Yes, and Verify Heads Up text
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Verify review screen is displayed and exit from the dispute flow
      And Confirm the transaction list screen is displayed

  @PS-3885
  Scenario: PS-3885 - Verify error messages for dispute reason - Other
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
    When Select Dispute this transaction link from transaction details screen
      And Select dispute reason as - Other
    Then Verify error for have you contacted the merchant question Yes
      And Verify error for How have you attempted to resolve the situation with them so far question
      And Verify error for Please describe your dispute with the merchant in as much detail as possible question
      And Verify error for What date did you attempt a resolution question
      And Verify review screen is displayed and exit from the dispute flow
      And Confirm the transaction list screen is displayed

