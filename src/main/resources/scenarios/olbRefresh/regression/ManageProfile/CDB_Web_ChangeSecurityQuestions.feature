@Web-Regression-ChangeMFAQuestions
Feature: Change Security Questions

  Background: Launch Application
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then User Click on Profile header link
      And Verify Profile Sub-section on My Profile landing page
      And Navigate to Privacy and Security
      And Click Challenge Questions section

  @BDBN-730 @SICQ001
  Scenario: Validations on Change Security Questions
    When Click Change Security Questions
    Then Verify Change Security Questions page appears
      And Enter special character in Answer field
      And Verify Error Message for Invalid character
      And Enter one character in Answer field
      And Verify Error Message for Character length
      And Select Duplicate Security Questions
      And Verify Error Message for Duplicate Questions
      And Click Exit

  @BDBN-730 @SICQ002
  Scenario: Review Security Settings - Change Security Questions
    When UnChange Security Questions and Verify Answers are masked
      And Change one security Question and Verify Answer
      And Change All Security Questions
      And Validate Transaction using OTP method
    Then Verify Security Question Confirmation page appears
      And Click Got it
