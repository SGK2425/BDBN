@Error-BDBN-364
Feature: Test components in isolation

  Scenario: Test Error Page - check page components
    Given  User loaded components page
    When  Error page is displayed
    Then  Page Title is displayed
    And  Page body is displayed
    And Page button is displayed

  Scenario: Test Error Page - check page components
    Given  Error page is displayed
    When  User selects Error Page Button
    Then  Navigate the user to the Menu they attempted accessing