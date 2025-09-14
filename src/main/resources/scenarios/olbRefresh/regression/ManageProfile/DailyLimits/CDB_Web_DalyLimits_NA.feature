@Web-Regression-DailyLimitsNA  @BDBN-10867
Feature: DailyLimits Navigation and  Validations

  @DLCC0001
  Scenario: Login - Daily Limits Not Available
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
      And Verify Title of My Profile page
    Then Verify Daily Limits Card is not present
      And Click on Accounts Link

  @DLCC0001
  Scenario: Login - Daily Limits Not Available
    Given Wait For Account Summary Screen to Load
      And User Select Credit Card Account for Daily Limits
      And Wait For Account Details Screen to Load
    When User Click on Account Options Tab
    Then Verify Daily Limits Card is not present in account options
