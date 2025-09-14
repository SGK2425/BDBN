@Web-Regression-ManageCashAdv-IE @BDBN-12904

  Feature: Manage cash advance functionality for Ineligible users

  @MCAP-IE001
    Scenario: Verify Manage Cash Advance tile is not displayed for TSYS Employee Credit card
     Given  Launch app and Verify Home Screen
       And Login customer with card number
      When Wait For Account Summary Screen to Load
       And User Click on linked card to select on Account Summary Page
       And Wait For Account Details Screen to Load
      Then Navigate to Manage Your Mastercard
       And Wait for Manage Your Mastercard page to load
       And Verify Manage Cash Advance Preference Tile is not Displayed