@Web-Regression-MoveMoney-Restricted @BDBN-11387
Feature: CDB - Web - Regression - Move Money - Debit Card Login

    Scenario: Login with Restricted Account
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load

    @Restricted0001
    Scenario: Restricted account - Bill Payments
      Given Click on Bill Payments Link
      Then Verify 'Open an account' state Bill Payment Landing page

    @Restricted0002
    Scenario: Restricted account - Account Transfers
      Given Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for No eligible accounts

    @Restricted0003
    Scenario: Restricted account - Interac E transfers
      Given Click on Interac e-Transfers Link
      Then Verify 'Open an account' state ETransfer Landing page

    @Restricted004
    Scenario: Restricted account - Interac E transfers
      Given Click on Interac e-Transfers Link
       Then Verify e-Transfer Landing Page for No eligible debit accounts
