@Web-Regression-Alerts-DeleteContact
Feature: BDBN - Web - Regression - Manage Profile - MyAlerts -Delete Contact
  @Alerts007
  Scenario: Login MyProfile - Navigate to Your Information -Verify Additional Contact delete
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
      And Verify Additional Contact delete
