@Web-Regression-ChatBot-AccountTransfers-ResponseAndCTA
Feature: CDB - Web - Regression - ChatBot - Account Transfers - Response And CTA Validations

  Scenario: Pre-Condition - Login and Open ChatBot
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And ChatBot - Reset Response Maps
    When Wait For Account Summary Screen to Load
      And ChatBot - Click on the chatbot icon
    Then ChatBot - Verify home screen

    @Menu_AccountTransfers
    Scenario: Menu_AccountTransfers
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_TransferBtwnAccount_MakeTransfer
    Scenario: Main_TransferBtwnAccount_MakeTransfer
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_TransferBtwnAccount_ViewScheduled
    Scenario: Main_TransferBtwnAccount_ViewScheduled
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_TransferBtwnAccount_CancelEdit
    Scenario: Main_TransferBtwnAccount_CancelEdit
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_TransferBtwnAccount_CDNUSAccounts
    Scenario: Main_TransferBtwnAccount_CDNUSAccounts
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_TransferBtwnAccount_ViewHistory
    Scenario: Main_TransferBtwnAccount_ViewHistory
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's