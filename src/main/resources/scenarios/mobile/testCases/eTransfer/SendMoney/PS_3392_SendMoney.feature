@SendMoney @SendMoneyForm @PS-2897
Feature: PS-2897 - [Mobile] Display the New Send Money Form

  @PS-3476
  Scenario: PS-3476 - [MOB] Verify via INTERAC More Menu - Invoke Send Money flow and Select an existing Contact
    Given I launch application by name "BMO"
    And Login with a "DebitCard" card
    Then Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    Then Verify Contact Screen Content
    And Select a Contact by Index "2"

  @PS-3459
    Scenario: PS-3459 - [MOB] Verify new send money form - Empty State
    Then Verify Send Money form with empty fields

  @PS-3483
  Scenario: PS-3483 - [MOB] submit Send Money form with all required fields
    Then Enter amount "10.10" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Send Money Testing via Automation Script .... Send Money transaction using new Send Money Form flow..." in Send Money form

  @PS-3460
  Scenario: PS-3460 - [MOB] Verify Send Money Security question Form and submit Q&A
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
