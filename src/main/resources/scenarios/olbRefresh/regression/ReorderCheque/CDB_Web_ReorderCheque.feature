@CDB-Web-Regression-ReorderCheques @BDBN-12360 @BDBN-14482 @BDBN-14483 @BDBN-11646

Feature: Reorder cheques functionality for Eligible Small Business Users
 #This script will check the Reorder Cheque functionality

  Scenario: Get Accounts eligible for Reorder cheques from API
    Given BOS - Sign In : Verify Credential and Authenticate
    Then Setup Data for ReorderCheque Execution

  @ROC-001
  Scenario: Verify Reorder Cheques tile and validate Reorder Cheques Step 1
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Bank Services Link
    Then Verify Reorder Cheque Displayed
    And Navigate to Reorder Cheques Form
    And Verify User is on Reorder Cheques Step "1"
    And Verify Reorder Cheque Step 1 Content

  @ROC-002
  Scenario: Verify Mandatory Inline error on Reorder Cheques page
    Given Verify User is on Reorder Cheques Step "1"
    When User Clicks Primary Button on Reorder Cheques Step "1"
    Then Verify Inline error for Account on Reorder Cheques form

  @ROC-003
  Scenario: Verify Cancel CTA behavior on Reorder Cheques Step 1 page
  # 1 - Without entering any details, user clicks Cancel button
    Given Verify User is on Reorder Cheques Step "1"
    When User Clicks Cancel Button on Reorder Cheques Step "1"
    Then Verify Banking Services Page
  # 2 - User clicks Cancel button after entering data and chooses to Stay on page
    And Navigate to Reorder Cheques Form
    And Verify User is on Reorder Cheques Step "1"
    And Select Account from dropdown on ReorderCheques
    And User Clicks Cancel Button on Reorder Cheques Step "1"
    And Verify Cancel banner content on Reorder Cheques Step "1"
    And User Clicks Stay Button on Reorder Cheques Step "1"
    And Verify User is on Reorder Cheques Step "1"
  # 3 - User clicks Cancel button after entering data and chooses to Leave the page
    And User Clicks Cancel Button on Reorder Cheques Step "1"
    And User Clicks Leave Button on Reorder Cheques Step "1"
    And Verify Banking Services Page
    And Navigate to Reorder Cheques Form

  @ROC-004
  Scenario: Verify Reorder cheques Step 2 navigation and content
    Given Verify User is on Reorder Cheques Step "1"
    When Select Account from dropdown on ReorderCheques
    Then User Clicks Primary Button on Reorder Cheques Step "1"
    And Verify User is on Reorder Cheques Step "2"
    And Verify content on Reorder Cheques- Step 2

  @ROC-005
  Scenario: Verify Edit CTA behavior on Reorder Cheques Step 2
    Given Verify User is on Reorder Cheques Step "2"
    When Validate Edit button functionality on Reorder Cheques - Step 2
    Then User Clicks Primary Button on Reorder Cheques Step "1"
    And Verify User is on Reorder Cheques Step "2"

  @ROC-006
  Scenario: Verify Cancel CTA behavior on Reorder Cheques Step 2
    # 1 - User clicks Cancel button after entering data and chooses to Stay on page
    Given Verify User is on Reorder Cheques Step "2"
    When User Clicks Cancel Button on Reorder Cheques Step "2"
    And Verify Cancel banner content on Reorder Cheques Step "2"
    And User Clicks Stay Button on Reorder Cheques Step "2"
    Then Verify User is on Reorder Cheques Step "2"
    # 2 - User clicks Cancel button after entering data and chooses to Leave the page
    And User Clicks Cancel Button on Reorder Cheques Step "2"
    And User Clicks Leave Button on Reorder Cheques Step "2"
    And Verify Banking Services Page
    And Navigate to Reorder Cheques Form

  @ROC-007
  Scenario: Verify Reorder cheques Step 3 content and navigation
    Given Verify User is on Reorder Cheques Step "1"
    When Select Account from dropdown on ReorderCheques
    And User Clicks Primary Button on Reorder Cheques Step "1"
    And Verify User is on Reorder Cheques Step "2"
    And User Clicks Primary Button on Reorder Cheques Step "2"
    And Verify User is on Reorder Cheques Step "3"
    Then Verify content on Reorder Cheques - Step 3
    And User Clicks Primary Button on Reorder Cheques Step "3"
    And Verify Banking Services Page
    And Navigate to Reorder Cheques Form

  @ROC-008
  Scenario: Verify Reorder Cheques Browser back and Refresh Step 1
    # Click browser back button without selecting account in the form
    Given Verify User is on Reorder Cheques Step "1"
    When Select Back Button
    Then Verify Banking Services Page
    And Navigate to Reorder Cheques Form
    # Click browser back button after selecting account in the form
    And Select Account from dropdown on ReorderCheques
    And Select Back Button
    And Verify Banking Services Page
    # Click refresh button on Step 1
    And Navigate to Reorder Cheques Form
    And User refresh browser
    And Verify User is on Reorder Cheques Step "1"
    And User Clicks Cancel Button on Reorder Cheques Step "1"
    And Verify Banking Services Page
    And Navigate to Reorder Cheques Form

  @ROC-009
  Scenario: Verify Reorder cheques Browser back and Refresh Step 2
    # Click browser button on Step 2
    Given Verify User is on Reorder Cheques Step "1"
    When Select Account from dropdown on ReorderCheques
    And User Clicks Primary Button on Reorder Cheques Step "1"
    And Verify User is on Reorder Cheques Step "2"
    And Select Back Button
    Then Verify User is on Reorder Cheques Step "1"
    # Click refresh button on Step 2
    And User Clicks Primary Button on Reorder Cheques Step "1"
    And Verify User is on Reorder Cheques Step "2"
    And User refresh browser
    And Verify User is on Reorder Cheques Step "1"
    And User Clicks Cancel Button on Reorder Cheques Step "1"
    And Verify Banking Services Page
    And Navigate to Reorder Cheques Form

  # TODO : Uncomment once defect BDBN-14977 is fixed.
#  @SCI009
#  Scenario: Verify Reorder Cheques Browser back and Refresh Step 3
#    # Click browser button on Step 2
#    Given Verify User is on Reorder Cheques Step "1"
#    When Select Account from dropdown on ReorderCheques
#    And User Clicks Primary Button on Reorder Cheques Step "1"
#    And  Verify User is on Reorder Cheques Step "2"
#    And User Clicks Primary Button on Reorder Cheques Step "2"
#    And Verify User is on Reorder Cheques Step "3"
#    And Select Back Button
#    Then Verify Banking Services Page
#    # Click refresh button on Step 2
#    And Navigate to Reorder Cheques Form
#    And Select Account from dropdown on ReorderCheques
#    And User Clicks Primary Button on Reorder Cheques Step "1"
#    And  Verify User is on Reorder Cheques Step "2"
#    And User Clicks Primary Button on Reorder Cheques Step "2"
#    And Verify User is on Reorder Cheques Step "3"
#    And User refresh browser
#    And Verify Banking Services Page

