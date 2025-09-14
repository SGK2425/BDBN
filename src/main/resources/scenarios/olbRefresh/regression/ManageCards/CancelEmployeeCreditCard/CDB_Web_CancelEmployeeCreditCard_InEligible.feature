@BDBN-14680

Feature: Cancel Employee Credit Card functionality for Employee CreditCards
 #This script will check the Cancel Employee Credit Card functionality for ineligible users

  @Web-Regression-CancelEmployeeCC-IE @CECIE001
  Scenario: Verify Cancel Employee Card is not displayed for TSYS Employee Credit card
    Given BOS - Sign In : Verify Credential and Authenticate
    When Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on linked card to select on Account Summary Page
      And Wait For Account Details Screen to Load
      And Navigate to Manage Your Mastercard
      And Wait for Manage Your Mastercard page to load
    Then Verify Cancel Employee Card tile is not displayed

  @Web-Regression-CancelEmpCC-IE-NCCS @CECIE002
  Scenario: Verify Cancel Employee Card is not displayed for NCCS Employee Credit card
    Given BOS - Sign In : Verify Credential and Authenticate
    When Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on linked card to select on Account Summary Page
    And Wait For Account Details Screen to Load
    And Navigate to Manage Your Mastercard
    And Wait for Manage Your Mastercard page to load
    Then Verify Cancel Employee Card tile is not displayed