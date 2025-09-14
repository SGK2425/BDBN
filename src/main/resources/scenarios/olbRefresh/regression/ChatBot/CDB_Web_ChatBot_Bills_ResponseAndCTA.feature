@Web-Regression-ChatBot-Bills-ResponseAndCTA
Feature: CDB - Web - Regression - ChatBot - Bills - Response And CTA Validations

    Scenario: Pre-Condition - Login and Open ChatBot
      Given Launch app and Verify Home Screen
        And Login customer with card number
        And ChatBot - Reset Response Maps
      When Wait For Account Summary Screen to Load
        And ChatBot - Click on the chatbot icon
      Then ChatBot - Verify home screen

    @Menu_Bills_1
    Scenario: Menu_Bills_1
      When ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_PayBill
    Scenario: Main_Bill_PayBill
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Menu_Bills_2
    Scenario: Menu_Bills_2
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @FAQ_Menu_Bills
    Scenario: FAQ_Menu_Bills
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_SetupOngoingPayment
    Scenario: Main_Bill_SetupOngoingPayment
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_Add
    Scenario: Main_Bill_Add
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_EditDelete
    Scenario: Main_Bill_EditDelete
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_ViewSchedule
    Scenario: Main_Bill_ViewSchedule
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_CancelPayment
    Scenario: Main_Bill_CancelPayment
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_CancelPayment_InPast
    Scenario: Main_Bill_CancelPayment_InPast
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bills_CancellationConditions
    Scenario: Main_Bills_CancellationConditions
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_CancellationConditions_BillsPaidAtBranch
    Scenario: Main_Bill_CancellationConditions_BillsPaidAtBranch
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_CancelPayment_Scheduled
    Scenario: Main_Bill_CancelPayment_Scheduled
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_CancelPayment_PreAuthorized
    Scenario: Main_Bill_CancelPayment_PreAuthorized
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @Main_Bill_ViewPaymentHistory
    Scenario: Main_Bill_ViewPaymentHistory
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's

    @FAQ_Other_AccountNumberForSAAQ
    Scenario: FAQ_Other_AccountNumberForSAAQ
      Given ChatBot - Enter an utterance
      Then ChatBot - Verify the utterance bubble responses and cta's
