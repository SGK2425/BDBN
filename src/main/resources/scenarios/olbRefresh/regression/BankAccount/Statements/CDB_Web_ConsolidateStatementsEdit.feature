@Web-Regression-ConsolidateStatementsEdit @BDBN-1692 @BDBN-1693 @BDBN-1694 @BDBN-3667
Feature: Check Consolidate Statements Post Sign In

  Scenario: Launch and Verify Account Services Hub Post Sign In
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then Click on Chequing Account by Last 4 Digit
    And Wait For Bank Account Details Screen to Load
    Then User Click on Statements Tab From Bank Account Details Screen
    And User is on Bank Account Statements Hub Page

  #Alternate Flow With Editing Data Start

  @BACONSTA005
  Scenario: Check Consolidate Statements Edit Flow With All Option Selected And Then Switched To Individual Option
    Given Consolidate Statements Takeover Is Not Opened
    And User is on Bank Account Statements Hub Page
    When User Click on Consolidate Statements Card From Bank Account Statements Hub Page
    And Verify Consolidate Statements Takeover Opened
    And User is on Consolidate Statements Takeover on Step "1"
    And Verify Consolidate Statements Takeover on Step "1"
    And Verify Consolidate Statements Form Initial View
    Then User Initiate Consolidate Statements With "All" Option Selected
    And Verify Consolidate Statements Form Components
    And User Enters Valid Data to Consolidate Statements Form
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Consolidate Statements Takeover on Step "2"
    And Verify Consolidate Statements Takeover on Step "2"
    And Verify Consolidate Statements Details Based on Data Provided by User
    And User Click on Consolidate Statements Takeover Edit Button
    And User is on Consolidate Statements Takeover on Step "1"
    And Verify Consolidate Statements Takeover on Step "1"
    And Verify Consolidate Statements Form Data Still Persists
    And User Reset Consolidate Statements Form Components
    And User Initiate Consolidate Statements With "Individual" Option Selected
    And Verify Consolidate Statements Form Components
    And User Enters Valid Data to Consolidate Statements Form
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Consolidate Statements Takeover on Step "2"
    And Verify Consolidate Statements Takeover on Step "2"
    And Verify Consolidate Statements Details Based on Data Provided by User
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Consolidate Statements Takeover on Step "3"
    And Verify Consolidate Statements Takeover on Step "3"
    And Verify Consolidate Statements Confirmation Details
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Bank Account Statements Hub Page

  @BACONSTA006
  Scenario: Check Consolidate Statements Edit Flow With Individual Option Selected And Then Switched To All Option
    Given Consolidate Statements Takeover Is Not Opened
    And User is on Bank Account Statements Hub Page
    When User Click on Consolidate Statements Card From Bank Account Statements Hub Page
    And Verify Consolidate Statements Takeover Opened
    And User is on Consolidate Statements Takeover on Step "1"
    And Verify Consolidate Statements Takeover on Step "1"
    And Verify Consolidate Statements Form Initial View
    Then User Initiate Consolidate Statements With "Individual" Option Selected
    And Verify Consolidate Statements Form Components
    And User Enters Valid Data to Consolidate Statements Form
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Consolidate Statements Takeover on Step "2"
    And Verify Consolidate Statements Takeover on Step "2"
    And Verify Consolidate Statements Details Based on Data Provided by User
    And User Click on Consolidate Statements Takeover Edit Button
    And User is on Consolidate Statements Takeover on Step "1"
    And Verify Consolidate Statements Takeover on Step "1"
    And Verify Consolidate Statements Form Data Still Persists
    And User Reset Consolidate Statements Form Components
    And User Initiate Consolidate Statements With "All" Option Selected
    And Verify Consolidate Statements Form Components
    And User Enters Valid Data to Consolidate Statements Form
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Consolidate Statements Takeover on Step "2"
    And Verify Consolidate Statements Takeover on Step "2"
    And Verify Consolidate Statements Details Based on Data Provided by User
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Consolidate Statements Takeover on Step "3"
    And Verify Consolidate Statements Takeover on Step "3"
    And Verify Consolidate Statements Confirmation Details
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Bank Account Statements Hub Page

  #Alternate Flow With Editing Data End