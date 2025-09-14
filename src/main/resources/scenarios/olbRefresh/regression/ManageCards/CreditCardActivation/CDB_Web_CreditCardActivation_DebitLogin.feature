@Web-Regression-CC-Activation
Feature: CDB - Web - Regression - Manage Cards - Credit Card Activation

  Scenario: Pre-Condition-Login-with-Card
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load

#  Rule : userCCA1 - Linked Card
  @CCA0001
  Scenario: Verify CC Activation tile, Tips content and Enabled status message
    When User selects credit card with Good Status
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    Then Verify CC Activation tile
    And Verify CC Activation right-hand section Tips content
    And Verify CC Activation tile content for eligible credit cards

  @CCA0003
  Scenario: Verify navigation and content of Activate your new card takeover
    Given Navigate to Account Summary page
    When User selects credit card with Good Status
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    And User clicks on Activate Your New Card tile
    Then Credit Card Activation - Verify Activate Your New Card takeover content

  @CCA0020
  Scenario: Verify CC Activation - Invalid Field check
    When Credit Card Activation - User clicks on submit button on Activate Your New Card takeover
    Then Credit Card Activation - Invalid values check on Date field
    And Credit Card Activation - Invalid values check on CVV field

  @CCA0021
  Scenario: Verify Cancel button for the Credit card Activation
    When Credit Card Activation - User clicks on cancel button on Activate Your New Card takeover
    Then Verify CC Activation tile

#  Rule : userCCA1 - MasterCard1
  @CCA0006
  Scenario: Verify error on CC Activation Tile for a card that has BadStatus error
    Given Navigate to Account Summary page
    When User selects credit card with Bad Status error
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    Then Verify CC Activation tile BadStatus error Content and Tile Status

#  Rule : userCCA1 - MasterCard2
  @CCA0019
  Scenario: Verify error on CC Activation Tile for a card that is Already activated
    Given Navigate to Account Summary page
    When User selects already activated credit card
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    Then Verify CC Activation tile AlreadyActivated Error Content and Tile Status

#  Rule : userCCA1 - MasterCard3
  @CCA0012 @CCA0013
  Scenario: Verify AML error on CC Activation Tile for a card that has AML value other than 3.
    Given Navigate to Account Summary page
    When User selects credit card with AML value other than 3
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    Then Verify CC Activation tile AML error content and Branch locator navigation