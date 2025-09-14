@Regression-ManageContacts
Feature: Regression - Manage Contacts by Add / Edit / Delete contacts

  Scenario: Pre-Condition - Ensure EMT Contacts available
    Given CHS - EMT: Get and Save EMT Profile ID
    Then CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts

  Scenario: Verify Manage your Contacts List screen
    Given Launch app and Login with card type "DebitCard" and Navigate to INTERAC eTransfer via More Menu
    When  Select "Manage contacts" from eTransfer landing screen
    Then Verify Manage your contacts list screen

  Scenario: Verify Add a New Contact via Manage Contacts flow
    Given Verify Add a New Contact screen and enter Contact details, check inline errors
    Then Select Add Contact and wait for next screen

  Scenario: Verify Add Contacts Confirmation screen and Edit contact via Send Money form
    Given Verify Add Contacts Success confirmation screen and navigate to Send Money Form
      And Verify Contact matches in EMT forms
    When Verify Edit Contact from Send or Request Money form and enter Contact details
      And Save Contact and wait for next screen
    Then Navigate Back and verify contact exists in Contacts List

  Scenario: Verify Add a New Contact via Send Money form
    Given Verify Add a New Contact screen and enter Contact details, check inline errors
      And Select Add Contact and wait for next screen
    When Verify Contact matches in EMT forms
    Then Navigate Back and verify contact exists in Contacts List
      And Select Close Button
      And Select Yes Button

  Scenario: Verify Contact Details screen
    Given Select "Manage contacts" from eTransfer landing screen
    When Select Contact by Name in Contacts List
    When Verify Contact Details Screen

  Scenario: Verify Edit Contact from Details Screen
    Given Verify Edit Contact from Contact Details screen and enter Contact details
      And Save Contact and wait for next screen
    When Verify Contact Details Screen
    Then Navigate Back and verify contact exists in Contacts List

  Scenario: Delete All New Added Contacts
    Given Select Contact by Name in Contacts List
    When Delete Contact from Details Screen
    Then Delete all Newly added Contacts

  Scenario: TearDown - Ensure All New EMT Contacts added during execution are deleted
    Given CHS - EMT: TearDown: Delete all contacts added during execution
      And CHS - EMT: TearDown: Ensure undesired EMT contacts are deleted