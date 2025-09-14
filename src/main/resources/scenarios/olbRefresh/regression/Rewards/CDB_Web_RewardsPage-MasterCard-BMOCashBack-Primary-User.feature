@Web-Regression-Rewards-Primary-User @BDBN-773 @BDBN-2309
Feature: Verify Rewards page for Master Card with BMO Cash Back

  @REW001
  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load

  @REW001
  Scenario:  Navigate and Verify Rewards Page Copy Text, Labels and Format for Master card with BMO Cash Back
    Given Navigate to Master Card Account Details page
    When Wait For Account Details Screen to Load
    Then Navigate to Rewards Tab
    And Verify the Main Title Text on Reward tab for CashBack
    And Verify Title and Sub-titles and all labels on Rewards tab for CashBack
    And Verify Amount format for BMO Cashback Balance on Rewards Page
    And Verify Amount format for BMO Cashback Earned on Rewards Page
    And Verify Amount format for BMO Cashback Redeemed on Rewards Page

  @REW001
  Scenario:  Verify Link Navigation for Master card with BMO Cash Back
    Given Verify the Navigation of Redeem Your Cash Back Rewards Button
    When Verify the Navigation of Compare Credit Card Rewards Link

  @REW001
  Scenario:  Verify Airport Experience for Master card with BMO Cash Back
    Given Verify the Header for Airport Experience when Customer has access to LoungeKey
    When Verify the Description for Airport Experience when Customer has access to LoungeKey
    Then Verify the Navigation for Registration Link for Airport Experience
    And Navigate to Account Summary page


#=================Notes======================
# 5191230000192006 Credit card needs to use to Verify Rewards page for MasterCard with BMO Cash Back as Primary user