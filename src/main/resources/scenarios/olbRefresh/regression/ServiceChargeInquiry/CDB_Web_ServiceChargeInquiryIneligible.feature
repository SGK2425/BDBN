@BDBN-14519

Feature: Service Charge Inquiry functionality for Ineligible Users

  @SCIIE001
  @CDB-Web-Regression-ServiceChargeIneligibleCC
  Scenario: Verify Service charge inquiry tile is not displayed
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Bank Services Link
    Then Verify Service charge inquiry Not Displayed

  @SCIIE002
  @CDB-Web-Regression-ServiceChargeIneligibleRC
  Scenario: Verify Service charge inquiry tile is not displayed
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Bank Services Link
    Then Verify Service charge inquiry Not Displayed

  @SCIIE003
  @CDB-Web-Regression-ServiceChargeIneligibleSBCC
  Scenario: Verify Service charge inquiry tile is not displayed
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Bank Services Link
    Then Verify Service charge inquiry Not Displayed