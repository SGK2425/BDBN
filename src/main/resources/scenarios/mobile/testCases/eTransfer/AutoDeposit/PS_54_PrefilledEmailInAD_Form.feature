@AutoDeposit @PS-54
Feature: PS-54 - [Registration] - Prefilled Email for Existing EMT User

  @PS-1219
  Scenario: PS-1219 ==> [Registration] - Verify the 'Auto Deposit Registration' form content and layout.
    Given I launch application by name "BMO"
    When Login with card type "DMC Retail" with "No AD" and select Manage Auto Deposit
    And Select 'Register Now' button and Navigate to Autodeposit Registration form
    Then Verify Autodeposit Registration form


  @PS-333
  Scenario: PS-333 ==> [Registration] - Verify that the "Email Id" field is prefilled with valid email id for new AD user whose registered for Auto Deposit
    Then Verify Email is Pre-Populated in Registration form


  @PS-331
  Scenario: PS-331 ==> [Registration] - Verify that the "Email Id" field is prefilled with valid email id for new AD user whose registered for Auto Deposit
    When Select X to Close Autodeposit Registration Form
    And Select 'Yes Exit' and verify Customer in Manage Auto Deposit list
    And Select 'Register Now' button and Navigate to Autodeposit Registration form
    Then Verify Email is Pre-Populated in Registration form

