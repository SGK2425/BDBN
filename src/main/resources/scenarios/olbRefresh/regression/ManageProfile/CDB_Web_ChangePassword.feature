@Web-Regression-ChangePassword @BDBN-1247
Feature: BDBN - Web - Regression - Manage Profile - Change Password

  Scenario: Navigate to Change password section
    Given OLB Admin Api - UnSuspend card
      And OLB Admin Api - Get Temporary Password
      And Launch app and Verify Home Screen
      And Login with temporary Password
      And Verify create password page header
      And Create new password and continue
      And Click Continue to Online Banking on password page
      And Wait For Account Summary Screen to Load
    When User Click on Profile header link
    Then Verify Profile Sub-section on My Profile landing page
      And Navigate to Privacy and Security

  @SICP0006 @SICP0011
  Scenario: Change Password - Empty Fields
    When Click Change Password section
      And Verify User is in Change Password Screen
      And Click Update password button
    Then Verify Inline Error for empty fields

  @SICP0013 @SICP0014 @SICP0015 @SICP0016 @SICP0017
  Scenario: Change Password - Password Strong Weak
    Given Verify User is in Change Password Screen
    Then Verify Change Password Criteria

  @SICP0009 @SICP0010
  Scenario: Change Password - Unmask for 5 seconds
    Given Verify User is in Change Password Screen
    When User click on unmask password will be masked again after five seconds

  @SICP0002 @SICP0003 @SICP0012
  Scenario: Change Password - Blacklisted Password
    Given Verify User is in Change Password Screen
    When User enter a new password that fails blacklist check and is ineligible
      And Click Update password button
    Then Verify Error Message for New Blacklisted Password

  @SICP0001
  Scenario: Change Password - Happy path
    When User change password
      And Click Update password button
    Then Verify Change password Confirmation page
      And Click Got It button from Password Confirmation page

  @SICP0006 @SICP0011
  Scenario: Change Password - Invalid characters in New Password field
    When Click Change Password section
      And Verify User is in Change Password Screen
      And Enter Invalid characters in new password field
    Then Verify Invalid char inline error new password field

  @SICP0005
  Scenario: Change Password - Reuse Same Password
    Given Verify User is in Change Password Screen
    When Reuse previous password and verify error message

  @SICP0008
  Scenario: Change Password - Incorrect Current Password
    Given Verify User is in Change Password Screen
    When User enter wrong current password and verify error message

  @SICP0007
  Scenario: Change Password - Locked Out Due to Current Password
    When User enter wrong current password three times
    Then Verify full page error for Locked out due to current password blacklisted
      And OLB Admin Api - UnSuspend card

  @SICP0004
  Scenario: Change Password - Max attempts
    Given OLB Admin Api - UnSuspend card
      And OLB Admin Api - Get Temporary Password
      And Launch app and Verify Home Screen
      And Login with temporary Password
      And Verify create password page header
      And Create new password and continue
      And Click Continue to Online Banking on password page
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
      And Verify Profile Sub-section on My Profile landing page
      And Navigate to Privacy and Security
      And Click Change Password section
    When User attempted ten times to change password
    Then Navigate the customer back to the Sign-In page with the error banner max attempts