@Web-Regression-AccountDetails-MortgageAccounts2 @BDBN-1392 @BDBN-2251 @BDBN-2240
Feature: Web - Regression - Mortgage Accounts Details page

  Scenario: Login - Mortgage Account Balance Block
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load
      And User select second Mortgage account on DataSheet
    Then Wait For Account Details Screen to Load
      And Verify Mortgage Account Name and Number in Header Section on Overview
      And Verify Interest Rate format under Balance Block Section of Mortgage Account
      And Verify Next Payment value under Balance Block Section of Mortgage Account

  @MADP009
    Scenario: Verify Additional info accordion of Mortgage Account - Mortgage cash balance
      Given Navigate to Account Summary page
      When User select Mortgage account
        And Wait For Account Details Screen to Load
      Then Verify Addition info accordion of Mortgage Account with Mortgage cash account balance field

  @MADP008
    Scenario: Verify Your interest rate accordion of Mortgage Account - Rate buy down
    Given Navigate to Account Summary page
    When User select second Mortgage account on DataSheet
      And Wait For Account Details Screen to Load
    Then Verify Your interest rate accordion of Mortgage Account with Rate buy down field

#=================Notes======================
# 5510290013014310 Debit card needs to use to Verify Mortgage Account Details page for account 0009516161

