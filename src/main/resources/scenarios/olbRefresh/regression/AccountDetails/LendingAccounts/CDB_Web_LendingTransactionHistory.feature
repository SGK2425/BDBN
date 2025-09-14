@Web-Regression-LendingTransaction @BDBN-1272 @BDBN-1274 @BDBN-4658
Feature: BDBN 1272 - 1274 - Web - Regression - Lending Transaction History

@LATH0001 @LATH0002 @LATH0003 @LATH0004 @LATH0005 @LATH0006 @LATH0008 @LATH0009 @LATH0010 @LATH0011 @LATH0012 @LATH0013
Scenario: Login - Lending Transaction History (Initial view and transaction table validation Default/Initial/Sorting columns)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User select Lending account with transactions
      And Wait For Account Details Screen to Load
      And User validate lending card on screen
    Then User validate Lending Transaction Table

  @LATH0007
  Scenario: Login - Credit Card Transaction History (Initial view empty table)
    Given Navigate to Account Summary page
      And User select Lending Account with no transactions
      And Wait For Account Details Screen to Load
    Then User validate Lending Empty table is present

# Card 5007660011004721