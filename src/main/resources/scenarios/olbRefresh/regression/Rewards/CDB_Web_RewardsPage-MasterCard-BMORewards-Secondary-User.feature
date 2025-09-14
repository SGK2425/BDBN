@Web-Regression-Rewards-BMORewards-Secondary-User @BDBN-771 @BDBN-2309
Feature: Verify Rewards page for Master Card with BMO Rewards

  @REW003
  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @REW003
  Scenario:  Navigate and Verify Rewards Page for Master card with BMO Rewards using Secondary User
    Given Navigate to Master Card Account Details page
      And Wait For Account Details Screen to Load
    Then Navigate to Rewards Tab
      And Verify the Main Title Text on Reward tab for  BMO Rewards
      And Verify the Content on Rewards page with Secondary user
      And Navigate to Account Summary page

#=================Notes======================
# 5524890000075184 Credit card needs to use to Verify Rewards page for MasterCard with BMO Rewards as Secondary user