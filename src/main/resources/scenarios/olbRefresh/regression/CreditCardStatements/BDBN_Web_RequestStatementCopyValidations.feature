@Web-Regression-RequestStatementCopyVal @BDBN-567 @BDBN-568 @BDBN-569 @BDBN-1198 @BDBN-1199 @BDBN-1200 @BDBN-9869
Feature: Check Request Statement Copy Post Sign In

  Scenario: Launch and Verify User Navigate to Credit Card Statements Tab
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And User Click on Credit Card Statements Tab on Account Details
    And Verify Credit Card Statements Tab Title on Account Details

  #Field Validations Start

  @RSC0003
  Scenario: Check Field Validations For Credit Card Statement Flow With 3 Individual Statements And Home Address Selected
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Initial View
    Then User Select Home Address Option as "True" and Individual Statement Option as "True" with "3" Number of Individual Statement(s)
    And User Click on Credit Card Statement Takeover Primary Button
    And Verify Credit Card Statement Field Validation
    And User Click on Credit Card Statement Takeover Exit Button
    And User Click on Credit Card Statement Confirm Cancellation Leave Button
    And User is on Credit Card Statements Hub Page

  @RSC0004
  Scenario: Check Field Validations For Credit Card Statement Flow With Series of Statements And Alternate Address Selected
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Initial View
    Then User Select Home Address Option as "False" and Individual Statement Option as "False" with "0" Number of Individual Statement(s)
    And User Click on Credit Card Statement Takeover Primary Button
    And Verify Credit Card Statement Field Validation
    And User Click on Credit Card Statement Takeover Exit Button
    And User Click on Credit Card Statement Confirm Cancellation Leave Button
    And User is on Credit Card Statements Hub Page

  #Field Validations Start