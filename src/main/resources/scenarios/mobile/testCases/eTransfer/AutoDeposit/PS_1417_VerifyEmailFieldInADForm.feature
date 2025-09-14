@AutoDeposit @Regression @PS-1417
Feature: PS-1417 - [Regression] Verify Email field for Auto Deposit registration form

  Scenario: PS-1417 ==> [Regression] Verify Email field for Auto Deposit registration form
    Given I launch application by name "BMO"
    And Login with card type "DMC Retail" with "At least 1 AD" and select Manage Auto Deposit
    And Select Plus button and Navigate to Autodeposit Registration form
    When Select email on Autodeposit Registration Form
    And Edit email to "firstemail@quantum.com" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify email "firstemail@quantum.com" on Autodeposit Registration Form

    When Select email on Autodeposit Registration Form
    And Edit email to "secondemail@quantum.com" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify email "secondemail@quantum.com" on Autodeposit Registration Form

    When Select email on Autodeposit Registration Form
    And Edit email to "thridemail@quantum.com" on Edit Email Screen
    And Cancel email editing and navigate back to Autodeposit Registration Form
    Then Verify email "secondemail@quantum.com" on Autodeposit Registration Form

    When Select email on Autodeposit Registration Form
    And Clear email on Autodeposit Registration Form
    And Cancel email editing and navigate back to Autodeposit Registration Form
    Then Verify email "secondemail@quantum.com" on Autodeposit Registration Form

    When Select email on Autodeposit Registration Form
    And Clear email on Autodeposit Registration Form
    And Select 'Done' on Edit Email Form
    Then Verify empty email error on email editing of Autodeposit Registration Form
    And Cancel email editing and navigate back to Autodeposit Registration Form
    Then Verify email "secondemail@quantum.com" on Autodeposit Registration Form

    When Select email on Autodeposit Registration Form
    And Clear email on Autodeposit Registration Form
    And Edit email to "invalid format" on Edit Email Screen
    And Cancel email editing and navigate back to Autodeposit Registration Form
    Then Verify email "secondemail@quantum.com" on Autodeposit Registration Form

    When Select email on Autodeposit Registration Form
    And Clear email on Autodeposit Registration Form
    And Edit email to "invalid format" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify incorrect email error on email editing of Autodeposit Registration Form
    And Cancel email editing and navigate back to Autodeposit Registration Form
    And Verify email "secondemail@quantum.com" on Autodeposit Registration Form

    When Select email on Autodeposit Registration Form
    And Edit email to "email space@quantum.com" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify incorrect email error on email editing of Autodeposit Registration Form
    And Cancel email editing and navigate back to Autodeposit Registration Form
    And Verify email "secondemail@quantum.com" on Autodeposit Registration Form

    When Select email on Autodeposit Registration Form
    And Edit email to "thirdemail@quantum.com" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify email "thirdemail@quantum.com" on Autodeposit Registration Form

    When Select email on Autodeposit Registration Form
    And Edit email to "rama.reddy@bmo.com" on Edit Email Screen
    And Select 'Done' on Edit Email Form
    Then Verify registered email error on email editing of Autodeposit Registration Form
    And Cancel email editing and navigate back to Autodeposit Registration Form
    And Verify email "thirdemail@quantum.com" on Autodeposit Registration Form