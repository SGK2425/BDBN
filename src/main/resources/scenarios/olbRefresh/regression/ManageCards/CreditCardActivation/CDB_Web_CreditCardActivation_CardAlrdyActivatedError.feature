@Web-Regression-CC-Activation-AlrdyActivated-Error
Feature: CDB - Web - Regression - Manage Cards - Credit Card Activation - AlrdyActivated Error

  Scenario: Pre-Condition - Login with Card - Manage Card Tab.
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When Account Summary - Click on Credit Card used to Login
    And Wait for Credit Card Overview screen to load
    Then Navigate to Manage Card Tab

  @CCA0020
  Scenario: Verify AlrdyActivated error on CC Activation Tile
    Given Verify CC Activation tile
    Then Verify CC Activation tile AlreadyActivated Error Content and Tile Status
