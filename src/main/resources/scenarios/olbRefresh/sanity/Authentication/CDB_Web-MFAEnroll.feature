@Web-Sanity-Enrollment
Feature: Enrollment with Un-enrolled and Unlocked cards

  @BDBN-733 @BDBN-989 @SI0010 @CDB_SAN_Enrollment_0001
  Scenario: Validations on MFA Enrollment questions
    Given RSA Api - Set the card status to UnEnrolled
      And Launch app and Verify Home Screen
    When Login with otp card and password
    And Authenticate with OTP
    And Bind the device and Continue
    Then Verify MFA Questions page appears
      And Click Continue
      And Verify Error Message for Question Not Set
      And Verify Error Message for Answer Not Set
      And Select Duplicate Questions
      And Verify Error Message for Duplicate Questions
      And Enter special character in Answer field
      And Verify Error Message for Invalid character
      And Enter one character in Answer field
      And Verify Error Message for Character length

  @BDBN-733 @BDBN-989 @BDBN-1012 @BDBN-1040 @SI0011 @CDB_SAN_Enrollment_0002
  Scenario: Enroll un-enrolled card
    Given RSA Api - Set the card status to UnEnrolled
    And Launch app and Verify Home Screen
    When Login with otp card and password
    And Authenticate with OTP
    And Bind the device and Continue
    And Answer MFA Questions and trust the device
    And Verify MFA Review page appears
    And Click Confirm
    Then Verify MFA Confirmation page appears
    And Click Continue to Online Banking
    And Wait For Account Summary Screen to Load


  @BDBN-733 @BDBN-989 @BDBN-1012 @BDBN-1040 @SI0012 @CDB_SAN_Enrollment_0003
  Scenario: Enroll Unlocked card
    Given RSA Api - Set the card status to Deleted and Unlocked
    And Launch app and Verify Home Screen
    When Login with otp card and password
    And Authenticate with OTP
    And Bind the device and Continue
    And Answer MFA Questions and trust the device
    And Verify MFA Review page appears
    And Click Confirm
    Then Verify MFA Confirmation page appears
    And Click Continue to Online Banking
    And Wait For Account Summary Screen to Load
