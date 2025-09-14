@CDB-Web-Regression-AcctSummary-NoLoansCredit-SB @BDBN-9064

Feature: Verify Small Business Account Summary Negative Scenarios

  @SBAS0003
  Scenario: Verify No accounts displayed under Loans and Creditcards
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then Verify No accounts displayed under Loans and Creditcards