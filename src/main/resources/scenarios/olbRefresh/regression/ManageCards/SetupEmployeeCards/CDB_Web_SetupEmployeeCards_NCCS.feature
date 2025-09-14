@Web-Regression-SetupEmployeeCards-NCCS  @BDBN-14887

Feature: Setup employee cards functionality for Eligible Small Business NCCS creditcards
 #This script will check the Setup Employee Credit Card functionality

  @SEC-NCCS-001
  Scenario: Verify user is navigated to Setup Employee Card from NCCS Credit card
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
     When User Click on linked card to select on Account Summary Page
      And Wait For Account Details Screen to Load
      And Navigate to Manage Your Mastercard
     Then Wait for Manage Your Mastercard page to load
      And Verify Setup Employee Cards Tile is Displayed