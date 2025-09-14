@AutoDeposit @PS-643
Feature: PS-643 - Verify Legal and Trade name shown in Auto Deposit Registration form

  @PS-762
  Scenario: PS-762 ==> [ENG] - Verify that the Retail customer's name is displayed on the registration form
    Given I launch application by name "BMO"
    Given Login with card type "DMC Retail" with "No AD" and select Manage Auto Deposit
    When Select 'Register Now' button and Navigate to Autodeposit Registration form
    Then Verify Legal name for Retail customer


  @PS-764
  Scenario: PS-764 ==> Verify that the Small Business customer's name is displayed on the registration form
    Given I launch application by name "BMO"
    Given Login with card type "DMC Small Business" with "No AD" and select Manage Auto Deposit
    Then Select 'Register Now' button and Navigate to Autodeposit Registration form
    Then Verify Legal and Trade name for Small Business customer