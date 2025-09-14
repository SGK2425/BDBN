@Web-Regression-TempPassword
Feature: Sign in with temporary password

  Scenario: Reset card password
    Given BOS - Reset Debit card Password to default

  @BDBN-287 @BDBN-1954 @SITP001
  Scenario: Alternate paths - Temporary Password
    Given OLB Admin Api - Get Temporary Password
    And Launch app and Verify Home Screen
    And Login with temporary Password
    And Verify create password page header
    When Enter Blank Password
    Then Verify Error message for Blank Password
    And Enter Blacklisted Password
    And Verify Error Message for Blacklisted Password
    And Enter Password that results in back end validation check failure
    And Verify Error Message for Backend Validation check
    And Enter French Character in Password
    And Verify Error Message for Invalid character in password
    And Enter valid password
    And Unmask the password field
    And Verify Password field is masked after 5 secs
    And Enter password less than 8 chars
    And Verify create password page header
    And Enter password more than 32 chars
    And Verify password field cannot have more than 32 chars

  @BDBN-287 @SITP002
  Scenario: Create New Password - Happy path
    When Enter valid password and continue
    Then Click Continue to Online Banking on password page

  @BDBN-287 @SITP004
  Scenario: Create Password using previously used password
    Given OLB Admin Api - Get Temporary Password
    And Launch app and Verify Home Screen
    When Login with temporary Password
    Then Verify create password page header
    And Create previously used password and continue
    And Verify Error Message for Previously used password

  @BDBN-287 @SITP005
  Scenario: Temporary Password Max Attempts
    When Enter invalid password Max Attempts
    Then Verify Error Message for Max Attempts on Login screen

  @BDBN-139 @BDBN-287 @SI0022
  Scenario: Remember card Sign in with temp password
    Given OLB Admin Api - Get Temporary Password
    And Launch app and Verify Home Screen
    When Remember card and Login with Temp Password
    Then Verify create password page header
    And Create new password and continue
    And Click Continue to Online Banking on password page
    And Sign out from Application
    And Verify Card is Remembered without Nickname
    And Forget the card