
Feature: Test components in isolation

  @BDBN204
  Scenario: Test tooltip - tile body close button
    When  User loaded components page
    Then  Open tooltip and check title body closing from button
    And  Open tooltip and move cursor check if it is anchored click outside from tooltip and allow only one tooltip to be displayed
