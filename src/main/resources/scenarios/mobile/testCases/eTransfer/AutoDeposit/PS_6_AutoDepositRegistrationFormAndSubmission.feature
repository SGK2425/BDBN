@AutoDeposit @PS-6
Feature: PS-6 - [Registration] - Auto Deposit Registration Submission

  @PS-251
  Scenario: PS-251 ==> [Registration] - Verify that selecting the "X" button on the "Register for Auto Deposit" page, the user receives the confirmation message "Yes or No to leave the Auto Deposit Registration" page
    Given I launch application by name "BMO"
    When Login with card type "DMC Retail" with "At least 1 AD" and select Manage Auto Deposit
    And Select Plus button and Navigate to Autodeposit Registration form
    And Select X to Close Autodeposit Registration Form
    Then Select 'Yes Exit' and verify Customer in Manage Auto Deposit list


  @PS-252
  Scenario: PS-252 ==> [Registration] - Verify that selecting the "X" button on the "Register for AD" page, the user receives the confirmation message "Yes or No to leave the AD Registration" page. The Customer stays in "Auto Deposit Registration Form" after selecting "No"
    And Select Plus button and Navigate to Autodeposit Registration form
    And Select X to Close Autodeposit Registration Form
    Then Select 'No Stay' and verify Customer in Auto Deposit Registration form


  @PS-1221
  Scenario: PS-1221 ==> [Registration] - Verify Error States in Auto Deposit Registration form for email and accounts
    When Select 'Register' button to Submit AD Registration form
    Then Verify Error states on AD Registration form


  @PS-249
  Scenario: PS-249 ==> [Registration] - Verify that the user receives an error when clicking on the "Register" button & leaving the email field empty on the "Register Auto Deposit" page
    When Select X to Close Autodeposit Registration Form
    And Select 'Yes Exit' and verify Customer in Manage Auto Deposit list
    And Select Plus button and Navigate to Autodeposit Registration form
    And Select 'Register' button to Submit AD Registration form
    Then Verify Empty Email Error state on AD Registration form


  @PS-1220
  Scenario: PS-1220 ==> [Registration] - Verify that the user receives an error when clicking on the "Register" button & leaving the "deposit to account" field empty on the "Register Auto Deposit" page
    When Select X to Close Autodeposit Registration Form
    And Select 'Yes Exit' and verify Customer in Manage Auto Deposit list
    And Select Plus button and Navigate to Autodeposit Registration form
    And Select 'Register' button to Submit AD Registration form
    Then Verify Account not selected Error state on AD Registration form


