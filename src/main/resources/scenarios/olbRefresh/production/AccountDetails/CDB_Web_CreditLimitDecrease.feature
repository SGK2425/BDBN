@Web-Prod-CreditLimitDecrease
Feature: Check Credit Limit Decrease Post Sign In

  #Happy Flow Start

  Scenario: Launch and Verify Manage Account Hub Page Account Options
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And User Click on Account Options Tab
    And Verify Account Options Tab Title

  #Happy Flow End

  #Alternate Flow Start

  Scenario: Check Credit Limit Decrease Modal Components
    Given User is on Manage Account Hub Account Options Page
    When User Click Decrease Credit Limit Link
      And Verify Credit Limit Decrease Modal Components
    Then User Click Credit Limit Decrease Exit Button
      And User is on Manage Account Hub Account Options Page

  #Alternate Flow End