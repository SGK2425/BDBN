@Web-Regression-OTP-Validation
Feature: OTP Validations

  Scenario: Update Contact method
    Given OLB Admin Api - UnSuspend card
    And CHS - Update Parties - EmailInfo
    And CHS - Update Party Home Phone

  @SIOTP01
  Scenario: Verify OTP Verification Screen
    Given Launch app and Verify Home Screen
    And Login with otp card and password

  @SIOTP01
  Scenario: Verify Request Code screen
    When Click Continue Button
    Then Verify Request Code Page appears

  @SIOTP02
  Scenario: Select Medium to receive OTP And Continue
    When Select Phone to receive OTP
    And Click Continue Button
    Then Verify Enter Verification Code Screen appears
    And Verify Phone is Selected and Masked
    And Click Back Button
    And Verify Request Code Page appears
    And Click Continue Button

  @SIOTP02
  Scenario: Verify Confirm Button is disabled when no OTP is entered
    When Enter Blank Verification Code
    And Click Continue Button
    Then Verify Confirm button is disabled

  @SIOTP05
  Scenario: Enter Alphabets and special characters in OTP Input field
    When Enter Verification Code with alphabets and special characters
    Then Verify Confirm button is disabled
    And Verify Verification Input do not accept alphabets and special characters

  @SIOTP05
  Scenario: Enter more than 10 chars into OTP Input field
    When Enter Verification Code with more than 10 chars
    Then Verify Verification Code Field accepts 10 chars as Max

  @SIOTP03
  Scenario: Verify Error Message when invalid OTP code is entered
    When Enter Invalid Verification Code
    And Click Continue Button
    Then Verify Error Message for Invalid OTP

  @SIOTP04
  Scenario: Send a new OTP code and Verify Message
    When Click Send a new code
    Then Verify Message for New Code

  @SIOTP06
  Scenario: Enter valid OTP and submit transaction (happy path)
    Given Verify Enter Verification Code Screen appears
    And Enter Valid Verification Code
    Then Click Continue Button
    And Click Continue button on Bind Device screen

  @SIOTP07
  Scenario: OTP Prompt once per session
    Given Wait For Account Summary Screen to Load
    When User Click on Profile header link
    Then Verify Profile Sub-section on My Profile landing page
    And Navigate to Privacy and Security
    When Click Change Password section
    And Verify User is in Change Password Screen
    And User change password from "Password1!" to "Password2!"
    And Click Update password button and do not expect OTP
    Then Verify Change password Confirmation page
    And Click Got It button from Password Confirmation page
    When Click Change Password section
    And Verify User is in Change Password Screen
    And User change password from "Password2!" to "Password3!"
    And Click Update password button and do not expect OTP
    Then Verify Change password Confirmation page
    And Click Got It button from Password Confirmation page
    When Click Change Password section
    And Verify User is in Change Password Screen
    And User change password from "Password3!" to "Password1!"
    And Click Update password button and do not expect OTP
    Then Verify Change password Confirmation page
    And Click Got It button from Password Confirmation page


  @SIOTP08
  Scenario: OTP Locked out
    Given OLB Admin Api - UnSuspend card
    And Launch app and Verify Home Screen
    And Login with otp card and password
    And Verify OTP Security Verification screen
    And Click Continue Button
    And Verify Request Code Page appears
    And Select Email to receive OTP
    And Click Continue Button
    And Verify Enter Verification Code Screen appears
    When Enter Incorrect Verification Code for 6 attempts
    Then Verify OTP Locked out Page

  @SIOTP09
  Scenario: Verify OTP Locked out Card Login Error Message
    Given Launch app and Verify Home Screen
     When Login with otp card and password
     Then Verify OTP Locked Card Error