@Web-Sanity-MyAlerts
Feature: BDBN - Web - Sanity - Manage Profile - MyAlerts

    @CDB_SAN_MyAlerts_0001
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

    @CDB_SAN_MyAlerts_0002
  Scenario: Verify Alert Preference Page
    Given Verify Alerts Preference page

    @CDB_SAN_MyAlerts_0003
  Scenario: Verify Alerts preferences
    Given Verify Alerts preferences tile

    @CDB_SAN_MyAlerts_0004
  Scenario: Verify Get your alerts on the BMO app Tile
    Given Verify Get your alerts on the BMO app tile

    @CDB_SAN_MyAlerts_0005
  Scenario: Verify Mobile Number verification and confirmation modal
    Given Click on 'Verify' button for Mobile Number
    When Verify Mobile Number Verification Modal
      And Click on 'Send Verification' button on Verification Modal
    Then Verify Mobile Number One More Step Modal
      And Click on 'I've Verified' button on One More Step Modal
      And Verify snack bar alert is seen
      And Wait For Alerts Preference page to Load

    @CDB_SAN_MyAlerts_0006
  Scenario: Verify Quick Setup tile
    Given Verify quick setup tile and takeover
    When Click on Exit Button
    Then Click on Leave on Alert Exit Banner

    @CDB_SAN_MyAlerts_0007
  Scenario: Verify Advance Setting tile
    Given Verify Advance Setting tile and takeover
    When Click on Exit Button
    Then Click on Leave on Alert Exit Banner