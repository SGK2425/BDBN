@Web-Regression-Rewards-ClubRewards-Secondary-User @BDBN-851 @BDBN-2309
Feature: Verify Rewards page for Diners Club Card with Club Rewards

  @REW004
  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @REW004
  Scenario:  Navigate and Verify Rewards Page for Master card with BMO Rewards using Secondary User
    Given Navigate to Dinners Club Card Account Details page
      And Wait For Account Details Screen to Load
    Then Navigate to Rewards Tab
      And Verify the Main Title Text on Reward tab for Club Rewards
      And Verify the Content on Rewards page with Secondary user
      And Navigate to Account Summary page

#=================Notes======================
# 5528260001107913 Credit card needs to use to Verify Rewards page for Diners Club Card with Club Rewards as Secondary user