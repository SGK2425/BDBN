@Web-Regression-ChatBot-Cards-ResponseAndCTA
Feature: CDB - Web - Regression - ChatBot - Response And CTA Validations

    Scenario: Login and Open ChatBot
      Given Launch app and Verify Home Screen
        And Login customer with card number
        And ChatBot - Reset Response Maps
      When Wait For Account Summary Screen to Load
        And ChatBot - Click on the chatbot icon
      Then ChatBot - Verify home screen

    @Main_Cards_Limit
    Scenario: Main_Cards_Limit
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Menu_Cards
    Scenario: Menu_Cards
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_Replace_BRANCHING
    Scenario: Main_Cards_Replace_BRANCHING
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Menu_Cards
    Scenario: Menu_Cards
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_ReplaceLostStolen
    Scenario: Main_Cards_ReplaceLostStolen
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_ReplaceDamage
    Scenario: Main_Cards_ReplaceDamage
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_Lock
    Scenario: Main_Cards_Lock
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_Lock_CC
    Scenario: Main_Cards_Lock_CC
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_Lock_DB
    Scenario: Main_Cards_Lock_DB
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_Unlock
    Scenario: Main_Cards_Unlock
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_ChangePIN
    Scenario: Main_Cards_ChangePIN
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_Activate
    Scenario: Main_Cards_Activate
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_PayBill
    Scenario: Main_Cards_PayBill
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_PayBill_BMO
    Scenario: Main_Cards_PayBill_BMO
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_PayBill_AnotherBank
    Scenario: Main_Cards_PayBill_AnotherBank
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_AddUser
    Scenario: Main_Cards_AddUser
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_CloseCreditCard
    Scenario: Main_Cards_CloseCreditCard
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_NotReceived
    Scenario: Main_Cards_NotReceived
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_NotReceived_Expiring
    Scenario: Main_Cards_NotReceived_Expiring
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Cards_NotReceived_Replacement
    Scenario: Main_Cards_NotReceived_Replacement
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's








