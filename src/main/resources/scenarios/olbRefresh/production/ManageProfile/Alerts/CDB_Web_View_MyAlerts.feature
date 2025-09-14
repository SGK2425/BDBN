@Web-Prod-MyAlerts
Feature: BDBN - Web - Prod - Manage Profile - MyAlerts

  Scenario: Login MyProfile - Navigate to Your Information
    Given BOS - Sign In : Verify Credential and Authenticate
      And Launch app and Verify Home Screen
      And BOS - Alerts : Get Alerts Profile
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Profile header link
    Then Verify Title of My Profile page
      And Navigate to Alerts Preferences page
      And Wait For Alerts Preference page to Load

  Scenario: Verify Alert Preference Page
    Given Verify Alerts Preference page

  Scenario: Verify Alerts preferences
    Given Verify Alerts preferences tile

  Scenario: Verify Get your alerts on the BMO app Tile
    Given Verify Get your alerts on the BMO app tile

  Scenario: Verify Quick Setup tile
    Given Verify quick setup tile and takeover

  Scenario: Exit Quick Setup TakeOver
    Given Click on Exit Button
    When Click on Leave on Alert Exit Banner
    Then Wait For Alerts Preference page to Load

  Scenario: Verify Advance Setting tile
    Given Verify Advance Setting tile and takeover

  Scenario: Exit Advance Setting TakeOver
    Given Click on Exit Button
    When Click on Leave on Alert Exit Banner
    Then Wait For Alerts Preference page to Load