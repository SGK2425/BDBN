@Regression-AutoDeposit
Feature: Regression - Auto Deposit Forms / Registration / Delete Registration

  Scenario: Pre-Condition - Delete all Auto Deposit Registrations
    Given CHS - EMT: Get and Save EMT Profile ID
    Then CHS - EMT: Setup: Delete all AutoDeposit Registrations

  Scenario: Verify AutoDeposit Empty State (no registrations in list, empty state)
    Given Launch app and Login with card type "DebitCard" and Navigate to INTERAC eTransfer via More Menu
      And Select "Manage Autodeposit" from eTransfer landing screen
      And Verify Empty state of Manage Autodeposit Registration screen
    Then Select 'Register Now' button and Navigate to Autodeposit Registration form

  Scenario: Verify AutoDeposit Default Registration Form
    Given Verify Autodeposit Registration form
      And Verify Email is Pre-Populated in Registration form
    When Select X to Close Autodeposit Registration Form
      And Select 'Yes Exit' and verify Customer in Manage Auto Deposit list
      And Select 'Register Now' button and Navigate to Autodeposit Registration form
    Then Verify Email is Pre-Populated in Registration form
      And Verify Legal name for Retail customer

  Scenario: Verify AutoDeposit Form Inline Empty State errors
    Given Select X to Close Autodeposit Registration Form
      And Select 'Yes Exit' and verify Customer in Manage Auto Deposit list
      And Select Plus button and Navigate to Autodeposit Registration form
    When Select 'Register' button to Submit AD Registration form
    Then Verify Account not selected Error state on AD Registration form

  Scenario: Verify Email can be edited via AutoDeposit form
    Given Select email on Autodeposit Registration Form
      And Edit email to "production@bmo.com" on Edit Email Screen
    When Select 'Done' on Edit Email Form
    Then Verify email "production@bmo.com" on Autodeposit Registration Form

  Scenario: Verify Email cannot be invalid after editing via AutoDeposit form
    Given Select email on Autodeposit Registration Form
      And Clear email on Autodeposit Registration Form
      And Edit email to "email space@quantum.com" on Edit Email Screen
    When Select 'Done' on Edit Email Form
      And Verify incorrect email error on email editing of Autodeposit Registration Form
      And Cancel email editing and navigate back to Autodeposit Registration Form
    Then Verify email "production@bmo.com" on Autodeposit Registration Form

  Scenario: Verify Email cannot be empty after editing via AutoDeposit form
    Given Select email on Autodeposit Registration Form
      And Clear email on Autodeposit Registration Form
    When Select 'Done' on Edit Email Form
    Then Verify empty email error on email editing of Autodeposit Registration Form
      And Cancel email editing and navigate back to Autodeposit Registration Form

  Scenario: Verify AutoDeposit Registration Submission
    Given Verify Autodeposit Registration form
      And Navigate to select an Account screen by Index "1"
    When Select 'Register' button to Submit AD Registration form
      And Verify Auto Deposit Registration Confirmation screen
      And Dismiss Auto Deposit Confirmation screen and Wait for Auto Deposit List

  Scenario: Delete the Pending Auto Deposit Registrations
    Given Verify Pending Auto Deposit Registration available in list
    When Delete all Auto Deposit Registrations
    Then Verify Empty state of Manage Autodeposit Registration screen