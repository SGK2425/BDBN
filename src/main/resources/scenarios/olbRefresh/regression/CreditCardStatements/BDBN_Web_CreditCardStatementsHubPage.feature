@Web-Regression-CreditCardStatementsHubPage @BDBN-835
Feature: Check Credit Card Statements Hub Page Post Sign In

  @CCS0001
  Scenario: Launch and Verify Manage Account Hub Page Account Options
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then User Click on Account Type Credit Card
    And User Click on Credit Card Statements Tab on Account Details
    And Verify Credit Card Statements Tab Title on Account Details

  @CCS0002
  Scenario: Check Request Paper Statement Card on Credit Card Statements Hub Page
    Given User is on Credit Card Statements Hub Page
    And Verify Request Paper Statement Card on Credit Card Statements Hub Page
    Then User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Click X to Close Popup and Verify Popup Closed on on Credit Card Statements Hub Page
    And User is on Credit Card Statements Hub Page

  @CCS0004
  Scenario: Verify filter option on eStatement Table
    Given Verify eStatements are available
    Then Click on Filter button
    And Verify Filter Header
    Then Select Year from Filter
    And Click Apply Filter
    When Click on Filter button
    Then Click Reset Filter
    And Click Close Filter

  @CCS0003
  Scenario: Verify and download eStatement on Credit Card Statements Hub Page
#    Given User is on Credit Card Statements Hub Page
    And Verify Change Statements option
    And Verify Error Messages on Statement Hub Page
    And Verify eStatements are available
    Then Verify Year is displayed in eStatement Table
    Then Download eStatement And Verify