@AutoDeposit @PS-65
Feature: PS-65 - [Registration] - Display Legal Name on Registration Form

  @PS-204
  Scenario: PS-204 ==> [Registration] - Verify that a Retail user can view their legal name on the Auto Deposit Registration Form
    Given I launch application by name "BMO"
    When Login with card type "DMC Retail" with "No AD" and select Manage Auto Deposit
    And Select Plus button and Navigate to Autodeposit Registration form
    Then Verify Legal name for Retail customer