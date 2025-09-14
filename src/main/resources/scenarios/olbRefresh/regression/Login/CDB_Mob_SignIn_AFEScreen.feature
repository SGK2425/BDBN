@Mob-Regression-AFEScreen
Feature: AFE Opt In or Opt Out Screen After successful OTP login

  Scenario: DB Test - Remove card from database
    Given Remove card from database for AFE verification

  @AFE001
  Scenario: Verify AFE Screen - first successful login
    Given Launch app and Verify Home Screen
    When Enter Login credentials, Do not remember card and select login button
    Then User will navigate to AFE opt in or opt out screen
      And Verify AFE opt in or opt out screen static context

  @AFE002
  Scenario: Verify Quick Setup Terms
    Given Click on Quick Setup Terms link on AFE Screen
    When Navigate to quick setup terms page content
    Then Click on close button on quick setup terms page
      And User will navigate to AFE opt in or opt out screen

  @AFE003
  Scenario: Verify AFE Screen - second successful login without reinstall app
    Given Launch app and Verify Home Screen
    When Login with AFE second card
    Then Wait For Account Summary Screen to Load
      And Sign out from Application
      And Remove card from database for AFE verification
      And Enter Login credentials, Do not remember card and select login button
      And Wait For Account Summary Screen to Load

  @AFE004
  Scenario: Verify AFE Screen - second successful login with reinstall app
    Given Launch app and Verify Home Screen
    When Login with AFE second card
    Then Wait For Account Summary Screen to Load
      And Remove card from database for AFE verification
      And Mobile - Uninstall current BMO App
      And Launch app and Verify Home Screen
      And Enter Login credentials, Do not remember card and select login button
      And User will navigate to AFE opt in or opt out screen
      And Mobile - Uninstall current BMO App

  @AFE005
  Scenario: Verify AFE Screen - second successful login with same card after reinstall app
    Given Launch app and Verify Home Screen
    When Enter Login credentials, Do not remember card and select login button
    Then Wait For Account Summary Screen to Load
