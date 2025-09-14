@BDBN-805
Feature: Test components in isolation - In Line errors

  Scenario: Verify DropDown
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Check AcctListDropDown