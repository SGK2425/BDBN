@Mob-Regression-Biometrics
Feature: Biometrics Authorization and login with Face ID and Fingerprints

  Scenario: Pre-Condition: Turn On Passcode for Biometrics Authorization
    Given Open Settings and TurnOn passcode

  @Web-Regression-Biometrics @Mob-Regression-Biometrics-Smallbusiness @BIOM001
  Scenario: Navigate Privacy & Security Settings page and verify Biometrics Card
    Given Launch app and Verify Home Screen
    When Login with Remember card without Nickname
      And User Click on Profile header link
      And Click on Profile and Settings
    Then Navigate to Privacy and Security
      And Verify Biometrics card

  @BIOM002
  Scenario: Verify Biometrics Settings Static Screen and Turn-On Biometrics Switch
    Given Click on Biometrics Card
    When Verify static text on Biometrics Settings Screen
    Then Click on Biometrics Switch Button to Turn-On

  @BIOM003
  Scenario: Verify Cancel Biometrics Screen Flow
    Given Verify static content on Biometrics Terms & Conditions screen
    When Click on Cancel Button
    Then Verify static text on Biometrics Settings Screen

  @BIOM005
  Scenario: Verify Turn-On Biometrics Screen Flow
    Given Click on Biometrics Switch Button to Turn-On
    When Click on I Agree Button on Biometrics Screen
    Then Verify static text on Biometrics Settings Screen
      And Verify Biometrics Switch is turned on

  @BIOM006
  Scenario: Verify Turn-Off Biometrics Screen Flow
    Given Verify static text on Biometrics Settings Screen
    When Click on Biometrics Switch Button to Turn-Off
      And Switch to Native Context
      And Verify native pop up for Turn-Off Biometrics Flow
      And Click on No Keep it ON Button on native pop up screen
      And Switch to Web Context
      And Verify static text on Biometrics Settings Screen
      And Click on Biometrics Switch Button to Turn-Off
      And Switch to Native Context
      And Click on Yes Turn Off button on confirmation pop-up screen
      And Switch to Web Context
    Then Verify Biometrics Switch is turned off

  @BIOM007
  Scenario: Turn Biometrics On/Off with new Card after Enrollment
    Given Click on Biometrics Switch Button to Turn-On
    When Click on I Agree Button on Biometrics Screen
      And Sign out from Application
      And Login with Biometrics Second Card
      And User Click on Profile header link
      And Click on Profile and Settings
      And Navigate to Privacy and Security
      And Click on Biometrics Card
    Then Verify static text on Biometrics Settings Screen for different card
      And Click on Log Out Button
      And Verify static text on log out pop up screen
      And Click on No Stay here button on log out pop up screen
      And Verify static text on Biometrics Settings Screen for different card
      And Click on Log Out Button
      And Click on Yes Sign Out button on log out pop up screen

  @BIOM008
  Scenario: Sign in with Biometrics Basic
    Given Select original remembered card from dropdown
      And Click on Biometrics button from sign in page
      And Switch to Native Context
      And Verify native prompt for Biometrics
      And Click on Ok Button on native prompt
    When Inject Biometrics - Success
    Then Switch to Web Context
      And Wait For Account Summary Screen to Load
      And Sign out from Application

  @BIOM011
  Scenario: Sign in with Biometrics after password change
    Given Select original remembered card from dropdown
    When BOS - Sign In : Verify Credential and Authenticate
      And BOS - Manage Profile : Change Password One Time And Save New Password to Data Object
      And Click on Biometrics button from sign in page
      And Inject Biometrics - Success
    Then Verify banner error message and Biometrics button is disabled on sign in page
      And Login with remembered card
      And Wait For Account Summary Screen to Load
      And Sign out from Application

  Scenario: Clean-up: In Case Change Password BOS API unsuccessful
    And BOS - Reset Debit card Password to default

  @BIOM014
  Scenario: Verify first time setup flow for Biometrics
    Given Launch app and Verify Home Screen
    When Enter Login credentials, Remember without Nickname and select Login button
    Then Verify static text for first time biometrics setup flow

  @BIOM015
  Scenario: Verify Skip Flow for Biometrics Setup
    Given Verify static text for first time biometrics setup flow
    When Click on Maybe Later
    Then Wait For Account Summary Screen to Load
      And Sign out from Application

  @BIOM021
  Scenario: Verify First time biometric setup flow not triggered after may be later button is clicked for a card
    Given Login with remembered card
    When Verify static text for first time biometrics setup flow
    Then Sign out from Application

  @BIOM016
  Scenario: Verify Successful Flow for First time Biometrics Setup
    Given Launch app and Verify Home Screen
    When Enter Login credentials, Remember without Nickname and select Login button
    Then Click on Yes Please Button
      And Click on I Agree Button on Biometrics Screen
      And User Click on Profile header link
      And Click on Profile and Settings
      And Navigate to Privacy and Security
      And Click on Biometrics Card
      And Verify Biometrics Switch is turned on
      And Sign out from Application

  @BIOM022
  Scenario: Verify First time Biometrics setup flow triggered when user clicks forget card and inputs the same card again
    Given Forget the card
    When Enter Login credentials, Remember without Nickname and select Login button
    Then Verify static text for first time biometrics setup flow
      And Click on Yes Please Button
      And Click on I Agree Button on Biometrics Screen
      And Sign out from Application

  @BIOM023
  Scenario: Verify First time biometric setup flow not triggered for another remembered card
    Given Login with Biometrics Second Card
    When Verify static text for first time biometrics setup flow
    Then Sign out from Application

  @BIOM024
  Scenario: Verify Dont Allow flow for biometrics disabling
    Given Select original remembered card from dropdown
    When Click on Biometrics button from sign in page
    Then Switch to Native Context
      And Click on Dont Allow Button for Biometrics native prompt
      And Switch to Web Context

  @BIOM025
  Scenario: Verify biometrics is disabled when user doesn't provide permission while sign in using biometrics
    Given Login with remembered card
      And Wait For Account Summary Screen to Load
    When User Click on Profile header link
      And Click on Profile and Settings
      And Navigate to Privacy and Security
      And Click on Biometrics Card
    Then Verify static text on Biometrics Settings Screen after Dont Allow button is clicked for sign in using biometrics

  @BIOM026
  Scenario: Verify  First time Biometrics setup flow is not triggered when User did not click Remember Card on Sign in
    Given Launch app and Verify Home Screen
    When Enter Login credentials, Do not remember card and select login button
    Then Verify static text for first time biometrics setup flow
      And Sign out from Application

  @BIOM027
  Scenario: Verify Electronic Banking Service Agreement Terms Page
    Given Enter Login credentials, Remember without Nickname and select Login button
    When Click on Yes Please Button
    Then Click on Electronic Banking Services Agreement on Biometrics Terms and Conditions page
      And Switch to Native Context
      And Verify static text on Electronic Banking Services Agreement page

  @BIOM028
  Scenario: Verify Electronic Banking Service Agreement Leave and Stay Flow
    Given Click on Close Button on Electronic Banking Services Agreement page
    When Verify native pop up for Leave and Stay Electronic Banking Services Agreement page
    Then Click on No Stay button on notification popup for Electronic Banking Services Agreement page
      And Click on Close Button on Electronic Banking Services Agreement page
      And Click on Yes Leave button on notification popup for Electronic Banking Services Agreement page
      And Switch to Web Context
      And Verify static content on Biometrics Terms & Conditions screen
      And Click on I Agree Button on Biometrics Screen
      And Sign out from Application

  @BIOM019
  Scenario: Sign in with Biometrics after biometrics enabled
    Given Click on Biometrics button from sign in page
      And Switch to Native Context
      And Verify native prompt for Biometrics
    When Click on Ok Button on native prompt
      And Switch to Web Context
    Then Inject Biometrics - Success
      And Wait For Account Summary Screen to Load
      And Sign out from Application

  @BIOM012
  Scenario: Verify Sign In Error Banner after Kill Switch to disable Biometrics via OLB Admin
    Given OLB Admin Api - Disable Biometrics
    When Click on Biometrics button from sign in page
    Then Inject Biometrics - Success
    And Verify Face ID banner error message when card disabled via Kill Switch

  @BIOM013
  Scenario: Verify Accept Terms and Conditions Full Page Error after Kill Switch to disable Biometrics via OLB Admin
    Given Login with remembered card
    When Navigate to Biometrics Settings
      And Click on Biometrics Switch Button to Turn-On
      And Verify static content on Biometrics Terms & Conditions screen
      And Click on I Agree Button on Biometrics Screen
    Then Verify Accept Terms and Conditions Full Page Error after Kill Switch
      And Click Back to Accounts link
      And Wait For Account Summary Screen to Load
      And Sign out from Application

  Scenario: Clean-Up: Enable Biometrics
    Given OLB Admin Api - Enable Biometrics

  Scenario: Navigate Privacy & Security Settings page and Turn-On Biometrics Switch
    Given Login with remembered card
    And Wait For Account Summary Screen to Load
    When Navigate to Biometrics Settings
      And Make Biometrics Switch "ON"
      And Sign out from Application

  @BIOM020
  Scenario: Disable Face ID permission for BMO App and verify sign in using Biometrics
    Given Disable BMO App to use Face ID
    When I launch application that is already installed on device by name "BMO"
    Then Verify banner error message on sign in page after disabling face id

  Scenario: Clean-Up: Disable Device Passcode
    Given Open Settings and TurnOff passcode