@Web-Regression-BankAccountStatementsHub @BDBN-3743
Feature: Check Account Statements Hub Post Sign In

  #Happy Flow Start

  @BA-SHUB-001
  Scenario: Launch and Verify Account Services Hub Post Sign In
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Bank Account
    And Wait For Bank Account Details Screen to Load
    Then User Click on Statements Tab From Bank Account Details Screen
    And User is on Bank Account Statements Hub Page

  @BA-SHUB-002
  Scenario: Verify Consolidate Statements Card Component
    Given Consolidate Statements Takeover Is Not Opened
    And User is on Bank Account Statements Hub Page
    Then Verify Consolidate Statements Card Title
    And User Click on Consolidate Statements Card From Bank Account Statements Hub Page
    And Verify Consolidate Statements Takeover Opened
    And User Close Consolidate Statements Takeover
    And User is on Bank Account Statements Hub Page

  @BA-SHUB-003
  Scenario: Verify filter option on eStatement Table
    Given Verify eStatements are available
    And Click on Filter button
    And Verify Filter Header
    And Select Year from Filter
    And Click Apply Filter
    And Click on Filter button
    And Click Reset Filter
    And Click Close Filter

  @BA-SHUB-004
  Scenario: Verify and download eStatement on Bank Account Statements Hub Page
    Given User is on Bank Account Statements Hub Page
    And Verify Change Statements option
    And Verify eStatements are available
    Then Verify Year is displayed in eStatement Table
    Then Download eStatement And Verify

  #Happy Flow End