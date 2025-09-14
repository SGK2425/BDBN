@Web-Regression-MCMessageDetailsE2E

Feature: Check Message Centre Post Sign In

  #Message Details From Message Center By Inbox Grid Subject Link Start

  Scenario: Launch and Verify Account Services Hub Post Sign In for Message Details E2E
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then Click on Chequing Account by Last 4 Digit
    And Wait For Bank Account Details Screen to Load
    Then User Click on Statements Tab From Bank Account Details Screen
    And User is on Bank Account Statements Hub Page

  Scenario: Check Consolidate Statements Flow With All Option Selected for Message Details E2E
    Given Consolidate Statements Takeover Is Not Opened
    And User is on Bank Account Statements Hub Page
    When User Click on Consolidate Statements Card From Bank Account Statements Hub Page
    And Verify Consolidate Statements Takeover Opened
    And User is on Consolidate Statements Takeover on Step "1"
    #And Verify Consolidate Statements Takeover on Step "1"
    #And Verify Consolidate Statements Form Initial View
    Then User Initiate Consolidate Statements With "All" Option Selected
    #And Verify Consolidate Statements Form Components
    And User Enters Valid Data to Consolidate Statements Form
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Consolidate Statements Takeover on Step "2"
    #And Verify Consolidate Statements Takeover on Step "2"
    #And Verify Consolidate Statements Details Based on Data Provided by User
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Consolidate Statements Takeover on Step "3"
    #And Verify Consolidate Statements Takeover on Step "3"
    And Verify Consolidate Statements Confirmation Reference Number
    And User Click on Consolidate Statements Takeover Primary Button
    And User is on Bank Account Statements Hub Page

  @MCMD0001
  Scenario: Launch and Verify Message Details E2E on Message Centre HUB
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Navigate to Message Centre from Header
    And Message Centre HUB is Opened
    When User Click on Subject Link By Reference Number Under Inbox Tab on Message Centre HUB
    Then Verify Message Details has Opened in Message Centre
    And Verify Components on Message Details By Reference Number

  #Message Details From Message Center By Inbox Grid Subject Link End

  #Happy Flow Start

  @MCSM0021
  Scenario: Launch and Verify Message Centre Navigation to Send Message for E2E
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Navigate to Message Centre from Header
    And Message Centre HUB is Opened
    And User Click on Send Message Button on Message Centre HUB
    And Send Message Form has Opened in Message Centre
    And User Enters Valid Data to Send Message Form
    Then User Click on Send Message Form Primary Button
    And Message Centre HUB is Opened
    And Verify Sent Message Reference Number on Message Centre HUB

  @MCSM0022
  Scenario: Launch and Verify Reference Number Exists in Submitted Items List on Message Centre HUB
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Navigate to Message Centre from Header
    And Message Centre HUB is Opened
    Then User Click on Submitted Items Tab on Message Centre HUB
    And Verify Message With Reference Number Exists in List on Message Centre HUB
    And User Click Message With Reference Number on Submitted Items Tab on Message Centre HUB
    And Verify Message Details has Opened in Message Centre
    And Verify Components on Message Details

  #Happy Flow End