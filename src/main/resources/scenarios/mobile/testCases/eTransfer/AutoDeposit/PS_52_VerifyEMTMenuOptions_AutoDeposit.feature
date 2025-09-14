@AutoDeposit @PS-52
Feature: PS-52 - [Function] - Select Manage Auto Deposit in the e-Transfer Menu

  @PS-199
  Scenario: PS-199 ==> Verify that an existing user is able to navigate to 'Manage Auto Deposit' in EMT landing screen
    Given I launch application by name "BMO"
    When Login with a "DebitCard" card
    Then Navigate and select INTERAC e-Transfer via More menu
    Then Verify "Send Money" option is shown in eTransfer landing screen
    Then Verify "Manage Autodeposit" option is shown in eTransfer landing screen


  @PS-196
  Scenario: PS-196 ==> Verify that ineligible EMT accounts user is able to navigate to 'Manage Auto Deposit' in EMT landing screen
    Given I launch application by name "BMO"
    When Login with a card, with no Eligible EMT Accounts
    Then Navigate and select INTERAC e-Transfer via More menu
    Then Verify "Send Money" option is shown in eTransfer landing screen
    Then Verify "Manage Autodeposit" option is shown in eTransfer landing screen


  @PS-197
  Scenario: PS-197 ==> Verify that non AD registered user is able to navigate to 'Manage Auto Deposit' in EMT landing screen
    Given I launch application by name "BMO"
    When Login with a card, with no AD registration
    Then Navigate and select INTERAC e-Transfer via More menu
    Then Verify "Send Money" option is shown in eTransfer landing screen
    Then Verify "Manage Autodeposit" option is shown in eTransfer landing screen