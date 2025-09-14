@Web-Regression-ChatBot-Internal-Navigation
Feature: CDB - Web - Regression - BillPayment - ChatBot - In App Navigation

    Scenario: Pre-Condition - Login with Debit Card
      Given Launch app and Verify Home Screen
        And Login customer with card number
        And ChatBot - Reset Response Maps
      When Wait For Account Summary Screen to Load
      Then ChatBot - Click on the chatbot icon
        And ChatBot - Verify home screen

    @Menu_Bills_1
    Scenario: Trigger Menu Bills utterance
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_PayBill
    Scenario: Trigger Pay a Bill utterance
      Given ChatBot - User click on Pay a Bill CTA
      When ChatBot - Verify the utterance bubble responses and cta's

    Scenario: Verify In App Navigation
      Then ChatBot - User click on Pay a Bill CTA
        And Verify Manage Payee Tab on Bill Payments