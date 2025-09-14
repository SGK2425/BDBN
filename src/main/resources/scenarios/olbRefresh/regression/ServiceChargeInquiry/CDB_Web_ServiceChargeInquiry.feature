@CDB-Web-Regression-ServiceChargeInquiry @BDBN-14519 @BDBN-11655 @BDBN-11656 @BDBN-11889 @BDBN-11657 @BDBN-14725

Feature: Service Charge Inquiry functionality for Eligible Small Business Users

  Scenario: Get Accounts eligible for Service charge inquiry from API
    Given BOS - Sign In : Verify Credential and Authenticate
    Then Setup Data for Service Charge Inquiry Execution

  @SCI001
  Scenario: Verify Service charge inquiry tile and validate Service charge inquiry Step 1
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Bank Services Link
    Then Verify Service charge inquiry Displayed
    And Navigate to Service charge inquiry form
    And Verify Service charge inquiry - Step 1 Content

  @SCI002
  Scenario: Verify Cancel CTA behavior on Service charge inquiry Step 1
    # 1 - Without entering any details, user clicks Cancel button
    Given User is on Service Charge Inquiry Step "1"
    When User Clicks Cancel Button on Service charge inquiry - Step "1"
    Then Verify Banking Services Page
    # 2 - User clicks Cancel button after entering data and chooses to Stay on page
    And Navigate to Service charge inquiry form
    And User is on Service Charge Inquiry Step "1"
    And User enters valid data on Service charge inquiry
    And User Clicks Cancel Button on Service charge inquiry - Step "1"
    And Verify Cancel banner content on Service charge inquiry - Step "1"
    And User Clicks Stay Button on Service charge inquiry - Step "1"
    And User is on Service Charge Inquiry Step "1"
     # 3 - User clicks Cancel button after entering data and chooses to Leave the page
    And User Clicks Cancel Button on Service charge inquiry - Step "1"
    And User Clicks Leave Button on Service charge inquiry - Step "1"
    And Verify Banking Services Page
    And Navigate to Service charge inquiry form

  @SCI003
    Scenario: Verify Errors On Service Charge Inquiry Step 1
    Given User is on Service Charge Inquiry Step "1"
    When User Clicks Primary Button on Service charge inquiry Step "1"
    Then Verify Errors on Service Charge Inquiry - Step 1

  @SCI004
  Scenario: Verify content and Edit CTA of Service charge inquiry Step 2
    Given User is on Service Charge Inquiry Step "1"
    When User enters valid data on Service charge inquiry
    Then User Clicks Primary Button on Service charge inquiry Step "1"
    And User is on Service Charge Inquiry Step "2"
    And Verify Service charge inquiry - Step 2 Content
    And Verify Edit button functionality on Service Charge Inquiry - Step 2

    @SCI005
    Scenario: Verify Cancel CTA behavior on Service Charge Inquiry - Step 2
      # 1 - User clicks Cancel button after entering data and chooses to Stay on page
      Given User is on Service Charge Inquiry Step "1"
        And User enters valid data on Service charge inquiry
      When User Clicks Primary Button on Service charge inquiry Step "1"
      And User is on Service Charge Inquiry Step "2"
      And User Clicks Cancel Button on Service charge inquiry - Step "2"
      Then Verify Cancel banner content on Service charge inquiry - Step "2"
      And User Clicks Stay Button on Service charge inquiry - Step "2"
      And User is on Service Charge Inquiry Step "2"
      # 2 - User clicks Cancel button after entering data and chooses to Leave the page
      And User Clicks Cancel Button on Service charge inquiry - Step "2"
      And User Clicks Leave Button on Service charge inquiry - Step "2"
      And Verify Banking Services Page
      And Navigate to Service charge inquiry form


  @SCI006
  Scenario: Verify Service Charge Inquiry Step 3 content and navigation
    Given User is on Service Charge Inquiry Step "1"
    When User enters valid data on Service charge inquiry
    And User Clicks Primary Button on Service charge inquiry Step "1"
    And User is on Service Charge Inquiry Step "2"
    And User Clicks Primary Button on Service charge inquiry Step "2"
    And User is on Service Charge Inquiry Step "3"
    Then Verify Service charge inquiry - Step 3 content
    And User Clicks Primary Button on Service charge inquiry Step "3"
    And Verify Banking Services Page
    And Navigate to Service charge inquiry form

  @SCI007
  Scenario: Verify Service charge inquiry Browser back and Refresh Step 1
    # Click browser back button without entering details in the form
    Given User is on Service Charge Inquiry Step "1"
    When Select Back Button
    Then Verify Banking Services Page
    And Navigate to Service charge inquiry form
    # Click browser back button after entering details in the form
    And User enters valid data on Service charge inquiry
    And Select Back Button
    And Verify Banking Services Page
    # Click refresh button on Step 1
    And Navigate to Service charge inquiry form
    And User refresh browser
    And User is on Service Charge Inquiry Step "1"
    And User Clicks Cancel Button on Service charge inquiry - Step "1"
    And Verify Banking Services Page
    And Navigate to Service charge inquiry form

  @SCI008
  Scenario: Verify Service charge inquiry Browser back and Refresh Step 2
    # Click browser button on Step 2
    Given User is on Service Charge Inquiry Step "1"
    When User enters valid data on Service charge inquiry
    And User Clicks Primary Button on Service charge inquiry Step "1"
    And User is on Service Charge Inquiry Step "2"
    And Select Back Button
    Then User is on Service Charge Inquiry Step "1"
    # Click refresh button on Step 2
    And User Clicks Primary Button on Service charge inquiry Step "1"
    And User is on Service Charge Inquiry Step "2"
    And User refresh browser
    And User is on Service Charge Inquiry Step "1"
    And User Clicks Cancel Button on Service charge inquiry - Step "1"
    And Verify Banking Services Page
    And Navigate to Service charge inquiry form

    # TODO: Defect 14897 - Intermittently Session Timed out -Uncomment once defect fixed.
#  @SCI009
#  Scenario: Verify Service charge inquiry Browser back and Refresh Step 3
#    # Click browser button on Step 2
#    Given User is on Service Charge Inquiry Step "1"
#    When User enters valid data on Service charge inquiry
#    And User Clicks Primary Button on Service charge inquiry Step "1"
#    And User is on Service Charge Inquiry Step "2"
#    And User Clicks Primary Button on Service charge inquiry Step "2"
#    And User is on Service Charge Inquiry Step "3"
#    And Select Back Button
#    Then Verify Banking Services Page
#    # Click refresh button on Step 2
#    And Navigate to Service charge inquiry form
#    And User enters valid data on Service charge inquiry
#    And User Clicks Primary Button on Service charge inquiry Step "1"
#    And User is on Service Charge Inquiry Step "2"
#    And User Clicks Primary Button on Service charge inquiry Step "2"
#    And User is on Service Charge Inquiry Step "3"
#    And User refresh browser
#    And Verify Banking Services Page