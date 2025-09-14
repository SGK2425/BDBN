@Web-Regression-EMT-SB-NoDebitPrivilege @BDBN-16242

Feature: To verify the EMT Landing page when registered user has no eligible account to debit but has at least one account to credit

  @EMTSB-IE002
  Scenario: Verify the Error banner when Profile has no account to debit from
    Given Launch app and Verify Home Screen
     And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed
      And Click on Send or Request Money Tab on ETransfer
      And Click on "0" Contact Card
      And Click Send Money on "0" Contact Card
      And BOS - Sign In : Verify Credential and Authenticate
      And BOS - EMT : Get EMT Profile
    Then Verify when No Accounts eligible to Debit