@BDBN205
Feature: Test components in isolation - In Line errors

  Scenario: Test select dropdown - select option from dropdown
    Given  User loaded components page
    Then  User selects an option from select dropdown and option is selected
    And  User enter wrong info and errors are displayed as single, double or no Errors due to revalidation and helper text is under inline error
