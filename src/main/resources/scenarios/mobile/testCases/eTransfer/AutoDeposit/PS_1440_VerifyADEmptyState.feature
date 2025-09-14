@AutoDeposit @PS-1440 @Regression
Feature: PS-1440 - Verify Autodeposit Empty State

  Scenario: PS-1440==> Verify Autodeposit Empty State (no registrations in list, empty state)
    Given I launch application by name "BMO"
    When Login with a card, with no AD registration
    Then Navigate and select INTERAC e-Transfer via More menu

    And Select "Manage Autodeposit" from eTransfer landing screen
    Then Verify Empty state of Manage Autodeposit Registration screen and user interactions

    And Verify Empty state of Manage Autodeposit Registration screen
    Then Select 'Register Now' button and Navigate to Autodeposit Registration form


