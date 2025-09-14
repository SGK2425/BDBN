@SendMoneyFormInLineErrors @PS-3528 @PS-2897
Feature: PS-2902 - [Mobile] Verification Screen for Send Money

 @PS-3462
  Scenario:PS-3462 [MOB] Verify inline Errors on new Send Money form
    Given I launch application by name "BMO"
    And Login with a "DebitCard" card
    Then Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    Then Verify Contact Screen Content
    And Select a Contact by Index "2"
    And Select Continue button on EMT form
    Then Verify amount, account and security question fields in-line errors on EMT form
    And Enter amount "30000.15" in Send Money form
    And Select Continue button on EMT form
    Then Verify Amount Max limit error on EMT form

  Scenario:PS-3474 [MOB] Verify new send money form retains user inputs - After Changing contact
    When Navigate to select an Account screen by Index "1"
    And Enter amount "10.10" in Send Money form
    And Enter message "Send Money Testing via Automation Script .... Send Money transaction using new Send Money Form flow..." in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    Then Wait for Review and Confirm screen to load
    And Select Back Button
    Then Wait for Send Money form to load
    And Select Back Button
    Then Select a Contact by Index "1"
    And I verify input values displayed on Send money form
