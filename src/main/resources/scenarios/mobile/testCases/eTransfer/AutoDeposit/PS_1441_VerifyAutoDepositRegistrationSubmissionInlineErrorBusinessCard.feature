@AutoDeposit @Regression @PS-1441
Feature: PS-1441 - [Registration] - Verify Auto Deposit Registration Submission Error States for DMC Small Business

  Scenario: PS-1441 ==> [Registration] - Verify Auto Deposit Registration Submission Error States for DMC Small Business Cards
    Given I launch application by name "BMO"
    When Login with card type "DMC Small Business" with "At least 1 AD" and select Manage Auto Deposit
    And Select Plus button and Navigate to Autodeposit Registration form
    And Select X to Close Autodeposit Registration Form
    Then Select 'Yes Exit' and verify Customer in Manage Auto Deposit list

    And Select Plus button and Navigate to Autodeposit Registration form
    And Select X to Close Autodeposit Registration Form
    Then Select 'No Stay' and verify Customer in Auto Deposit Registration form

    When Select 'Register' button to Submit AD Registration form
    Then Verify Error states on AD Registration form

    When Select X to Close Autodeposit Registration Form
    And Select 'Yes Exit' and verify Customer in Manage Auto Deposit list
    And Select Plus button and Navigate to Autodeposit Registration form
    And Select 'Register' button to Submit AD Registration form
    Then Verify Empty Email Error state on AD Registration form

    When Select X to Close Autodeposit Registration Form
    And Select 'Yes Exit' and verify Customer in Manage Auto Deposit list
    And Select Plus button and Navigate to Autodeposit Registration form
    And Select 'Register' button to Submit AD Registration form
    Then Verify Account not selected Error state on AD Registration form


