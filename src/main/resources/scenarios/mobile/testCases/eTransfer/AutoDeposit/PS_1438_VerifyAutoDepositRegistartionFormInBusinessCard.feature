@AutoDeposit @Regression @PS-1438
Feature: PS-1438 - [Regression]Verify AD Registration Form in Business Card

  Scenario: PS-1438 ==> [Registration] - Verify AD Registration Form in Business Card
    Given I launch application by name "BMO"
    When Login with card type "DMC Small Business" with "No AD" and select Manage Auto Deposit
    And Select 'Register Now' button and Navigate to Autodeposit Registration form
    Then Verify Autodeposit Registration form
    Then Verify Email is Pre-Populated in Registration form

    When Select X to Close Autodeposit Registration Form
    And Select 'Yes Exit' and verify Customer in Manage Auto Deposit list
    And Select 'Register Now' button and Navigate to Autodeposit Registration form
    Then Verify Email is Pre-Populated in Registration form

