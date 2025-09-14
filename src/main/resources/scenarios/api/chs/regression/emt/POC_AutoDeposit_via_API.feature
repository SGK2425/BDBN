@Regression-CHS-EMT-AutoDeposit-API
Feature: CHS API - Auto Deposit tests via CHS

  Background: Pre Condition - Delete existing auto deposit registrations
    Given CHS - EMT: Get and Save EMT Profile ID
    Then CHS - EMT: Delete all AutoDeposit Registrations

  Scenario: Verify number of auto deposit registrations that can be added is limited to 5 
    Given CHS - EMT: Verify Max Auto Deposit Registrations that can be added is 5
    
  Scenario: Verify able to add 3 auto deposit registrations
    Given CHS - EMT: Add "3" Auto Deposit Registration
    Then CHS - EMT: Verify "3" Auto Deposit Registrations are available

  Scenario: Via CHS API, delete all auto deposit registrations
    Given CHS - EMT: Delete all AutoDeposit Registrations