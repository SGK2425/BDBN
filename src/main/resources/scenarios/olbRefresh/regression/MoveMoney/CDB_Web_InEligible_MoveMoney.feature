@Web-Regression-MoveMoney-InEligibleAccounts @BDBN-10511 @BDBN-10697
Feature: CDB - Web - Regression - Move Money - Credit Card Login

    @InEligible0001
    Scenario: Login with Credit Card - Account Transfers (In eligible Accounts)
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Validate the Account Transfer Ineligible account Error page

    @InEligible0002
    Scenario: Login with Credit Card - Bill Payments (In eligible Accounts)
      Given Click on Bill Payments Link
      Then Validate the Bill Payment Ineligible account Error page

    @InEligible0003
    Scenario: Login with Credit Card - Interac E transfers (In eligible Accounts)
      Given Click on Interac e-Transfers Link
      Then Validate the E-Transfer Ineligible account Error page

    @InEligible0004
    Scenario: Restricted account - Interac E transfers
     Given Click on Interac e-Transfers Link
      Then Verify e-Transfer Landing Page for No eligible credit accounts
