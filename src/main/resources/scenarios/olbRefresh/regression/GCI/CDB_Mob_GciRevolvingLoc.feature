@Mobile-Regression-GCI-LandingPage
Feature: Navigate through Account Details page to validate GCI Link

  @GCI-002
  Scenario: Launch and verify GCI through CDB Home Screen for Revolving
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And User Click on Linked Mortgage Account to Select on Account Summary Page
    And Wait For Account Details Screen to Load
    And Account Details - Click Add Creditor Insurance link on screen
    Then GCI - Validate customer is successfully on landing page

