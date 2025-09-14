@Prod-Mobile-EMT-AutoDeposit
Feature: Production - Verify Auto Deposit Registration and Deletion

  Scenario: Verify INTERAC Menu - Request MoneyVerify AutoDeposit Empty State (no registrations in list, empty state)
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Navigate and select INTERAC e-Transfer via More menu
    Then Select "Manage Autodeposit" from eTransfer landing screen

  Scenario: Verify AutoDeposit Empty State (no registrations in list, empty state)
    Given Verify Empty state of Manage Autodeposit Registration screen
    When Select 'Register Now' button and Navigate to Autodeposit Registration form
    Then Verify Autodeposit Registration form

  Scenario: Verify AutoDeposit Default Registration Form and Inline Errors
    Given Verify Legal name for Retail customer
      And Verify Email is Pre-Populated in Registration form
    When Select 'Register' button to Submit AD Registration form
    Then Verify Account not selected Error state on AD Registration form

  Scenario: Verify Email can be edited via AutoDeposit form
    Given Select email on Autodeposit Registration Form
      And Edit email to "production@bmo.com" on Edit Email Screen
    When Select 'Done' on Edit Email Form
    Then Verify email "production@bmo.com" on Autodeposit Registration Form

  Scenario: Verify AutoDeposit Registration Submission
    Given Navigate to select an Account screen by Index "1"
    When Select 'Register' button to Submit AD Registration form
    Then Verify Auto Deposit Registration Confirmation screen
      And Dismiss Auto Deposit Confirmation screen and Wait for Auto Deposit List

  Scenario: Delete the Pending Auto Deposit Registrations
    Given Verify Pending Auto Deposit Registration available in list
    When Delete all Auto Deposit Registrations
    Then Verify Empty state of Manage Autodeposit Registration screen