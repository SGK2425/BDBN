@Web-Regression-CC-Activation-Error-Combination
Feature: CDB - Web - Regression - Manage Cards - Credit Card Activation

  Scenario: Pre-Condition - Login with Card - Manage Card Tab.
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load

#  Rule : userCCA1 - CreditCard1
  @CCA0014
  Scenario: Verify AML error on CC Activation Tile for a card that has AML value Null.
    When User selects credit card with AML value Null
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    Then Verify CC Activation tile AML error content and Branch locator navigation

#  Rule : userCCA1 - CreditCard2
  @CCA0008 @CCA0010
  Scenario: Verify error on CC Activation Tile for a card that has OCIF error
    Given Navigate to Account Summary page
    When User selects credit card with OCIF profile error
    And Wait For Account Details Screen to Load
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    Then Verify CC Activation tile OCIF error Content and Tile Status

#  Rule : userCCA1 - CreditCard3
  @CCA0015
  Scenario: Verify error on CC Activation Tile for a card that has AML and BadStatus error
    Given Navigate to Account Summary page
    When User selects credit card with both AML and Bad status errors
    And Wait For Account Details Screen to Load
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    Then Verify CC Activation tile AML error content and Branch locator navigation

#  Rule : userCCA1 - CreditCard4
  @CCA0011
  Scenario: Verify error on CC Activation Tile for a card that is already Activated and OCIF profile error
    Given Navigate to Account Summary page
    When User selects credit card that is Activated but has OCIF profile error
    And Wait For Account Details Screen to Load
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    Then Verify CC Activation tile OCIF error Content and Tile Status

#  Rule : userCCA1 - CreditCard5
  @CCA0007
  Scenario: Verify error on CC Activation Tile for a card that is already Activated, but has BAD Status errors.
    Given Navigate to Account Summary page
    When User selects credit card that is Activated but has BAD status errors
    And Wait For Account Details Screen to Load
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    Then Verify CC Activation tile AlreadyActivated Error Content and Tile Status