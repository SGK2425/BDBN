@Web-Regression-eStatement @BDBN-10610
Feature: Check Account Statements - Post Sign In - eTerms page

  @TCES0001
Scenario: Check Account Statements - Post Sign In - eTerms page
  Given OLB Admin Api - UnSuspend card
    And Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Account Type Bank Account
    And User Click on Statements Tab From Bank Account Details Screen
  When User click on Change Statements Option
    And Verify User is on Make changes page
    And User click Change all to eStatements
  Then User click on Terms and Conditions link and validate eterms and condition page
