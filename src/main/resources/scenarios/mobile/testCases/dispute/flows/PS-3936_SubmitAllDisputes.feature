@SubmitAllDisputes @Dispute
Feature: PS-3936 - Dispute a transaction using all all 7 dispute reasons

  Scenario: PS-3666 - Verify Credit Card transaction list for reason - "I'm still being charged for a cancelled subscription or recurring charge"
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
      And Confirm the transaction list screen is displayed
      And Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    Then Select dispute reason as - I'm still being charged for a cancelled subscription or recurring charge
      And Verify Have you contacted the merchant screen and select - Yes
      And Select a random yet valid calendar date
      And Select next button
      And Verify Cancellation method screen and select Cancellation method as - Email
      And Verify Do you have proof of Cancellation screen and select - Yes
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
      And Verify all the dispute details displayed under review screen
    When Submit dispute form
    Then Verify dispute confirmation screen content and select all done
      And Confirm the transaction list screen is displayed

  Scenario: PS-3662 - Verify enter details in Dispute form and Verify Review Screen for reason - "I did not authorize this transaction"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I did not authorize this transaction
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    Then Verify all the dispute details displayed under review screen
    When Submit dispute form
    Then Verify dispute confirmation screen content and select all done
      And Confirm the transaction list screen is displayed

  Scenario: PS-3672 - Verify enter details in Dispute form and Verify Review Screen for reason - "I was charged the wrong amount"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I was charged the wrong amount
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Do you have documentation screen for charged wrong amount and select - Yes
      And Enter amount "310.29" in receipt amount and select next
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    Then Verify all the dispute details displayed under review screen
    When Submit dispute form
    Then Verify dispute confirmation screen content and select all done
      And Confirm the transaction list screen is displayed

  Scenario: PS-3845 - Verify enter details in Dispute form and Verify Review Screen for reason - "I never received refund"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I never received the refund I was promised
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Do you have documentation screen and select - Yes, and Verify Heads Up text
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    Then Verify all the dispute details displayed under review screen
    When Submit dispute form
    Then Verify dispute confirmation screen content and select all done
      And Confirm the transaction list screen is displayed

  Scenario: PS-3702 - Verify enter details in Dispute form and Verify Review Screen for reason - "I was double charged"
    Given Select a transaction from transaction list screen
      And Transaction details screen displayed screen as expected
      And Select Dispute this transaction link from transaction details screen
      And Verify all dispute reasons displayed as expected
    When Select dispute reason as - I was double-charged/I used another payment method
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Did you use another Payment method screen and select - Another credit card
      And Verify Do you have documentation screen and select - Yes, and Verify Heads Up text
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    Then Verify all the dispute details displayed under review screen
    When Submit dispute form
    Then Verify dispute confirmation screen content and select all done
      And Confirm the transaction list screen is displayed

  Scenario: PS-3531 - Verify enter details in Dispute form and Verify Review Screen for reason - "I was charged but never received the merchandise"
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
    Then Verify all the dispute details displayed under review screen
    When Submit dispute form
    Then Verify dispute confirmation screen content and select all done
     And Confirm the transaction list screen is displayed

  Scenario: PS-3846 - Verify enter details in Dispute form and Verify Review Screen for reason - "Other"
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
    Then Verify all the dispute details displayed under review screen
    When Submit dispute form
    Then Verify dispute confirmation screen content and select all done
      And Confirm the transaction list screen is displayed
