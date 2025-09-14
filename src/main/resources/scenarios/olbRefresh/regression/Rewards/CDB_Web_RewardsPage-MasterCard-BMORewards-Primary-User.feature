@Web-Regression-Rewards-BMORewards-Primary-User @BDBN-771 @BDBN-2309
Feature: Verify Rewards page for Master Card with BMO Rewards

  @REW003
  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @REW003
  Scenario:  Navigate and Verify Rewards Page for Master card with BMO Rewards
    Given Navigate to Master Card Account Details page
      And Wait For Account Details Screen to Load
    Then Navigate to Rewards Tab
      And Verify the Main Title Text on Reward tab for  BMO Rewards
      And Verify Title, Sub-titles and all labels on Rewards tab for  BMO Rewards
      And Verify Collector Number format for BMO Rewards Card on Rewards Page
      And Verify Rewards Points format for BMO Rewards Card on Rewards Page
      And Verify the Navigation of Spend Your Rewards Points Rewards Button
      And Verify the Navigation of Compare Credit Card Rewards Link
      And Verify the Header for Airport Experience when Customer has access to LoungeKey
      And Verify the Description for Airport Experience when Customer has access to LoungeKey
      And Verify the Navigation for Registration Link for Airport Experience
      And Navigate to Account Summary page

#=================Notes======================
# 5191230000259037 Credit card needs to use to Verify Rewards page for MasterCard with BMO Rewards as Primary user