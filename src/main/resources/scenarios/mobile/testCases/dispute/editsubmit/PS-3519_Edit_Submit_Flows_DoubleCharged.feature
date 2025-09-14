@Dispute @PS-3519 @DisputeEditSubmitForDoubleCharged @DisputeEdits

Feature: [Mobile] Verify edit and submit functionality for Charged for Cancelled subscription

  Scenario: PS-3879 - Navigate to transaction list screen to validate dispute form edits
    Given Launch app and Login with card type "CreditCard" and Select Account to Navigate to Transaction List
      And Credit card transaction list screen is displayed
    When Verify recent transactions and select transaction filter as necessary
    Then Confirm the transaction list screen is displayed

  @PS-3971
  Scenario: PS-3971 - Edit and submit dispute with reason double charged when payment method question as - Debit card
    Given Select a transaction and verify dispute reasons screen
    When Select dispute reason as - I was double-charged/I used another payment method
    And Verify soft warning screen and select continue
    And Verify Have you contacted the merchant screen and select - Yes
    And Verify Did you use another Payment method screen and select - Another credit card
    And Verify Do you have documentation screen and select - Yes, and Verify Heads Up text
    And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    And Edit - Did you use another payment method question as - Debit card
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3972
  Scenario: PS-3972 - Edit and submit dispute with reason double charged when payment method question as - BMO credit card
    Given Select a transaction and verify dispute reasons screen
    When Select dispute reason as - I was double-charged/I used another payment method
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Did you use another Payment method screen and select - Another credit card
      And Verify Do you have documentation screen and select - Yes, and Verify Heads Up text
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    When Edit - Did you use another payment method question as - BMO credit card
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3973
  Scenario: PS-3973 - Edit and submit dispute with reason double charged when payment method question as - Cash
    Given Select a transaction and verify dispute reasons screen
    When Select dispute reason as - I was double-charged/I used another payment method
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Did you use another Payment method screen and select - Another credit card
      And Verify Do you have documentation screen and select - Yes, and Verify Heads Up text
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    When Edit - Did you use another payment method question as - Cash
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen

  @PS-3974
  Scenario: PS-3974 - Edit Have you contacted merchant to No and submit dispute with reason double charged
    Given Select a transaction and verify dispute reasons screen
    When Select dispute reason as - I was double-charged/I used another payment method
      And Verify soft warning screen and select continue
      And Verify Have you contacted the merchant screen and select - Yes
      And Verify Did you use another Payment method screen and select - Another credit card
      And Verify Do you have documentation screen and select - Yes, and Verify Heads Up text
      And Verify any additional information screen and enter message "Submit via Automated Scripts - Testing dispute flow - NOT A REAL DISPUTE."
    When Edit - Have you contacted the merchant question and select No
      And Edit - Any additional information that will help us resolve this dispute question
    Then Verify all the dispute details displayed under review screen
      And Submit dispute form and verify confirmation screen and dismiss screen