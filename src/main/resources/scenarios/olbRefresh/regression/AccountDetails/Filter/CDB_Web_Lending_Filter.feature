@Web-Regression-Lending-Filtering #BDBN-3579 BDBN-1275 BDBN-3708
Feature: Lending Accounts Filters

  @LTH0001 @LTH0002 @LTH0004 @LTH0005 @LTH0006 @LTH0007
  Scenario: Login and Verify Lending Filter UI
    Given BOS - Sign In : Verify Credential and Authenticate
      And Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then Go to Lending account with transactions
      And Wait For Account Details Screen to Load
      And Validate Lending UI Filter Layout

  @LTH0003
  Scenario: Verify Lending Accounts Filter Statement Date Filtering
    Then Validate Lending Account Transaction Table initial Filtering
      And Validate Lending Account Transaction Table statement Date Filtering
      And Reset Lending Account Transaction Table Filters
      And Validate Lending Account Transaction Table initial Filtering

