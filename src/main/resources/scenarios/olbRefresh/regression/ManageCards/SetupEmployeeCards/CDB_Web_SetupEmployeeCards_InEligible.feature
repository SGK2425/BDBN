@BDBN-14887

  Feature: Setup Employee Card functionality for Employee Credit cards
    #This script will check the Setup Employee Credit Card functionality for ineligible users

  @Web-Regression-SetupEmployeeCards-IE-NCCS @SECIE001
    Scenario: Verify Setup Employee Card is not displayed for NCCS Employee Credit card
     Given BOS - Sign In : Verify Credential and Authenticate
       And Launch app and Verify Home Screen
       And Login customer with card number
      When Wait For Account Summary Screen to Load
       And User Click on linked card to select on Account Summary Page
       And Wait For Account Details Screen to Load
      Then Navigate to Manage Your Mastercard
       And Wait for Manage Your Mastercard page to load
       And Verify Setup Employee Cards Tile is not Displayed

    @Web-Regression-SetupEmployeeCards-IE  @SECIE002
    Scenario: Verify Setup Employee Card is not displayed for TSYS Employee Credit card
      Given BOS - Sign In : Verify Credential and Authenticate
        And Launch app and Verify Home Screen
        And Login customer with card number
       When Wait For Account Summary Screen to Load
        And User Click on linked card to select on Account Summary Page
        And Wait For Account Details Screen to Load
       Then Navigate to Manage Your Mastercard
        And Wait for Manage Your Mastercard page to load
        And Verify Cancel Employee Card tile is not displayed