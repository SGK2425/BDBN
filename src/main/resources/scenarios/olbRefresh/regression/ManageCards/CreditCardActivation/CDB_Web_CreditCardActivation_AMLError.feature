@Web-Regression-CC-Activation-AML-Error
Feature: CDB - Web - Regression - Manage Cards - Credit Card Activation - AML Error

  Scenario: Pre-Condition - Login with Card - Manage Card Tab.
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When Account Summary - Click on Credit Card used to Login
    And Wait for Credit Card Overview screen to load
    Then Navigate to Manage Card Tab

  @CCA0017
  Scenario: Verify AML error on CC Activation Tile and Branch locator link navigation.
    Given Verify CC Activation tile
    Then Verify CC Activation tile AML error content and Branch locator navigation
