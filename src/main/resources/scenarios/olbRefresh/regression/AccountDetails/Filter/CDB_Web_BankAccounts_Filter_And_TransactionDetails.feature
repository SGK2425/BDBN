@Web-Regression-Filter-TransactionDetails @BDBN-6102 @BDBN-7346
Feature: Test Bank Accounts Filter

  @BATD-001
  Scenario: Login and Verify Bank Accounts Filter UI
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then Go to BA account with transactions
      And Wait For Account Details Screen to Load
      And Verify filter values after returning from Transaction Details for Bank Accounts
