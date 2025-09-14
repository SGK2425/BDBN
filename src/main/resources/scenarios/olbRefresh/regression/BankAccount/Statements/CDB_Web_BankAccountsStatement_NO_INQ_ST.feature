@Web-Regression-BankAccountStatementsNOINQST @BDBN-9929
Feature: Check Account Statements - Post Sign In - Error page for NO INQ and STMNT

  @ADPE0001
  Scenario: Launch and Verify Account Services Hub Post Sign In NO INQ
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then User Select Account NoInQ
      And Validate Account Details Error page for NOINQ
      And Click on ContactUs and validate page
      And Click on Back to Accounts link on Error Page Statements


  @ADPE0002
  Scenario: Launch and Verify Account Services Hub Post Sign In NO STMNT
    Given Wait For Account Summary Screen to Load
    When User Select Account NoStmnt
    Then Validate Account Details Error page for NOSTMNT
      And Click on ContactUs and validate page
      And Click on Back to Accounts link on Error Page Statements
      And Wait For Account Summary Screen to Load
