@Web-Regression-BA-Filter # BDBN-3579 BDBN-1153 BDBN-2318 BDBN-4658 BDBN-3707
Feature: Test Bank Accounts Filter

  @GP0002 @BATH0001 @BATH0002 @BATH0003 @BATH0004 @BATH0005 @BATH0006 @BATH0009 @BATH0011
  Scenario: Login and Verify Bank Accounts Filter UI
    Given BOS - Sign In : Verify Credential and Authenticate
      And Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then Go to BA account with transactions
      And Wait For Account Details Screen to Load
      And Validate BA UI Filter Layout

  @GP0001 @GP0003 @GP0006 @GP0007 @GP0008 @BATH0007 @GP0011
  Scenario: Login and Verify Bank Accounts Filter Transaction period Filtering
    Then Validate Bank Account Transaction Table initial Filtering
      And Validate Bank Account Transaction Table period Filters

  @GP0004 @GP0005 @GP0009 @GP0010 @BATH0008 @BATH0010 @BATH0012
  Scenario: Verify Bank Accounts Filter Transaction period and Text Search Filtering
    Then Validate Bank Account Transaction Table period and text filters
      And Wait For Account Details Screen to Load

  @ACCD032
  Scenario: Verify BA Filter Default Empty Table Transaction
    Given Navigate to Account Summary page
    Then Wait For Account Summary Screen to Load
      And Go to BA empty account
      And Wait For Account Details Screen to Load
      And Validate Empty Default Table