@Web-Regression-CC-Activation-CClogin
Feature: CDB - Web - Regression - Manage Cards - Credit Card Activation - CardNotActivated

  Scenario: Pre-Condition - Login with Card - Manage Card Tab.
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When Account Summary - Click on Credit Card used to Login
    And Wait for Credit Card Overview screen to load
    Then Navigate to Manage Card Tab

  @CCA0002
  Scenario: Verify CC Activation tile for the Credit card that is not Activated.
    Given Verify CC Activation tile
    When Verify CC Activation right-hand section Tips content
    Then Verify CC Activation tile content for eligible credit cards
    And User clicks on Activate Your New Card tile
    Then Credit Card Activation - Verify Activate Your New Card takeover content

  @CCA0005
  Scenario: Verify CC Activation - Invalid Field check
    When Credit Card Activation - User clicks on submit button on Activate Your New Card takeover
    Then Credit Card Activation - Invalid values check on Date field
    And Credit Card Activation - Invalid values check on CVV field

  @CCA0004
  Scenario: Verify Cancel button for the Credit card Activation
    When Credit Card Activation - User clicks on cancel button on Activate Your New Card takeover
    Then Verify CC Activation tile
