@Web-Regression-CancelEmployeeCC-DB-TSYS @BDBN-14680 @BDBN-12349 @BDBN-12316 @BDBN-12341 @BDBN-12327

Feature: Cancel Employee Credit Card functionality for SB Debit card linked to TSYS Cards
 #This script will check the Cancel Employee Credit Card functionality

  @CECTSYS-DB001
  Scenario: Verify user is navigated to Cancel Employee Card from TSYS Credit card - Debit login
    Given BOS - Sign In : Verify Credential and Authenticate
       And BOS - Cancel Employee card : Init Cancel Employee Credit Card
       And Get Eligible Accounts to be displayed
    When Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on linked card to select on Account Summary Page
      And Wait For Account Details Screen to Load
      And Navigate to Manage Your Mastercard
      And Wait for Manage Your Mastercard page to load
    Then Verify the Cancel Employee Card Tile Display
      And Navigate to Cancel Employee Card
      And Verify user is on Cancel Employee Card Step "1"
      And Verify content on Cancel Employee Card Step 1

  @CECTSYS-DB002
  Scenario: Verify Inline error on Cancel Employee Card Step 1 from TSYS Credit card - Debit login
    Given Verify user is on Cancel Employee Card Step "1"
    When User Clicks Primary Button on Cancel Employee Card Step "1"
    Then Verify the inline error message when Account not selected

  @CECTSYS-DB003
  Scenario: Verify the Cancel CTA behavior in Cancel Employee Card Step 1 from TSYS Credit card - Debit login
         # 1 - Without entering any details, user clicks Cancel button
    Given Verify user is on Cancel Employee Card Step "1"
    When User Clicks Cancel Button on Cancel Employee Card - Step "1"
    Then Wait for Manage Your Mastercard page to load
    # 2 - User clicks Cancel button after entering data and chooses to Stay on page
      And Navigate to Cancel Employee Card
      And  Verify user is on Cancel Employee Card Step "1"
      And Verify user selects CreditCard from the dropdown
      And User Clicks Cancel Button on Cancel Employee Card - Step "1"
      And Verify Cancel banner content on Cancel Employee Card - Step "1"
      And User Clicks Stay Button on Cancel Employee Card - Step "1"
      And  Verify user is on Cancel Employee Card Step "1"
     # 3 - User clicks Cancel button after entering data and chooses to Leave the page
      And User Clicks Cancel Button on Cancel Employee Card - Step "1"
      And User Clicks Leave Button on Cancel Employee Card - Step "1"
      And Wait for Manage Your Mastercard page to load
      And Navigate to Cancel Employee Card

  @CECTSYS-DB004
  Scenario: Verify the Cancel Employee Card Step 2 content and Edit button functionality from TSYS Credit card - Debit login
    Given Verify user is on Cancel Employee Card Step "1"
    And Verify user selects CreditCard from the dropdown
    When User Clicks Primary Button on Cancel Employee Card Step "1"
    And Verify user is on Cancel Employee Card Step "2"
    Then Verify content on Cancel Employee Card Step 2
    And Verify the Edit button functionality on Step 2 of Cancel Employee Card
    And User Clicks Primary Button on Cancel Employee Card Step "1"
    And Verify user is on Cancel Employee Card Step "2"

  @CECTSYS-DB005
  Scenario: Verify the Cancel CTA behavior in Cancel Employee Card Step 2 from TSYS Credit card - Debit login
     # 1 - User clicks Cancel button after entering data and chooses to Stay on page
    Given Verify user is on Cancel Employee Card Step "2"
    When User Clicks Cancel Button on Cancel Employee Card - Step "2"
    And Verify Cancel banner content on Cancel Employee Card - Step "2"
    And User Clicks Stay Button on Cancel Employee Card - Step "2"
    Then  Verify user is on Cancel Employee Card Step "2"
     # 3 - User clicks Cancel button and chooses to Leave the page
    And User Clicks Cancel Button on Cancel Employee Card - Step "2"
    And User Clicks Leave Button on Cancel Employee Card - Step "2"
    And Wait for Manage Your Mastercard page to load
    And Navigate to Cancel Employee Card

  @CECTSYS-DB006
  Scenario: Verify the Cancel Employee Card Step 3 content and Done CTA from TSYS Credit card - Debit login
    Given Verify user is on Cancel Employee Card Step "1"
    And Verify user selects CreditCard from the dropdown
    And User Clicks Primary Button on Cancel Employee Card Step "1"
    And Verify user is on Cancel Employee Card Step "2"
    When  User Clicks Primary Button on Cancel Employee Card Step "2"
    Then Verify user is on Cancel Employee Card Step "3"
    And Verify content on Cancel Employee Card Step 3
    And User Clicks Primary Button on Cancel Employee Card Step "3"
    And Wait for Manage Your Mastercard page to load
    And Navigate to Cancel Employee Card

  @CECTSYS-DB007
  Scenario: Verify Cancel Employee Card Browser back and Refresh Step 1 from TSYS Credit card - Debit login
    # Click browser back button without selecting account in the form
    Given Verify user is on Cancel Employee Card Step "1"
    When Select Back Button
    Then Wait for Manage Your Mastercard page to load
    And Navigate to Cancel Employee Card
    # Click browser back button after selecting account in the form
    And Verify user selects CreditCard from the dropdown
    And Select Back Button
    And Wait for Manage Your Mastercard page to load
    # Click refresh button on Step 1
    And Navigate to Cancel Employee Card
    And Verify user selects CreditCard from the dropdown
    And User refresh browser
    And Verify user is on Cancel Employee Card Step "1"

  @CECTSYS-DB008
  Scenario: Verify Cancel Employee Card Browser back and Refresh Step 2 from TSYS Credit card - Debit login
    # Click browser back button without selecting account in the form
    Given Verify user is on Cancel Employee Card Step "1"
    And Verify user selects CreditCard from the dropdown
    And User Clicks Primary Button on Cancel Employee Card Step "1"
    And Verify user is on Cancel Employee Card Step "2"
    When Select Back Button
    Then Verify user is on Cancel Employee Card Step "1"
    # Click refresh button on Step 2
    And Verify user selects CreditCard from the dropdown
    And User Clicks Primary Button on Cancel Employee Card Step "1"
    And Verify user is on Cancel Employee Card Step "2"
    And User refresh browser
    And Verify user is on Cancel Employee Card Step "1"

  @CECTSYS-DB009
  Scenario: Verify Cancel Employee Card Browser back and Refresh Step 3 from TSYS Credit card - Debit login
     # Click browser back button
    Given Verify user is on Cancel Employee Card Step "1"
    And Verify user selects CreditCard from the dropdown
    And User Clicks Primary Button on Cancel Employee Card Step "1"
    And Verify user is on Cancel Employee Card Step "2"
    When  User Clicks Primary Button on Cancel Employee Card Step "2"
    Then Verify user is on Cancel Employee Card Step "3"
    And Select Back Button
    And Wait for Manage Your Mastercard page to load
    #    # Click refresh button on Step 3
    And Navigate to Cancel Employee Card
    And Verify user selects CreditCard from the dropdown
    And User Clicks Primary Button on Cancel Employee Card Step "1"
    And Verify user is on Cancel Employee Card Step "2"
    When  User Clicks Primary Button on Cancel Employee Card Step "2"
    Then Verify user is on Cancel Employee Card Step "3"
    And User refresh browser
    And Wait for Manage Your Mastercard page to load