@Web-Regression-CCBP
Feature: Navigate through Account Details page to validate CCBP Popup

  @CCBP-001
  Scenario:  Launch and verify CCBP through CDB Home Screen
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on First Mastercard
    And Account Details - Click Add Optional Balance Protection link on screen
    Then Account Details - Validate CCBP Popup is displayed