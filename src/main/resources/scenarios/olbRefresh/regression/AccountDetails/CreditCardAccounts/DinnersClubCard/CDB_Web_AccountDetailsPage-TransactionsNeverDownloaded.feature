@Web-Regression-AccountDetails-LastDownloadDate @BDBN-2400
Feature: Verify Last Download Date when Transactions Never Downloaded

  Scenario: Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @ACCD011
  Scenario: Navigate and Verify Account Details Page is opened for Dinners Club card
    Given Navigate to Dinners Club Card Account Details page
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page

  @ACCD011
  Scenario: Verify Last Download Date on Download Your Statement page
    Given Click and Verify user is on Download Statement Screen from Transactions
#    And Verify if Last Statement Download Date is present


#=================Notes======================
# 5528260001108341 Dinners Club card needs to use to Verify Last Download Transaction Date
