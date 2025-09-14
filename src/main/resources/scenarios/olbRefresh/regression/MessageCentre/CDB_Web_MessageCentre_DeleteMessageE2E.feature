@Web-Regression-MCDeleteMessageE2E @BDBN-8029

Feature: Check Message Centre Post Sign In

  #Delete Message From Message Center By Inbox Grid Delete Link Start

  Scenario: Launch and Verify Account Services Hub Post Sign In for Message Centre Delete E2E
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then Click on Chequing Account by Last 4 Digit
    And Wait For Bank Account Details Screen to Load
    Then User Click on Statements Tab From Bank Account Details Screen
    And User is on Bank Account Statements Hub Page

  Scenario: Check Consolidate Statements Flow With All Option Selected for Message Centre Delete E2E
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

  @MCDM0001
  Scenario: Launch and Verify Message Centre Delete E2E Under Inbox Tab on Message Centre HUB
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Navigate to Message Centre from Header
    And Message Centre HUB is Opened
    Then User Click on Delete Link By Reference Number Under Inbox Tab on Message Centre HUB
    And Verify Confirm Delete Message By Reference Number Under Inbox Tab on Message Centre HUB
    And User Click on Confirm Delete Button By Reference Number Under Inbox Tab on Message Centre HUB
    And Verify Message With Reference Number Do Not Exist in List on Message Centre HUB

  #Delete Message From Message Center By Inbox Grid Delete Link End

  #Delete Message From Message Center Details Screen Start

  Scenario: Launch and Verify Account Services Hub Post Sign In for Message Delete from Message Details E2E
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then Click on Chequing Account by Last 4 Digit
    And Wait For Bank Account Details Screen to Load
    Then User Click on Statements Tab From Bank Account Details Screen
    And User is on Bank Account Statements Hub Page

  Scenario: Check Consolidate Statements Flow With All Option Selected for Message Delete from Message Details E2E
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

  @MCDM0002
  Scenario: Launch and Verify Message Centre Delete E2E Under Message Details on Message Centre HUB
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Navigate to Message Centre from Header
    And Message Centre HUB is Opened
    When User Click on Subject Link By Reference Number Under Inbox Tab on Message Centre HUB
    And Verify Message Details has Opened in Message Centre
    Then User Click on Delete Link on Message Details in Message Centre
    And Verify Confirm Delete Message on Message Details in Message Centre
    And User Click on Confirm Delete Button on Message Details in Message Centre
    And Message Centre HUB is Opened
    And Verify Message With Reference Number Do Not Exist in List on Message Centre HUB

  #Delete Message From Message Center Details Screen End