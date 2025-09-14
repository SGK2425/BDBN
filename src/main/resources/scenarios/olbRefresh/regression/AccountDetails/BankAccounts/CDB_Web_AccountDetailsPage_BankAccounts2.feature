@Web-Regression-BankAccounts-FundsOnHold @BDBN-1142 @BDBN-2202 @BDBN-2142 @BDBN-2133
Feature: Verify Account Details page for Bank Accounts - Funds On Hold

  Scenario:  Login and verify Debit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @FOH0003
  Scenario:  Navigate to Account Detail page when Full funds are on hold
    Given User Select Primary Chequing account
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page
    And Verify full funds on hold in Balance block section

  @FOH0002
  Scenario:  Navigate to Account Detail page of US account and verify Money on hold accordion
    Given Navigate to Account Summary page
    Then User Select USD Primary Chequing account
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page
    And Verify Money On Hold Accordion

  @FOH0002
  Scenario: Verify Money on Hold transaction table for US Bank Account (Initial view and transaction table validation)
    Given Verify Money On Hold table headers

  @FOH0001
  Scenario:  Verify Money on hold accordion, Date formatting, Amount formatting(Initial view and transaction table validation)
    Given Navigate to Account Summary page
    Then User Select Other3 account
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page
    And Verify Money On Hold Accordion
    And Verify all types, Date format and Amount format for Money On Hold table

#=================Notes======================
# 5510290013015093 Debit card needs to use
