@SendMoneyVerification @SendMoney @PS-2902
Feature: PS-2902 - [Mobile] Verification Screen for Send Money

  @PS-3405
  Scenario:PS-3405 [MOB] new Send money verification screen validations
    Given I launch application by name "BMO"
    And Login with a "DebitCard" card
    Then Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    Then Verify Contact Screen Content
    And Select a Contact by Index "2"

  Scenario: PS-3405 [MOB] submit Send Money form with all required fields
    And Enter amount "10.10" in Send Money form
    Then Navigate to select an Account screen by Index "1"
    And Enter message "Send Money Testing via Automation Script .... Send Money transaction using new Send Money Form flow..." in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    Then Wait for Review and Confirm screen to load

  Scenario:PS-3405 [MOB] Verify send money review screen and details displayed
    Given Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    Then Submit the Review and confirm details


