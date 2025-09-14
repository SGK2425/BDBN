@Web-Sanity-CreditLimitDecrease
Feature: CDB - Web - Sanity - Credit Limit Increase

  #Happy Flow Start
  @CDB_SAN_CredLimDec_0001
  Scenario: Launch and Verify Manage Account Hub Page Account Options
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And Navigate to Manage Card Tab
    And Wait for Manage Card Tab to load

  @CDB_SAN_CredLimDec_0002
  Scenario: Check Credit Limit Decrease Field Validations and Submit Request
    Given User Click Decrease Credit Limit Link
    When User Enters Valid Data to Credit Limit Decrease Form
    Then User Click Credit Limit Decrease Primary Button
    And Wait for Manage Card Tab to load
    And Verify Decrease Credit Limit Success Banner Displayed on Manage Account Hub Page
    And User Click on Close Button for Decrease Credit Limit Success Banner on Manage Account Hub Page
    And Verify Credit Limit Success Banner Disappear on Manage Account Hub Page
    And Wait for Manage Card Tab to load

  #Happy Flow End
