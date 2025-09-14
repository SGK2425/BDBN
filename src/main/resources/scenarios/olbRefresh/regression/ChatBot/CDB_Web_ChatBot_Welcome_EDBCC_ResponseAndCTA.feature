@Web-Regression-ChatBot-Welcome-EDBCC-ResponseAndCTA
Feature: CDB - Web - Regression - ChatBot - EDBCC- Response And CTA Validations

    #Welcome
    @General_Legal_Welcome_EDBCC_1stVisit
    Scenario: Login and General_Legal_Welcome_EDBCC_1stVisit
      Given Mobile - Uninstall current BMO App
        And ChatBot - Reset Response Maps
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And ChatBot - Click on the chatbot icon
        And ChatBot - Verify home screen
      Then ChatBot - Verify the utterance bubble responses and cta's

    Scenario: Logout of Device and Relaunch the App
      Given ChatBot - Close ChatBot
        And Sign out from Application
      When I close BMO application and relaunch
        And Login customer with card number
        And Wait For Account Summary Screen to Load
        And ChatBot - Reset Response Maps
      Then ChatBot - Click on the chatbot icon
        And ChatBot - Verify home screen

    @General_Legal_Welcome_EDBCC_2ndVisit
    Scenario: General_Legal_Welcome_EDBCC_2ndVisit
      Then ChatBot - Verify the utterance bubble responses and cta's

    #Main Menu
    @Menu_Main_BRANCHING
    Scenario: Menu_Main_BRANCHING
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    #Declined transaction
    @Main_Other_DeclinedTransation
    Scenario:Main_Other_DeclinedTransation
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Other_DeclinedTransation_CreditCard
    Scenario:Main_Other_DeclinedTransation_CreditCard
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    #Error
    @Main_Errors_SystemDown
    Scenario: Main_Errors_SystemDown
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    #Primary Transfers
    @Menu_PrimaryTransfers
    Scenario: Menu_PrimaryTransfers
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's