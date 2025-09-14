@Web-Regression-BankServices-LinkYourAccountsTile @BDBN-9180
Feature: BDBN - Web - Regression - Display Link Account Card/Tile on Bank Services Page

  @DLAC001
  Scenario: Verify Link Your Accounts tiles on Banking Services page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load
    And User click on Bank Services Sub-header
    And Verify Banking Services Page
    And Verify Link Account Card Tile on Bank Services page
    And Navigate to Link Your Account page
    And Navigate to Bank Services page
    And Verify Link Account Card Tile on Bank Services page


# Card Used 5510290013000301