@Web-Regression-ChatBot-Phatic-ResponseAndCTA
Feature: CDB - Web - Regression - ChatBot - Phatic- Response And CTA Validations

    Scenario: Login and Chatbot Launch
      Given Launch app and Verify Home Screen
        And Login customer with card number
        And ChatBot - Reset Response Maps
      When Wait For Account Summary Screen to Load
        And ChatBot - Click on the chatbot icon
      Then ChatBot - Verify home screen

    @General_Insult
    Scenario: General_Insult
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @General_Compliment
    Scenario: General_Compliment
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @General_Greeting
    Scenario: General_Greeting
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @General_Gratitude
    Scenario: General_Gratitude
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's


