@Web-Sanity-SignIn @BDBN-283 @BDBN-726
Feature: Verify Sign In page - Non Sign in components and Sign In validations

  @CDB_SAN_SignIn_0001
  Scenario: Verify Non Sign In components
    Given Launch app and Verify Home Screen
    When Click on Debit card registration Link
    Then Verify Debit card registration page appears
      And Click on Credit card registration Link
      And Verify Credit card registration page appears
      And Click on Forgot Password Link
      And Verify Forgot password page appears

  @CDB_SAN_SignIn_0002
  Scenario: Lose Focus on Mandatory Fields
    Given Launch app and Verify Home Screen
    When Fill out blank card number and password
    Then Verify Error Text on card number field
      And Verify Error Text on password field

  @CDB_SAN_SignIn_0003
  Scenario: Verify Error Messages for Invalid Login
    Given Launch app and Verify Home Screen
    When Enter Invalid Login details
    Then Verify Error Message for Invalid Login
