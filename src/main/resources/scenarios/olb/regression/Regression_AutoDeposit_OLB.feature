@Regression-AutoDeposit-OLB
Feature: Regression - Auto Deposit Forms / Registration / Delete Registration

  Scenario: Pre-Condition - Delete all Auto Deposit Registrations
    Given CHS - Setup: Delete all AutoDeposit Registrations

  Scenario: Verify AutoDeposit Empty State (no registrations in list, empty state)
    Given Launch app and Login with card type "DebitCard" and Navigate to INTERAC eTransfer via More Menu
      And Select "Manage Autodeposit" from eTransfer landing screen
      And Verify Empty state of Manage Autodeposit Registration screen

  Scenario: Verify AutoDeposit Default Registration Form
    Given Verify Autodeposit Registration form
      And Verify Email is Pre-Populated in Registration form
      And Verify Legal name for Retail customer

  Scenario: Verify AutoDeposit Form Inline Empty State errors
    Given Select 'Register' button to Submit AD Registration form
    Then Verify Account not selected Error state on AD Registration form

  Scenario: Verify Email can be edited via AutoDeposit form
    Given Edit email to "production@bmo.com" on Edit Email Screen
    Then Verify email "production@bmo.com" on Autodeposit Registration Form

  Scenario: Verify Email cannot be invalid after editing via AutoDeposit form
    Given Edit email to "email space@quantum.com" on Edit Email Screen
    When Select 'Register' button to Submit AD Registration form
      And Verify incorrect email error on email editing of Autodeposit Registration Form
    Then Edit email to "production@bmo.com" on Edit Email Screen

  Scenario: Verify Email cannot be empty after editing via AutoDeposit form
    Given Clear email on Autodeposit Registration Form
      And Select 'Register' button to Submit AD Registration form
      And Verify empty email error on email editing of Autodeposit Registration Form
     Then Edit email to "production@bmo.com" on Edit Email Screen

  Scenario: Verify AutoDeposit Registration Submission
    Given Verify Autodeposit Registration form
      And Navigate to select an Account screen by Index "1"
    When Select 'Register' button to Submit AD Registration form
      Then Verify Auto Deposit Registration Confirmation screen

  Scenario: Delete the Pending Auto Deposit Registrations
    Given Verify Pending Auto Deposit Registration available in list
    When Delete all Auto Deposit Registrations
    Then Verify Empty state of Manage Autodeposit Registration screen