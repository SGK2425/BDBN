@AddNewContact @PS-2526
Feature:[Mobile] Send Money - Add a Contact and their details

  @PS-3487
  Scenario: PS-3487 - [MOB] Add a new contact during send money flow
    Given I launch application by name "BMO"
    And Login with a "DebitCard" card
    Then Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Add a new random EMT Contact

  Scenario: Fill the Send Money Form and submit details to review & confirm screen
    Then Enter amount "10.10" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Send Money Testing via Automation Script .... Send Money transaction using new Send Money Form flow..." in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    Then Wait for Review and Confirm screen to load
