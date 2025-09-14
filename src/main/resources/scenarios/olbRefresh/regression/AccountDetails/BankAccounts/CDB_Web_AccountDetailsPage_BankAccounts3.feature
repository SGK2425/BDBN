@Web-Regression-BankAccounts-FundsOnHold2 @BDBN-2202
Feature: Verify Account Details page for Bank Accounts - Funds On Hold ToolTips

  Scenario:  Login and verify Debit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @FOH0004
  Scenario:  Verify Money on Hold Accordion (Table headers and Tooltip for Investment hold)
    Given User Select Primary Chequing account
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page
    And Verify Money On Hold Accordion
    And Verify table headers and tooltip for Investment Hold

#=================Notes======================
# 5510290013014310 Debit card needs to use
