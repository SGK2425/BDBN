@Web-Regression-CancelEmployeeCC-NCCS @BDBN-14680

Feature: Cancel Employee Credit Card functionality for NCCS CreditCards
 #This script will check the Cancel Employee Credit Card functionality

  @CECNCCS001
  Scenario: Verify user is navigated to Cancel Employee Card from NCCS Credit card
    Given BOS - Sign In : Verify Credential and Authenticate
       And BOS - Cancel Employee card : Init Cancel Employee Credit Card
       And Get Eligible Accounts to be displayed
    When Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on linked card to select on Account Summary Page
      And Wait For Account Details Screen to Load
      And Navigate to Manage Your Mastercard
      And Wait for Manage Your Mastercard page to load
    Then Verify the Cancel Employee Card Tile Display
      And Navigate to Cancel Employee Card