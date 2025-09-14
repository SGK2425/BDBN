@Web-Regression-AccountSummary-InvestmentAccountStatus @BDBN-1749 @BDBN-10461
Feature: Verify Investment Account's status on Account Summary page

  Scenario: Pre Requisite - Verify Credential - Get Status code using API
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Account Summary : Get My Summary

  @IAS-001
  Scenario:  Login and verify investment accounts status
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then Verify Investment Account Status - Locked
    And Verify Investment Account Status - Unavailable
    And Verify Investment Account Status - UpdatePassword
    And Verify Investment SubCategory Disclaimer and Balance

  @IAS-002
  Scenario: Verify Investment Accounts group headers
    Given Verify BMO SmartFolio Sub-Category on Account Summary Page for Investments
    And Verify BMO NesbittBurns Sub-Category on Account Summary Page for Investments
    And Verify BMO InvestorLine Sub-Category on Account Summary Page for Investments
    Then Verify the BMO SmartFolio, NesbittBurns and InvestorLine Sub-Category Account

  @IAS-003
  Scenario: Verify all investment Accounts Category and Sub-Categories
    Given Verify all Investment Accounts subcategories on Account Summary Page

#=================Notes======================
# 5007660011004747 Debit card needs to use to Verify Account Summary page
