@Web-Prod-CreditLimitIncrease
Feature: Check Credit Limit Increase Post Sign In

  #Happy Flow Start

  Scenario: Launch and Verify Manage Account Hub Page Account Options
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And User Click on Account Options Tab
    And Verify Account Options Tab Title
    And User is on Manage Account Hub Account Options Page

  Scenario: Check Credit Limit Increase Flow
    Given Credit Limit Increase Takeover Is Not Opened
    And User is on Manage Account Hub Account Options Page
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
    And User Click on Credit Limit Increase Takeover Exit Button
    And User Click on Credit Limit Increase Confirm Cancellation Leave Button

  #Happy Flow End