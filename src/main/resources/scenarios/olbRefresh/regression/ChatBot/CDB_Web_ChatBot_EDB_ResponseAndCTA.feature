@Web-Regression-ChatBot-EDB-ResponseAndCTA
Feature: CDB - Web - Regression - ChatBot - EDB- Response And CTA Validations

    Scenario: Login and Chatbot Launch
      Given Launch app and Verify Home Screen
        And Login customer with card number
        And ChatBot - Reset Response Maps
      When Wait For Account Summary Screen to Load
        And ChatBot - Click on the chatbot icon
      Then ChatBot - Verify home screen

    @Main_EDB_MobileChquDeposit
    Scenario: Main_EDB_MobileChquDeposit
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's


    @Main_EDB_CheckHoldFunds
    Scenario: Main_EDB_CheckHoldFunds
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's


    @Main_EDB_ViewDebitLimits
    Scenario: Main_EDB_ViewDebitLimits
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    #Account Management
    @Main_AccountMgmt_EDB_CloseAccount
    Scenario: Main_AccountMgmt_EDB_CloseAccount
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's