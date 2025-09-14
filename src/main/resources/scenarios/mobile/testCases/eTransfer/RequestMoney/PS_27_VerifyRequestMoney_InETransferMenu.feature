@RequestMoney @PS-27
Feature: PS-27 - [Mobile] Add Request Money to the Interac e-Transfers Menu

  @PS-1781
  Scenario: PS-1781 ==> [MOB] - Verify Request Money option available in INTERAC e-Transfer Menu
    Given I launch application by name "BMO"
    When Login with a "DebitCard" card
      And Navigate and select INTERAC e-Transfer via More menu
    Then Verify "Request Money" option is shown in eTransfer landing screen