@Web-Regression-EMT-SB-NoCreditDebitPrivilege @BDBN-1907

Feature: To verify the EMT Landing page when user registered to EMT but has no privilege accounts to credit or debit.

  @EMTSB-IE001
  Scenario: Verify the full page error when Profile has no account to debit or credit
    Given Launch app and Verify Home Screen
     And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed
      And BOS - Sign In : Verify Credential and Authenticate
      And BOS - EMT : Get EMT Profile
    Then Verify the Content on SB Landing Page when card Ineligble for Interac