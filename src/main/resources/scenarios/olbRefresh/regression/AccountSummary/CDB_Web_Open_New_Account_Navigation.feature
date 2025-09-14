@Web-Regression-AccountSummary-IndividualNavigation @BDBN-1031
Feature: Verify Open New Account of Different Types on Account Summary with Retail Debit Sign In

  Scenario: Launch and Verify Open New Account of Different Types on Account Summary
    Given Launch app and Verify Home Screen
    Then Login customer with card number

  @OPENAC001
  Scenario: Verify Open New Bank Account Link on Account Summary
    Given Wait For Account Summary Screen to Load
    Then Verify Open New Bank Account Link on Account Summary

  @OPENAC002
  Scenario: Verify Apply New Credit Card Link on Account Summary
    Given Wait For Account Summary Screen to Load
    Then Verify Apply New Credit Card Link on Account Summary