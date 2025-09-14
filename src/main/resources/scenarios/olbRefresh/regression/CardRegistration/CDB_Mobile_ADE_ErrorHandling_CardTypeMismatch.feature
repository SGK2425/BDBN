@Mob-Regression-ADE-ErrorHandling-CardType
Feature: CDB - Mobile - Regression - Debit Card Registration

  @ADE-CardTypeError001
  Scenario: ADE Enter details step error handling - attempt to register with Small Business Card
    Given Launch app and Verify Home Screen
    When Click on Debit card registration Link
    Then Navigate to Debit card registration step one
    And Click on Register Without Added Features button
    And Navigate to Debit card registration step two
    And User enters a Small Business Card Number and Phone Number
    And Click on Continue button - Debit Card Registration
    And Verify banner error for attempting with Small Business Card
    And User click back to sign in link on the banner error
    And User go back to the sign in page

  @ADE-CardTypeError002
  Scenario: ADE Enter details step error handling - attempt to register with credit card
    Given Click on Debit card registration Link
    When Navigate to Debit card registration step one
    Then Click on Register Without Added Features button
    And Navigate to Debit card registration step two
    And User enters a Credit Card Number and Phone Number
    And Click on Continue button - Debit Card Registration
    And Verify banner error for attempting with credit card
