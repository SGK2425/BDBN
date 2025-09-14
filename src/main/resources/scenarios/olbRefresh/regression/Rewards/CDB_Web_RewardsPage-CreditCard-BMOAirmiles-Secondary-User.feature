@Web-Regression-Rewards-AirMiles-Secondary-User @BDBN-441 @BDBN-2309
Feature: Verify Rewards page for Master Card with BMO AirMiles

  @REW002
  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @REW002
  Scenario:  Navigate and Verify Rewards Page for Master card with BMO Cash Back using Secondary User
    Given Navigate to Master Card Account Details page
      And Wait For Account Details Screen to Load
    When Navigate to Rewards Tab
    Then Verify the Main Title Text on Reward tab for AirMiles
    And Verify Collector Number format for BMO AirMiles Card on Rewards Page
    And Verify the Content on Rewards page with Secondary user
    And Navigate to Account Summary page

#=================Notes======================
# 5191430001736278 Credit card needs to use to Verify Rewards page for MasterCard with BMO AirMiles as Secondary user