@AutoDeposit @PS-8
Feature: PS-8 - [Promotion] First time visiting the Auto Deposit Registration Page

  @PS-645
  Scenario: PS-645 ==> Verify first time AD registration screen (no registrations in list, empty state)
    Given I launch application by name "BMO"
    When Login with a card, with no AD registration
    Then Navigate and select INTERAC e-Transfer via More menu
    Then Select "Manage Autodeposit" from eTransfer landing screen
    Then Verify Empty state of Manage Autodeposit Registration screen and user interactions

  @PS-644
  Scenario: PS-644 ==> Verify that for first-time AD Registration, card holder is able to select 'Register Now' button
    And Verify Empty state of Manage Autodeposit Registration screen
    Then Select 'Register Now' button and Navigate to Autodeposit Registration form


