@AutoDeposit @Regression @PS-1437
Feature: PS-1437 - [Regression] - Verify EMT Menu options for EMT Registered Business Card

  Scenario: PS-1437 ==> Verify EMT Menu options are shown for EMT registered Business Card
    Given I launch application by name "BMO"
    When Login with a "DebitCard" card
    Then Navigate and select INTERAC e-Transfer via More menu
    Then Verify "Send Money" option is shown in eTransfer landing screen
    Then Verify "Manage Autodeposit" option is shown in eTransfer landing screen
