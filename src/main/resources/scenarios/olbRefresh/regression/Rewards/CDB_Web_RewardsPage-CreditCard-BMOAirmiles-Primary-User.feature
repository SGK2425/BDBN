@Web-Regression-Rewards-AirMiles-Primary-User @BDBN-441 @BDBN-2309
Feature: Verify Rewards page for Master Card with BMO AirMiles

  @REW002
  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @REW002
  Scenario:  Navigate and Verify Rewards Page Copy Text, Labels and Values for Master card with BMO AirMiles
    Given Navigate to Master Card Account Details page
    When Wait For Account Details Screen to Load
    Then Navigate to Rewards Tab
    And Verify the Main Title Text on Reward tab for AirMiles
    And Verify Title, Sub-titles and all labels on Rewards tab for AirMiles
    And Verify Collector Number format for BMO AirMiles Card on Rewards Page

  @REW002
  Scenario:  Verify Link Navigation for Master card with BMO AirMiles
    Given Verify the Navigation of Spend Your Miles Rewards Button
    When Verify the Navigation of Compare Credit Card Rewards Link

  @REW002
  Scenario:  Verify Airport Experience for Master card with BMO AirMiles
    Given Verify the Header for Airport Experience when Customer has access to LoungeKey
    When Verify the Description for Airport Experience when Customer has access to LoungeKey
    Then Verify the Navigation for Registration Link for Airport Experience
    And Navigate to Account Summary page

#=================Notes======================
# 5191330000036029 Credit card needs to use to Verify Rewards page for MasterCard with BMO AirMiles as Primary user