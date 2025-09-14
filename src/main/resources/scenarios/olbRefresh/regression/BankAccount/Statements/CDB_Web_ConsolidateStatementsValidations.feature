@Web-Regression-ConsolidateStatementsVal @BDBN-1692 @BDBN-1693 @BDBN-1694 @BDBN-3667
Feature: Check Consolidate Statements Post Sign In

  Scenario: Launch and Verify Account Services Hub Post Sign In
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then Click on Chequing Account by Last 4 Digit
    And Wait For Bank Account Details Screen to Load
    Then User Click on Statements Tab From Bank Account Details Screen
    And User is on Bank Account Statements Hub Page

  #Required Field Validations Start

  @BACONSTA004
  Scenario: Check Required Field Validations For Consolidate Statements
    Given Consolidate Statements Takeover Is Not Opened
    And User is on Bank Account Statements Hub Page
    When User Click on Consolidate Statements Card From Bank Account Statements Hub Page
    And Verify Consolidate Statements Takeover Opened
    And User is on Consolidate Statements Takeover on Step "1"
    Then User Click on Consolidate Statements Takeover Primary Button
    And Verify Consolidate Statements Required Field Validation
    And User Click on Consolidate Statements Takeover Exit Button
    And User is on Bank Account Statements Hub Page

  #Required Field Validations End