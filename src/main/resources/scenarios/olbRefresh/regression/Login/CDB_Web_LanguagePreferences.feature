@Web-Regression-LangPreferences
Feature: Verifying the application language preferences

  @langPref001
  Scenario: Verify if the application language is set based on URL language parameter.
    Given Launch app in browser with Language parameter for French
    And Verify if the application language is set to french
    Given Launch app in browser with Language parameter for English
    And Verify if the application language is set to english
    Given Launch app in browser with Language parameter other than en or fr
    And Verify if the application language is set to english

  @langPref002
  Scenario: Verify if the application language is preserved.
    Given Launch app in browser without language parameter
    Then Set the application language to english
    And Verify if the application language is set to english
    Then Set the application language to french
    And Verify if the application language is set to french

  Scenario: Clean-up steps- Reset the application language.
    Given Set the application lang to a language provided by user via VM/Bamboo parameter