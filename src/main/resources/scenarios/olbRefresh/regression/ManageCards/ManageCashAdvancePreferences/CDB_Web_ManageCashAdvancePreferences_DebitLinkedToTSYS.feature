@Web-Regression-ManageCashAdv-DB-TSYS @BDBN-12904 @BDBN-15966 @BDBN-12934 @BDBN-12939

Feature: Setup or manage cash advance functionality for Debitcard linked to TSYS CreditCards

  @MCAP-DB-TSYS-001
  Scenario: Verify user is navigated to Manage Cash Advance Preferences from DB - TSYS Credit card
    Given BOS - Sign In : Verify Credential and Authenticate
       And BOS - Manage Cash Advance Preference : Init Cash Advance Credit Card
       And Get Eligible Accounts to be displayed on Manage Cash Advance Form
    When Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on linked card to select on Account Summary Page
      And Wait For Account Details Screen to Load
      And Navigate to Manage Your Mastercard
      And Wait for Manage Your Mastercard page to load
    Then Verify Manage Cash Advance Preference Tile is Displayed
      And Navigate to Manage Cash Advance Preferences
      And Verify User is on Manage Cash Advance Preferences Step "1"
      And Verify content on Manage Cash Advance Preferences Step 1

  @MCAP-DB-TSYS-010
    Scenario: Verify the errors on Manage Cash Advance Preferences from DB - TSYS Credit card
      Given Verify User is on Manage Cash Advance Preferences Step "1"
        And Select Back Button
        And Wait for Manage Your Mastercard page to load
        And Navigate to Manage Cash Advance Preferences
        And Verify User is on Manage Cash Advance Preferences Step "1"
      When User Clicks Primary Button on Manage Cash Advance Preferences "1"
      Then Verify Errors on Manage Cash Advance Preference

  @MCAP-DB-TSYS-002
  Scenario: Verify Cancel banner functionality on Manage Cash Advance Preferences from DB - TSYS Credit card
    Given Verify User is on Manage Cash Advance Preferences Step "1"
    When User Clicks Cancel Button on Manage Cash Advance Preferences - Step "1"
      And Verify Cancel banner content on Manage Cash Advance Preferences - Step "1"
    Then User Clicks Stay Button on Manage Cash Advance Preferences - Step "1"
      And Verify User is on Manage Cash Advance Preferences Step "1"
      And User Clicks Cancel Button on Manage Cash Advance Preferences - Step "1"
      And User Clicks Leave Button on Manage Cash Advance Preferences - Step "1"
      And Wait for Manage Your Mastercard page to load
     And Navigate to Manage Cash Advance Preferences

  @MCAP-DB-TSYS-004
  Scenario: Verify Manage Cash Advance Preferences Step 2 - No Additional questions from DB - TSYS Credit card
    Given Verify User is on Manage Cash Advance Preferences Step "1"
    And Verify user selects Master Card from the dropdown of Manage Cash Advance form
    When Select "Restrict All" option for Would you like to restrict cash advances on this credit card
    And User Clicks Primary Button on Manage Cash Advance Preferences "1"
    And Verify User is on Manage Cash Advance Preferences Step "2"
    Then Verify Manage Cash Advance Preference on Step 2 for Request type - "Restrict All"

  @MCAP-DB-TSYS-005
  Scenario: Verify Manage Cash Advance Preferences Step 2 - Cancel functionality from DB - TSYS Credit card
    Given Verify User is on Manage Cash Advance Preferences Step "2"
    When User Clicks Cancel Button on Manage Cash Advance Preferences - Step "2"
    And Verify Cancel banner content on Manage Cash Advance Preferences - Step "2"
    Then User Clicks Stay Button on Manage Cash Advance Preferences - Step "2"
    And Verify User is on Manage Cash Advance Preferences Step "2"
    And User Clicks Cancel Button on Manage Cash Advance Preferences - Step "2"
    And User Clicks Leave Button on Manage Cash Advance Preferences - Step "2"
    And Wait for Manage Your Mastercard page to load
    And Navigate to Manage Cash Advance Preferences

  @MCAP-DB-TSYS-007
  Scenario: Verify Manage Cash Advance Preferences Step 2 - Edit - Additonal questions from DB - TSYS Credit card
    Given Verify User is on Manage Cash Advance Preferences Step "1"
    And Verify user selects Master Card from the dropdown of Manage Cash Advance form
    When Select "Specific" option for Would you like to restrict cash advances on this credit card
    And Select "Daily limits" option for Choose your cash advance preferences for this card.
    And Select "No Change" and "Restrict"  option for Daily Limits Cash Advance Prefernce Option
    And Enter Daily Number of Cash Advance "50" for Specific Restriction
    And User Clicks Primary Button on Manage Cash Advance Preferences "1"
    And Verify User is on Manage Cash Advance Preferences Step "2"
    Then Verify Manage Cash Advance Preference on Step 2 for Request type - "Specific Restrictions"
    And Verify Manage Cash Advance Preference on Step 2 for Daily Limits - "No Change" and "Restrict"
#      Verifying Monthly limits :
    And User clicks on Edit button on Manage Cash Advance Preferences Step 2
    And Verify User is on Manage Cash Advance Preferences Step "1"
    And Select "Monthly statement period limits" option for Choose your cash advance preferences for this card.
    And Select "Restrict" and "No Limit"  option for Monthly Statement Period Limits Option
    And Enter Monthly Dollar Amount "3500" for Specific Restriction
    And User Clicks Primary Button on Manage Cash Advance Preferences "1"
    And Verify User is on Manage Cash Advance Preferences Step "2"
    And Verify Manage Cash Advance Preference on Step 2 for Monthly Limits - "Restrict" and "No Limit"

  @MCAP-DB-TSYS-008
  Scenario: Verify Manage Cash Advance Preferences Step 3 - Content and Done CTA from DB - TSYS Credit card
    Given Verify User is on Manage Cash Advance Preferences Step "2"
    When User Clicks Primary Button on Manage Cash Advance Preferences "2"
    And Verify User is on Manage Cash Advance Preferences Step "3"
    Then Verify Manage Cash Advance Preference on Step 3 for Request type - "Specific Restrictions"
    And Verify Manage Cash Advance Preference on Step 3 for Daily Limits - "No Change" and "Restrict"
    And Verify Manage Cash Advance Preference on Step 3 for Monthly Limits - "Restrict" and "No Limit"
    And User Clicks Primary Button on Manage Cash Advance Preferences "3"
    And Wait for Manage Your Mastercard page to load
    And Navigate to Manage Cash Advance Preferences

  @MCAP-DB-TSYS-003
  Scenario: Verify Browser navigation on Step 1 of Manage Cash Advance Preferences from DB - TSYS Credit card
     # Click browser back button without selecting account in the form
    Given Verify user is on Manage Cash Advance Preferences Step "1"
    When Select Back Button
    Then Wait for Manage Your Mastercard page to load
    And Navigate to Manage Cash Advance Preferences
    # Click browser back button after selecting account in the form
    And Verify user selects Master Card from the dropdown of Manage Cash Advance form
    And Select Back Button
    And Wait for Manage Your Mastercard page to load
    # Click refresh button on Step 1
    And Navigate to Manage Cash Advance Preferences
    And Verify user selects Master Card from the dropdown of Manage Cash Advance form
    And User refresh browser
    And Verify User is on Manage Cash Advance Preferences Step "1"

  @MCAP-DB-TSYS-006
  Scenario: Verify Manage Cash Advance Preferences Step 2 - Browser functionality from DB - TSYS Credit card
    Given Verify User is on Manage Cash Advance Preferences Step "1"
    And Verify user selects Master Card from the dropdown of Manage Cash Advance form
    And Select "No" option for Would you like to restrict cash advances on this credit card
    And User Clicks Primary Button on Manage Cash Advance Preferences "1"
    And Verify User is on Manage Cash Advance Preferences Step "2"
    When Select Back Button
    And Verify User is on Manage Cash Advance Preferences Step "1"
    And User Clicks Primary Button on Manage Cash Advance Preferences "1"
    And Verify User is on Manage Cash Advance Preferences Step "2"
    Then User refresh browser
    And Verify User is on Manage Cash Advance Preferences Step "1"

  @MCAP-DB-TSYS-009
  Scenario: Verify Manage Cash Advance Preferences Step 3 - Browser back functionality from DB - TSYS Credit card
    Given Verify User is on Manage Cash Advance Preferences Step "1"
    When Verify user selects Master Card from the dropdown of Manage Cash Advance form
    And Select "No" option for Would you like to restrict cash advances on this credit card
    And User Clicks Primary Button on Manage Cash Advance Preferences "1"
    And Verify User is on Manage Cash Advance Preferences Step "2"
    And User Clicks Primary Button on Manage Cash Advance Preferences "2"
    And Verify User is on Manage Cash Advance Preferences Step "3"
    And User refresh browser
    Then Wait for Manage Your Mastercard page to load
    And Navigate to Manage Cash Advance Preferences
    And Verify User is on Manage Cash Advance Preferences Step "1"
    And Verify user selects Master Card from the dropdown of Manage Cash Advance form
    And Select "Restrict All" option for Would you like to restrict cash advances on this credit card
    And User Clicks Primary Button on Manage Cash Advance Preferences "1"
    And Verify User is on Manage Cash Advance Preferences Step "2"
    And User Clicks Primary Button on Manage Cash Advance Preferences "2"
    And Verify User is on Manage Cash Advance Preferences Step "3"
    And Select Back Button
    And Wait for Manage Your Mastercard page to load