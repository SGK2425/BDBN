@CDB-Web-Regression-SetupEmployeeCards-DB-TSYS @BDBN-12426 @BDBN-12430 @BDBN-12427 @BDBN-12428

Feature: Setup employee cards functionality for Eligible Small Business Debit users linked to TSYS creditcards
 #This script will check the Reorder Cheque functionality

  @SEC-DB-TSYS-001
  Scenario: Verify user is navigated to Setup Employee Cards page - DB linked to TSYS Creditcard
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on linked card to select on Account Summary Page
      And Wait For Account Details Screen to Load
      And Navigate to Manage Your Mastercard
      And Wait for Manage Your Mastercard page to load
    Then Verify Setup Employee Cards Tile is Displayed
      And Navigate to Setup Employee Card
      And Verify User is on Setup Employee Cards Step "1"
      And Verify the content on Setup Employee Cards Step 1

  @SEC-DB-TSYS-002
  Scenario: Verify Cancel CTA behavior on Setup Employee Cards Step 1 page - DB linked to TSYS Creditcard
  # 1 - Without entering any details, user clicks Cancel button
    Given Verify User is on Setup Employee Cards Step "1"
    When User Clicks Cancel Button on Setup Employee Cards - Step "1"
    Then Wait for Manage Your Mastercard page to load
  # 2 - User clicks Cancel button after entering data and chooses to Stay on page
    And Navigate to Setup Employee Card
    And Verify User is on Setup Employee Cards Step "1"
    And User enters valid data on Setup Employee cards form
    And User Clicks Cancel Button on Setup Employee Cards - Step "1"
    And Verify Cancel banner content on Setup Employee Cards - Step "1"
    And User Clicks Stay Button on Setup Employee Cards - Step "1"
    And Verify User is on Setup Employee Cards Step "1"
  # 3 - User clicks Cancel button after entering data and chooses to Leave the page
    And User Clicks Cancel Button on Setup Employee Cards - Step "1"
    And User Clicks Leave Button on Setup Employee Cards - Step "1"
    And Wait for Manage Your Mastercard page to load
    And Navigate to Setup Employee Card

  @SEC-DB-TSYS-003
  Scenario: Verify Browser back and Page refresh on Setup Employee Cards Step 1 page - DB linked to TSYS Creditcard
 # Click browser back button without entering details in the form
    Given Verify User is on Setup Employee Cards Step "1"
    When Select Back Button
    Then Wait for Manage Your Mastercard page to load
      And Navigate to Setup Employee Card
      # Click browser back button after entering details in the form
      And User enters valid data on Setup Employee cards form
      And Select Back Button
      And Wait for Manage Your Mastercard page to load
      # Click refresh button on Step 1
      And Navigate to Setup Employee Card
      And User enters valid data on Setup Employee cards form
      And User refresh browser
      And  Verify User is on Setup Employee Cards Step "1"

  @SEC-DB-TSYS-004
  Scenario: Verify Inline Errors on Setup Employee Cards Step 1 - DB linked to TSYS CreditCard
    Given Verify User is on Setup Employee Cards Step "1"
     When User Clicks Primary Button on Setup Employee Cards Step "1"
     Then Verify the Errors on Setup Employee Card Step 1

  @SEC-DB-TSYS-005
  Scenario: Verify Browser back, Page Refresh, Cancel and EDIT CTA behavior and Check the Content on Setup Employee Card Step 2
    Given Verify User is on Setup Employee Cards Step "1"
      And User enters valid data on Setup Employee cards form
      And User Clicks Primary Button on Setup Employee Cards Step "1"
    #Check the Content on Setup Employee Card Step 2
     When Verify Content on Setup Employee Card Step 2
      And User Clicks on Edit on Setup Employee Card Step 2
      And Verify User is on Setup Employee Cards Step "1"
    #Verify Cancel CTA behavior on Setup Employee Card Step 2
     Then User Clicks Primary Button on Setup Employee Cards Step "1"
      And Verify User is on Setup Employee Cards Step "2"
      And User Clicks Cancel Button on Setup Employee Cards - Step "2"
      And User Clicks Stay Button on Setup Employee Cards - Step "2"
      And User Clicks Cancel Button on Setup Employee Cards - Step "2"
      And User Clicks Leave Button on Setup Employee Cards - Step "2"
    #User Refreshes web page after reaching to Setup Employee Card Step 2
      And Wait for Manage Your Mastercard page to load
      And Navigate to Setup Employee Card
      And Verify User is on Setup Employee Cards Step "1"
      And User enters valid data on Setup Employee cards form
      And User Clicks Primary Button on Setup Employee Cards Step "1"
      And Verify User is on Setup Employee Cards Step "2"
      And User refresh browser
      And Verify User is on Setup Employee Cards Step "1"
   # Enter details on Step 1 and goes to Step 2 and performs Browser back
      And User enters valid data on Setup Employee cards form
      And User Clicks Primary Button on Setup Employee Cards Step "1"
      And Verify User is on Setup Employee Cards Step "2"
      And Select Back Button
    # User again navigates to Step2 and clicks Continue to goes to the Step 3
      And Verify User is on Setup Employee Cards Step "1"
      And User Clicks Primary Button on Setup Employee Cards Step "1"
      And Verify User is on Setup Employee Cards Step "2"
      And User Clicks Primary Button on Setup Employee Cards Step "2"
      And Verify User is on Setup Employee Cards Step "3"

  @SEC-DB-TSYS-006
  Scenario: Verify Browser back, Page Refresh and Check the Content on Setup Employee Card Step 3
    # User refreshes the Browser after checking the content on Setup Employee Card Step 3
    Given Verify User is on Setup Employee Cards Step "3"
      And Verify Content on Setup Employee Card Step 3
      And User refresh browser
     When Wait for Manage Your Mastercard page to load
      And Verify Setup Employee Cards Tile is Displayed
    # User navigates again to Setup Employee Card Step 3 page and selects back button on browser
      And Navigate to Setup Employee Card
     Then Verify User is on Setup Employee Cards Step "1"
      And User enters valid data on Setup Employee cards form
      And User Clicks Primary Button on Setup Employee Cards Step "1"
      And Verify User is on Setup Employee Cards Step "2"
      And User Clicks Primary Button on Setup Employee Cards Step "2"
      And Verify User is on Setup Employee Cards Step "3"
      And Select Back Button
    # User again navigates to Step 3 and clicks Primary Button to complete the Setup Employee Card flow
      And Wait for Manage Your Mastercard page to load
      And Verify Setup Employee Cards Tile is Displayed
      And Navigate to Setup Employee Card
      And Verify User is on Setup Employee Cards Step "1"
      And User enters valid data on Setup Employee cards form
      And User Clicks Primary Button on Setup Employee Cards Step "1"
      And Verify User is on Setup Employee Cards Step "2"
      And User Clicks Primary Button on Setup Employee Cards Step "2"
      And Verify User is on Setup Employee Cards Step "3"
      And User Clicks Primary Button on Setup Employee Cards Step "3"
      And Wait for Manage Your Mastercard page to load
      And Verify Setup Employee Cards Tile is Displayed