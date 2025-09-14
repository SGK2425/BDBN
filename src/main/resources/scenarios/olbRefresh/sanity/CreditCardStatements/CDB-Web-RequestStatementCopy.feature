@Web-Sanity-RequestStatementCopy
Feature: Check Request Statement Copy Post Sign In

  #Happy Flow Start

    @CDB_SAN_RequestStatementCopy_0001
  Scenario: Launch and Verify User Navigate to Credit Card Statements Tab
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And User Click on Credit Card Statements Tab on Account Details
    And Verify Credit Card Statements Tab Title on Account Details

  @RSC0001 @CDB_SAN_RequestStatementCopy_0002
  Scenario: Check Credit Card Statement Flow With 3 Individual Statements And Home Address Selected
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Initial View
    Then User Select Home Address Option as "True" and Individual Statement Option as "True" with "3" Number of Individual Statement(s)
    And Verify Credit Card Statement Form Components
    And User Enters Valid Data to Credit Card Statement Form
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Details Based on Data Provided by User
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statement Takeover on Step "3"
    And Verify Credit Card Statement Takeover on Step "3"
    And Verify Credit Card Statement Confirmation Details
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statements Hub Page

  @RSC0002 @CDB_SAN_RequestStatementCopy_0003
  Scenario: Check Credit Card Statement Flow With Series of Statements And Alternate Address Selected
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Initial View
    Then User Select Home Address Option as "False" and Individual Statement Option as "False" with "0" Number of Individual Statement(s)
    And Verify Credit Card Statement Form Components
    And User Enters Valid Data to Credit Card Statement Form
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Details Based on Data Provided by User
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statement Takeover on Step "3"
    And Verify Credit Card Statement Takeover on Step "3"
    And Verify Credit Card Statement Confirmation Details
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statements Hub Page

  #Happy Flow End