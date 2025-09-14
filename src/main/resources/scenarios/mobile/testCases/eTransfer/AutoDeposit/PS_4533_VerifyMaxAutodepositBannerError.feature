@AutoDeposit @PS-4533
Feature: PS-4533 - Auto Deposit Max Registrations Banner Error

  Scenario: Pre-Condition - Delete all Auto Deposit Registrations and add 5 Auto Deposits
    Given API - Setup: Delete all AutoDeposit Registrations
    Then API - Add "5" Auto Deposit Registration

  Scenario: Verify AutoDeposit Max Registrations Error
    Given Launch app and Login with card type "DebitCard" and Navigate to INTERAC eTransfer via More Menu
    When Select "Manage Autodeposit" from eTransfer landing screen
    Then Verify Max Autodeposit Registrations Error
