@AutoDeposit @PS-2
  Feature: PS-2 - [Promotion] Find Manage Auto Deposit in the e-Transfer Menu


    @PS-461
    Scenario: PS-461 ==> Verify Manage Autodeposit is shown in e-Transfer Menu for EMT Registered card
      Given I launch application by name "BMO"
      When Login with a "DebitCard" card
      Then Navigate and select INTERAC e-Transfer via More menu
      Then Verify "Manage Autodeposit" option is shown in eTransfer landing screen


    @PS-665
    Scenario: PS-665 ==> Verify Manage Autodeposit is shown in e-Transfer Menu for Non EMT Registered card
      Given I launch application by name "BMO"
      When Login with a card, with no EMT registration
      Then Navigate and select INTERAC e-Transfer via More menu
      Then Verify "Manage Autodeposit" option is shown in eTransfer landing screen

