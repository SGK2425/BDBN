@CDB-Web-Regression-MoveMoney-Restricted-SBCreditCard @BDBN-14630
Feature: CDB - Web - Regression - Move Money - Small Business - Credit Card Login

  Scenario: Login with Small Business Credit Card
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load

  @MMLPSBCC001
  Scenario: Check the Content for Account Transfers Landing Page
    Given Click on Account Transfers Link
    When Verify the Content for Account Transfer Landing Page for SB Credit Card
    Then Navigate to Account Summary page

  @MMLPSBCC002
  Scenario: Check the Content for Bill Payments Landing Page
    Given Click on Bill Payments Link
    When Verify the Content of Bill Payment Landing Page for SB Credit Card Login
    Then Navigate to Account Summary page

  @MMLPSBCC003
  Scenario: Check the Content for Interac e-Transfer Landing Page
    Given Click on Interac e-Transfers Link
    When Verify the Content on Interac e-Transfer Landing Page for SB Credit Card Login
    Then Navigate to Account Summary page