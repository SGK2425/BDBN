@Mob-Regression-HelpCenter
Feature: Mobile App Version - Help & Support

  Scenario: Help Centre - Verify Mobile App Version
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Help centre link
    Then Verify Help centre title
    And Verify app version at the bottom of the help centre page