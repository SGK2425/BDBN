@Web-Regression-CC-BankServices-LinkYourAccountsTile @BDBN-9126
Feature: Web - Regression - Suppress Link Your Account Card/Tile on Bank Services Page when Login with Credit Card

  @SLAC001
  Scenario: Suppress Link Your Account Card/Tile on Bank Services Page when Login with Credit Card
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load
    And User click on Bank Services Sub-header
    And Verify Banking Services Page
    And Verify suppress of Link Your Accounts tile on Banking Services page

# Card Used 4139090000006608