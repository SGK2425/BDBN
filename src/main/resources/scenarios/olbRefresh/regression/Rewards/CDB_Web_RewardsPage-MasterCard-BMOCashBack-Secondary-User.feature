@Web-Regression-Rewards-Secondary-User @BDBN-773 @BDBN-2309
Feature: Verify Rewards page for Master Card with BMO Cash Back

  @REW001
  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @REW001
  Scenario:  Navigate and Verify Rewards Page for Master card with BMO Cash Back using Secondary User
    Given Navigate to Master Card Account Details page
      And Wait For Account Details Screen to Load
    Then Navigate to Rewards Tab
      And Verify the Main Title Text on Reward tab for CashBack
      And Verify the Content on Rewards page with Secondary user
      And Navigate to Account Summary page

#=================Notes======================
# 5191230000253097 Credit card needs to use to Verify Rewards page for MasterCard with BMO Cash Back as Secondary user