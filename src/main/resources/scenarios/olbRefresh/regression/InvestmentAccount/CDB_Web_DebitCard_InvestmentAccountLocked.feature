@Web-Regression-InvestmentAcc-Locked @BDBN-1595
Feature: Verify Investment Account Locked Scenarios

  @IASF-001
  Scenario:  Login and verify when BMO Smartfolio investment account is Locked
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load
    And Verify Smartfolio Locked accounts on Account Summary Page

  @IAIL-001
  Scenario:  Login and verify when BMO Investorline investment account is Locked
    Given Verify BMO Investorline Locked accounts on Account Summary Page

#=================Notes======================
# 5510290013000301 Debit card needs to use
