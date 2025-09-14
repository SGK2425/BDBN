@Web-Regression-NonDisputeChargePreSelectedTransaction @BDBN-4143
Feature: Check Non Disputable Transaction on Dispute a Charge With Pre Selected Transaction Post Sign In

  @DC-NON-00001
  Scenario: Launch and Verify Non Disputable Transaction Details Page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And Verify Empty Table is Not Present
    And User Filter Non Disputable Transactions on Credit Card Transaction Details Page
    Then User Click on Transaction Link to Initiate Dispute a Charge
    And User is on Credit Card Transaction Details Page
    And User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Non Disputable Transaction Message Displayed on Credit Card Transaction Details Page