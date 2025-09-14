@Web-Sanity-TempPassword @BDBN-287 @BDBN-1954
Feature: Sign in with temporary password

    @CDB_SAN_TempPassword_0001
  Scenario: Error Handling on Temporary password
    Given OLB Admin Api - Get Temporary Password
      And Launch app and Verify Home Screen
    When Login with temporary Password
    Then Verify create password page header
      And Enter Blank Password
      And Verify Error message for Blank Password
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

    @CDB_SAN_TempPassword_0002
  Scenario: Sign in with Temporary Password and create new password
    Given OLB Admin Api - Get Temporary Password
      And Launch app and Verify Home Screen
    When Login with temporary Password
    Then Verify create password page header
      And Enter valid password
      And Click Update Password
      And Click Continue to Online Banking on password page
      And Wait For Account Summary Screen to Load
