@Web-Regression-MyAlerts @BDBN-2791 @BDBN-2599 @BDBN-2592 @BDBN-2508 @BDBN-10517 @BDBN-2811 @BDBN-9752
Feature: BDBN - Web - Regression - Manage Profile - MyAlerts

  Scenario: Login MyProfile - Navigate to Your Information
     Given CHS - Update Parties - PhoneInfo
      And BOS - Sign In : Verify Credential and Authenticate
      And Launch app and Verify Home Screen
      And BOS - Alerts : Get Alerts Profile
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
    Then Verify Title of My Profile page
      And Navigate to Alerts Preferences page
      And Wait For Alerts Preference page to Load

  @Alerts001
  Scenario: Verify Alert Preference Page
    Given Verify Alerts Preference page

  @Alerts002
  Scenario: Verify Alerts preferences
    Given Verify Alerts preferences tile

  @Alerts003
  Scenario: Verify Get your alerts on the BMO app Tile
    Given Verify Get your alerts on the BMO app tile

  @MobileVerify001
  Scenario: Verify Mobile Number verification and confirmation modal
    Given Click on 'Verify' button for Mobile Number
    When Verify Mobile Number Verification Modal
      And Click on 'Send Verification' button on Verification Modal
    Then Verify Mobile Number One More Step Modal
      And Click on 'I've Verified' button on One More Step Modal
      And Verify snack bar alert is seen
      And Wait For Alerts Preference page to Load

  Scenario: Enable Email Alerts - if Disabled
    Then Enable Email Alerts

  @Alerts004
  Scenario: Verify Quick Setup tile
    Given Verify quick setup tile and takeover
#
  Scenario: Exit Quick Setup TakeOver
    Given Click on Exit Button
    When Click on Leave on Alert Exit Banner
    Then Wait For Alerts Preference page to Load

  @Alerts005
  Scenario: Verify Advance Setting tile
    Given Verify Advance Setting tile and takeover

  Scenario: Exit Advance Setting TakeOver
    Given Click on Exit Button
    When Click on Leave on Alert Exit Banner
    Then Wait For Alerts Preference page to Load

  @Alerts006
  Scenario: Disable Email Alerts
    Given Enable/Disable Email Alerts
    When BOS - Alerts : Get Alerts Profile
    Then Verify Alerts preferences tile

  Scenario: Enable Email Alerts at end
    Then Enable Email Alerts



