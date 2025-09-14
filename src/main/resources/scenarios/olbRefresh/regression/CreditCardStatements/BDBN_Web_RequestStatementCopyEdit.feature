@Web-Regression-RequestStatementCopyEdit @BDBN-567 @BDBN-568 @BDBN-569 @BDBN-1198 @BDBN-1199 @BDBN-1200 @BDBN-9869
Feature: Check Request Statement Copy Post Sign In

  Scenario: Launch and Verify User Navigate to Credit Card Statements Tab
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And User Click on Credit Card Statements Tab on Account Details
    And Verify Credit Card Statements Tab Title on Account Details

  #Alternate Flow With Editing Data Start

  @RSC0005
  Scenario: Check Add/Update/Delete Individual Statements With Home Address Selected
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Initial View
    Then User Select Home Address Option as "True" and Individual Statement Option as "True" with "2" Number of Individual Statement(s)
    And User Enters Valid Data to Credit Card Statement Form
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Details Based on Data Provided by User
    And User Click on Credit Card Statement Takeover Edit Button
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Data Still Persists
    And User Delete "1" Individual Statement(s)
    And User Add "2" Individual Statement(s)
    And User Edit Number "1" Individual Statement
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

  @RSC0006
  Scenario: Check Credit Card Statement Edit Flow With 2 Individual Statements And Then Switched To Series of Statements
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Initial View
    Then User Select Home Address Option as "False" and Individual Statement Option as "True" with "2" Number of Individual Statement(s)
    And Verify Credit Card Statement Form Components
    And User Enters Valid Data to Credit Card Statement Form
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Details Based on Data Provided by User
    And User Click on Credit Card Statement Takeover Edit Button
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Data Still Persists
    And User Select Home Address Option as "True" and Individual Statement Option as "False" with "0" Number of Individual Statement(s)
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

  @RSC0007
  Scenario: Check Credit Card Statement Edit Flow With Series of Statements And Then Switched To 1 Individual Statement
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Initial View
    Then User Select Home Address Option as "True" and Individual Statement Option as "False" with "0" Number of Individual Statement(s)
    And Verify Credit Card Statement Form Components
    And User Enters Valid Data to Credit Card Statement Form
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Details Based on Data Provided by User
    And User Click on Credit Card Statement Takeover Edit Button
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Data Still Persists
    And User Select Home Address Option as "False" and Individual Statement Option as "True" with "1" Number of Individual Statement(s)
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

  #Alternate Flow With Editing Data End