@Web-Regression-Rewards-ClubRewards-Primary-User @BDBN-2309
Feature: Verify Rewards page for Diners Club Card with Club Rewards

  @REW004
  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @REW004
  Scenario:  Navigate and Verify Rewards Page Copy Text, Labels and Values for Diners Club card with Club Rewards
    Given Navigate to Dinners Club Card Account Details page
      And Wait For Account Details Screen to Load
    When Navigate to Rewards Tab
    Then Verify the Main Title Text on Reward tab for Club Rewards
    And Verify Title, Sub-titles and all labels on Rewards tab for Club Rewards
    And Verify Club Rewards Points Balance format for Club Rewards Card on Rewards Page
    And Verify Club Rewards Points Earned format for Club Rewards Card on Rewards Page

  @REW004
  Scenario:  Verify Link Navigation for Diners Club card with Club Rewards
    Given Verify the Navigation of Spend Your Club Rewards Button
    When Verify the Navigation of Compare Diners Club Card Link
    Then Navigate to Account Summary page

#=================Notes======================
# 5528260001108325 Credit card needs to use to Verify Rewards page for Diners Club with Club Rewards as Primary user