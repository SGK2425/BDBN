@AutoDeposit @Regression @PS-1442
Feature: PS-1442 - Verify Legal name is displayed  Auto Deposit Registration form for Retail Card

  @PS-1442
  Scenario: PS-1442 ==> [ENG] - Verify that the Retail customer's name is displayed on the registration form
    Given I launch application by name "BMO"
    Given Login with card type "DMC Retail" with "No AD" and select Manage Auto Deposit
    When Select 'Register Now' button and Navigate to Autodeposit Registration form
    Then Verify Legal name for Retail customer


 