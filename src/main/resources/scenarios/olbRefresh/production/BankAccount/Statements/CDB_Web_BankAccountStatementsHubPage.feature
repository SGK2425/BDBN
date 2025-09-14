@Web-Prod-BankAccountStatementsHub
Feature: Check Account Statements Hub Post Sign In

  #Happy Flow Start

  Scenario: Launch and Verify Account Services Hub Post Sign In
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Bank Account
    And Wait For Bank Account Details Screen to Load
    Then User Click on Statements Tab From Bank Account Details Screen
    And User is on Bank Account Statements Hub Page

  Scenario: Verify Consolidate Statements Card Component
    Given Verify Consolidate Statements Card Title
    And User Click on Consolidate Statements Card From Bank Account Statements Hub Page
    And Verify Consolidate Statements Takeover Opened
    And User Close Consolidate Statements Takeover
    And User is on Bank Account Statements Hub Page

  #Happy Flow End