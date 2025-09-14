@Web-Regression-DailyLimits @BDBN-7607 @BDBN-5762 @BDBN-8838
Feature: DailyLimits Navigation and  Validations

  Scenario: Setup Daily Limits to be used in validation
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Get Daily Limits

  @MPDL0001 @MPDL0002 @MPDL0003 @MPDL0004
  Scenario: Launch and Verify Daily Limits
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Profile header link
    And Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    Then Navigate to Daily Limits Page
    And Verify Daily Limits Page
    And Navigate back from Daily Limits to previous page
    And Verify Title of My Profile page

  @DLNAV0001
  Scenario: Verify Daily Limits Navigation
    Given Click on Accounts Link
    And Wait For Account Summary Screen to Load
    And User click on Bank Account with daily limits
    And Wait For Account Details Screen to Load
    And User Click on Account Services Tab From Bank Account Details Screen
    When Navigate to Daily Limits Page under Account Services
    And Verify Daily Limits Page
    Then Navigate back from Daily Limits to previous page
    And User is on Manage Account Hub Account Options Page
