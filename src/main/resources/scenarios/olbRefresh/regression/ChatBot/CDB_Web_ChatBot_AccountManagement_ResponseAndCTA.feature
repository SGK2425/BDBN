@Web-Regression-ChatBot-AccountManagement-ResponseAndCTA
Feature: CDB - Web - Regression - ChatBot - Account Management - Response And CTA Validations

  Scenario: Login and Chatbot Launch
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And ChatBot - Reset Response Maps
    When Wait For Account Summary Screen to Load
    And ChatBot - Click on the chatbot icon
    Then ChatBot - Verify home screen

  @Main_AccountMgmt_ViewExportStatement
  Scenario: Main_AccountMgmt_ViewExportStatement
    Given ChatBot - Enter an utterance
    Then ChatBot - Verify the utterance bubble responses and cta's

  @Main_AccountMgmt_SwitchToEStatements
  Scenario: Main_AccountMgmt_SwitchToEStatements
    Given ChatBot - Enter an utterance
    Then ChatBot - Verify the utterance bubble responses and cta's

  @Main_AccountMgmt_ChangeResetPswd
  Scenario: Main_AccountMgmt_ChangeResetPswd
    Given ChatBot - Enter an utterance
    Then ChatBot - Verify the utterance bubble responses and cta's

  @Main_Other_ViewCreditScore
  Scenario: Main_Other_ViewCreditScore
    Given ChatBot - Enter an utterance
    Then ChatBot - Verify the utterance bubble responses and cta's

  @Main_AccountMgmt_BiometricSettings
  Scenario: Main_AccountMgmt_BiometricSettings
    Given ChatBot - Enter an utterance
    Then ChatBot - Verify the utterance bubble responses and cta's

  @Main_AccountMgmt_BiometricSettings_iOS
  Scenario: Main_AccountMgmt_BiometricSettings_iOS
    Given ChatBot - Enter an utterance
    Then ChatBot - Verify the utterance bubble responses and cta's

  @Main_AccountMgmt_BiometricSettings_Android
  Scenario: Main_AccountMgmt_BiometricSettings_Android
    Given ChatBot - Enter an utterance
    Then ChatBot - Verify the utterance bubble responses and cta's

  @Main_AccountMgmt_EditAccountName
  Scenario: Main_AccountMgmt_EditAccountName
    Given ChatBot - Enter an utterance
    Then ChatBot - Verify the utterance bubble responses and cta's

  @Main_AccountMgmt_EditAccountholderName
  Scenario: Main_AccountMgmt_EditAccountholderName
    Given ChatBot - Enter an utterance
    Then ChatBot - Verify the utterance bubble responses and cta's

  @Main_Visit_Account
  Scenario: Main_Visit_Account
    Given ChatBot - Enter an utterance
    Then ChatBot - Verify the utterance bubble responses and cta's