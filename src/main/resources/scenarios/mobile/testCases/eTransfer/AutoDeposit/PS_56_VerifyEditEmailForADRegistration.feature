@AutoDeposit @PS-56
Feature: PS-56 - [Registration] - Edit Prefilled Email Address


  @PS-328
  Scenario: PS-328 ==> [Registration] - Verify that an existing EMT user (never sent an EMT before) can edit and enter a new "email address" while registering for Auto Deposit
    Given I launch application by name "BMO"
    And Login with card type "DMC Retail" with "At least 1 AD" and select Manage Auto Deposit
    And Select Plus button and Navigate to Autodeposit Registration form
    When Select email on Autodeposit Registration Form
    And Edit email to "firstemail@quantum.com" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify email "firstemail@quantum.com" on Autodeposit Registration Form


  @PS-329
  Scenario: PS-329 ==> [Registration] - Verify that an existing EMT user (sent an EMT before) can edit and enter a new "email address" while registering for Auto Deposit
    When Select email on Autodeposit Registration Form
    And Edit email to "secondemail@quantum.com" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify email "secondemail@quantum.com" on Autodeposit Registration Form


  @PS-1244
  Scenario: PS-1244 ==> [Registration] - Verify that an editing an email and not saving it does not display the unsaved email in AD Registration screen
    When Select email on Autodeposit Registration Form
    And Edit email to "thridemail@quantum.com" on Edit Email Screen
    And Cancel email editing and navigate back to Autodeposit Registration Form
    Then Verify email "secondemail@quantum.com" on Autodeposit Registration Form


  @PS-1245
  Scenario: PS-1245 ==> [Registration] - Verify that clearing an email and not saving it, display's original email in AD Registration screen
    When Select email on Autodeposit Registration Form
    And Clear email on Autodeposit Registration Form
    And Cancel email editing and navigate back to Autodeposit Registration Form
    Then Verify email "secondemail@quantum.com" on Autodeposit Registration Form


  @PS-1246
  Scenario: PS-1246 ==> [Registration] - Verify that saving an empty email shows an inline error and AD Registration form shows the original email.
    When Select email on Autodeposit Registration Form
    And Clear email on Autodeposit Registration Form
    And Select 'Done' on Edit Email Form
    Then Verify empty email error on email editing of Autodeposit Registration Form
    And Cancel email editing and navigate back to Autodeposit Registration Form
    Then Verify email "secondemail@quantum.com" on Autodeposit Registration Form


  @PS-1247
  Scenario: PS-1247 ==> [Registration] - Verify that entering an invalid email format and not saving it does not display's original email in AD Registration screen
    When Select email on Autodeposit Registration Form
    And Clear email on Autodeposit Registration Form
    And Edit email to "invalidformat" on Edit Email Screen
    And Cancel email editing and navigate back to Autodeposit Registration Form
    Then Verify email "secondemail@quantum.com" on Autodeposit Registration Form


  @PS-332
  Scenario: PS-332 ==> [Registration] - Verify that the customer receives an in-line error while registering with an email address in improper format
    When Select email on Autodeposit Registration Form
    And Clear email on Autodeposit Registration Form
    And Edit email to "invalidformat" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify incorrect email error on email editing of Autodeposit Registration Form
    And Cancel email editing and navigate back to Autodeposit Registration Form
    And Verify email "secondemail@quantum.com" on Autodeposit Registration Form


  @PS-1248
  Scenario: PS-1248 ==> [Registration] - Verify that inline Error shown when email consists of a space and AD registration form shows the orginal email
    When Select email on Autodeposit Registration Form
    And Edit email to "email space@quantum.com" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify incorrect email error on email editing of Autodeposit Registration Form
    And Cancel email editing and navigate back to Autodeposit Registration Form
    And Verify email "secondemail@quantum.com" on Autodeposit Registration Form


  @PS-1249
  Scenario: PS-1249 ==> [Registration] - Verify that after invoking inline errors customer is able to save valid email and it shows up in AD registration screen
    When Select email on Autodeposit Registration Form
    And Edit email to "thirdemail@quantum.com" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify email "thirdemail@quantum.com" on Autodeposit Registration Form


  @PS-330
  Scenario: PS-330 ==> [Registration] - Verify that user is notified if the "Email id" they are trying to register with is already registered for another AD account
    When Select email on Autodeposit Registration Form
    And Edit email to "rama.reddy@bmo.com" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify registered email error on email editing of Autodeposit Registration Form
    And Cancel email editing and navigate back to Autodeposit Registration Form
    And Verify email "thirdemail@quantum.com" on Autodeposit Registration Form