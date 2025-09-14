@CDB-Web-Regression-TraceACheque @BDBN-14511 @BDBN-11982 @BDBN-11983

Feature: Trace a Cheque functionality for Eligible Small Business Users

  Scenario: Get Accounts eligible for Trace a cheque from API
    Given BOS - Sign In : Verify Credential and Authenticate
    Then Setup Data for Trace a Cheque Execution

  @TAC001
  Scenario: Verify Trace a Cheque tile and validate Trace a Cheque Step 1
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Bank Services Link
    Then Verify Trace a Cheque tile display
    And Navigate to Trace a Cheque Form
    And Verify the content on Trace a Cheque Step 1

  @TAC002
  Scenario: Verify Cancel CTA behavior on Trace a Cheque Step 1
    # 1 - Without entering any details, user clicks Cancel button
    Given  Verify User is on Trace a Cheque Step "1"
    When User Clicks Cancel Button on Trace a Cheque - Step "1"
    Then Verify Banking Services Page
    # 2 - User clicks Cancel button after entering data and chooses to Stay on page
    And Navigate to Trace a Cheque Form
    And  Verify User is on Trace a Cheque Step "1"
    And User enters valid data on Trace a Cheque
    And User Clicks Cancel Button on Trace a Cheque - Step "1"
    And Verify Cancel banner content on Trace a Cheque - Step "1"
    And User Clicks Stay Button on Trace a Cheque - Step "1"
    And  Verify User is on Trace a Cheque Step "1"
     # 3 - User clicks Cancel button after entering data and chooses to Leave the page
    And User Clicks Cancel Button on Trace a Cheque - Step "1"
    And User Clicks Leave Button on Trace a Cheque - Step "1"
    And Verify Banking Services Page
    And Navigate to Trace a Cheque Form

  @TAC003
  Scenario: Verify Errors On Trace a Cheque Step 1
    Given  Verify User is on Trace a Cheque Step "1"
    When User Clicks Primary Button on Trace a Cheque Step "1"
    Then Verify the errors on Trace a Cheque Step 1

  @TAC004
  Scenario: Verify the Content and Edit CTA behavior on Trace a Cheque Step 2
    #1 Verify the Content on Trace a Cheque Step 2
    Given  Verify User is on Trace a Cheque Step "1"
     And User enters valid data on Trace a Cheque
     And User Clicks Primary Button on Trace a Cheque Step "1"
    When  Verify User is on Trace a Cheque Step "2"
     And Verify the Content on Trace a Cheque Step 2
    #2 Click on Edit Button on Trace a Cheque Step 2
    Then Click on Edit Button on Trace a Cheque Step 2
     And  Verify User is on Trace a Cheque Step "1"
    #3 Click on Continue on Step 1 and go again to Trace a Cheque Step 2
     And User Clicks Primary Button on Trace a Cheque Step "1"
     And  Verify User is on Trace a Cheque Step "2"

  @TAC005
  Scenario: Verify the Cancel Button and Page-Refresh Behavior for Trace A Cheque Step 2
    #1 User clicks On Cancel Button and then Stay Button on Trace A Cheque Step 2
    Given  Verify User is on Trace a Cheque Step "2"
     And User Clicks Cancel Button on Trace a Cheque - Step "2"
     And User Clicks Stay Button on Trace a Cheque - Step "2"
    #2 User Clicks on Cancel Button and then Leave Button on Trace A Cheque Step 2
    When  Verify User is on Trace a Cheque Step "2"
     And User Clicks Cancel Button on Trace a Cheque - Step "2"
     And User Clicks Leave Button on Trace a Cheque - Step "2"
     And Verify Banking Services Page
    #3 User clicks on Trace A Cheque Tile and navigates to Trace A Cheque Step 2
    Then Navigate to Trace a Cheque Form
     And  Verify User is on Trace a Cheque Step "1"
     And User enters valid data on Trace a Cheque
     And User Clicks Primary Button on Trace a Cheque Step "1"
     And  Verify User is on Trace a Cheque Step "2"
    #4 User refreshes the Trace A Cheque Step 2 Page
     And Refresh Browser Page
     And  Verify User is on Trace a Cheque Step "2"

  @TAC006
  Scenario: Verify the Content and DONE CTA behavior on Trace a Cheque Step 3
    #1 Verify the Content on Trace a Cheque Step 3
    Given Verify User is on Trace a Cheque Step "2"
     And User Clicks Primary Button on Trace a Cheque Step "2"
     And Verify User is on Trace a Cheque Step "3"
    When Verify the Content on Trace a Cheque Step 3
    #2 Click on Done CTA
     And User Clicks Primary Button on Trace a Cheque Step "3"
     And Verify Banking Services Page
     And Navigate to Trace a Cheque Form

  @TAC007
  Scenario: Verify Trace a Cheque Browser back and Refresh Step 1
    # Click browser back button without entering details in the form
    Given  Verify User is on Trace a Cheque Step "1"
    When Select Back Button
    Then Verify Banking Services Page
    And Navigate to Trace a Cheque Form
    # Click browser back button after entering details in the form
    And User enters valid data on Trace a Cheque
    And Select Back Button
    And Verify Banking Services Page
    # Click refresh button on Step 1
    And Navigate to Trace a Cheque Form
    And User refresh browser
    And  Verify User is on Trace a Cheque Step "1"
    And User Clicks Cancel Button on Trace a Cheque - Step "1"
    And Verify Banking Services Page
    And Navigate to Trace a Cheque Form

  @TAC008
  Scenario: Verify Trace a Cheque Browser back Step 2
    # Click browser button on Step 2
    Given  Verify User is on Trace a Cheque Step "1"
    When User enters valid data on Trace a Cheque
    And User Clicks Primary Button on Trace a Cheque Step "1"
    And  Verify User is on Trace a Cheque Step "2"
    And Select Back Button
    Then  Verify User is on Trace a Cheque Step "1"

# TODO : Uncomment once defect BDBN-14977 is fixed.
#  @TAC009
#  Scenario: Verify Trace a Cheque Browser back and Refresh Step 3
#    # Click browser button on Step 2
#    Given Verify User is on Trace a Cheque Step "1"
#    When User enters valid data on Trace a Cheque
#    And User Clicks Primary Button on Trace a Cheque Step "1"
#    And Verify User is on Trace a Cheque Step "2"
#    And User Clicks Primary Button on Trace a Cheque Step "2"
#    And Verify User is on Trace a Cheque Step "3"
#    And Select Back Button
#    Then Verify Banking Services Page
#    # Click refresh button on Step 2
#    And Navigate to Trace a Cheque Form
#    And User enters valid data on Trace a Cheque
#    And User Clicks Primary Button on Trace a Cheque Step "1"
#    And Verify User is on Trace a Cheque Step "2"
#    And User Clicks Primary Button on Trace a Cheque Step "2"
#    And Verify User is on Trace a Cheque Step "3"
#    And User refresh browser
#    And Verify Banking Services Page