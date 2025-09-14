@Web-Sanity-CreditLimitIncrease
Feature: CDB - Web - Sanity - Credit Limit Increase

  #Happy Flow Start

  @CDB_SAN_CredLimInc_0001
  Scenario: Launch and Verify Manage Account Hub Page Account Options
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And Navigate to Manage Card Tab
    And Wait for Manage Card Tab to load

  @CDB_SAN_CredLimInc_0002
  Scenario: Check Check Credit Limit Increase Flow
    Given Credit Limit Increase Takeover Is Not Opened
    When User Click on Raise Credit Limit Link
    And Verify Credit Limit Increase Takeover Opened
    And User is on Credit Limit Increase Takeover on Step "1"
    And Verify Credit Limit Increase Takeover on Step "1"
    And Verify Credit Limit Increase Form Components
    Then User Enters Valid Data to Credit Limit Increase Form
    And User Click on Credit Limit Increase Takeover Primary Button
    And User is on Credit Limit Increase Takeover on Step "2"
    And Verify Credit Limit Increase Takeover on Step "2"
    And Verify Credit Limit Increase Verify Details Based on Data Provided by User
    And User Click on Credit Limit Increase Takeover Primary Button
    And User is on Credit Limit Increase Takeover on Step "3"
    And Verify Credit Limit Increase Takeover on Step "3"
    And Verify Credit Limit Increase Confirmation Details
    And User Click on Credit Limit Increase Takeover Primary Button
    And Wait for Manage Card Tab to load

  #Happy Flow End