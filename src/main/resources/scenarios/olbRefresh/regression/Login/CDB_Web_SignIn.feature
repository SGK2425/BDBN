@Web-Regression-SignIn
Feature: Verify Sign In page - Non Sign in components and Sign In validations

  @BDBN-726 @SI0002
  Scenario: Lose Focus on Mandatory Fields
    Given Launch app and Verify Home Screen
    Then Login - Verify eye icon on the password tab
    And OLB Admin Api - UnSuspend card
    When Fill out blank card number and password
    Then Verify Error Text on card number field
      And Verify Error Text on password field

  @BDBN-726 @SI0003
  Scenario: Sign in Card Number and password more than 16 chars
    When Enter card number more than 16 chars
    Then Verify card number max char count
      And Enter Login password more than 32 chars
      And Verify Login password max char count
      And Enter Login password with French chars
      And Verify French chars are allowed in Login Password field

  @BDBN-726 @SI0004
  Scenario: Login with Invalid credentials
    When Click SignIn button
    Then Verify Error Message for Invalid Login

  @BDBN-726 @SI0005
  Scenario: Suspend card with incorrect password attempts
    When Enter Login password with French chars
      And Click SignIn button
      And Enter Login password with French chars
      And Click SignIn button
    Then Verify Error Message for Account Locked

  @BDBN-283 @SI0001
  Scenario: Verify Non Sign In components
    Given Launch app and Verify Home Screen
    When Click on Debit card registration Link
    And Navigate to Debit card registration step one
    Then Verify Debit card registration step one page context
    When Click on Continue button - Debit Card Registration
    Then Verify Debit card registration step two page context
    When Click on Cancel Button - Debit Card Registration
    Then User go back to the sign in page
    When Click on Credit card registration Link
    Then Verify Credit card registration page appears
    When Click on Forgot Password Link
    And Verify Forgot password page appears
    Then Verify Your Security Message

    @BDBN-290
    Scenario: Verify error banner for 4 password attempts
      Given OLB Admin Api - UnSuspend card
      When Launch app and Verify Home Screen
      Then Verify Error Message for wrong password login