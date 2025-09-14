@BDBN228
Feature: Test components in isolation

  Scenario: Test Modal - Exit from close btn
    Given  User loaded components page
    When  Modal is selected
    And Verify modal is open
    And  User selects modal close button
    Then  Verify modal is closed

  Scenario: Test Modal - Refresh Browser
    Given  Modal is selected
    And Verify modal is open
    When  User refresh browser
    Then  Verify modal is closed

  Scenario: Test Modal - ESC key
    Given  Modal is selected
    And Verify modal is open
    When  User press ESC key
    Then  Verify modal is closed

  Scenario: Test Modal - Underlay Exit
    Given  Modal is selected
    And Verify modal is open
    When  User click outside modal
    Then  Verify modal is closed

  Scenario: Test Modal - Title and Body
    Given  Modal is selected
    And Verify modal is open
    Then  Modal Title and Body should be displayed

