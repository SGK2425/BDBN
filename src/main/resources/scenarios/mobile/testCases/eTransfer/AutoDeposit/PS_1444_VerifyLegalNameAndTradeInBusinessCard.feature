@AutoDeposit @Regression @PS-1444
Feature: PS-1444 - Verify Legal name and Trade Name is displayed  in Auto Deposit Registration form for Business Card

  @PS-1444
  Scenario: PS-1444 ==> Verify Legal name and Trade Name is displayed  in Auto Deposit Registration form for Business Card
    Given I launch application by name "BMO"
    Given Login with card type "DMC Small Business" with "No AD" and select Manage Auto Deposit
    Then Select 'Register Now' button and Navigate to Autodeposit Registration form
    Then Verify Legal and Trade name for Small Business customer