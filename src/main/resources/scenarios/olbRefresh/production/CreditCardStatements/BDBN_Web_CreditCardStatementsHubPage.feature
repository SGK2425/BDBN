@Web-Prod-CreditCardStatementsHubPage
Feature: Check Credit Card Statements Hub Page Post Sign In

  Scenario: Launch and Verify Manage Account Hub Page Account Options
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then User Click on Account Type Credit Card
      And User Click on Credit Card Statements Tab on Account Details
      And Verify Credit Card Statements Tab Title on Account Details

  Scenario: Check Request Paper Statement Card on Credit Card Statements Hub Page
    Given User is on Credit Card Statements Hub Page
      And Verify Request Paper Statement Card on Credit Card Statements Hub Page
    Then User Click on Request Paper Statement Card on Credit Card Statements Hub Page
      And Click X to Close Popup and Verify Popup Closed on on Credit Card Statements Hub Page
      And User is on Credit Card Statements Hub Page