@Prod-ManageContacts
Feature: Prod - Manage Contacts by Add / Edit contacts

  Scenario: Verify Manage your Contacts List screen
    Given Launch app and Login with card type "DebitCard" and Navigate to INTERAC eTransfer via More Menu
    When  Select "Manage contacts" from eTransfer landing screen
    Then Verify Manage your contacts list screen

  Scenario: Verify Add a New Contact Screen via Manage Contacts flow
    Given Verify Add a New Contact screen and enter Contact details, check inline errors
    When Select Close Button
    Then Verify Manage your contacts list screen

  Scenario: Verify Contact Details screen
    Given Select a Contact by Index "1"
    When Verify Contact Details Screen

  Scenario: Verify Edit Contact from Details Screen
    Given Verify Edit Contact from Contact Details screen and enter Contact details
    When Select Close Button
      And Select Back Button
    Then Verify Manage your contacts list screen
      And Select Back Button

  Scenario: Verify Contact in EMT form matches and able to Edit contact via EMT form
    Given  Select "Send money" from eTransfer landing screen
      And Select a Contact by Index "1"
      And Verify Contact matches in EMT forms
    When Verify Edit Contact from Send or Request Money form and enter Contact details
      And Select Close Button
      And Select Back Button
    Then Verify Contact Screen Content