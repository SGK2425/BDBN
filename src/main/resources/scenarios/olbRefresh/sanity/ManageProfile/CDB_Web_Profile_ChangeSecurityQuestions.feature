@Web-Sanity-ChangeMFAQuestions
Feature: Change Security Questions

    @CDB_SAN_ChangeMFAQuestions_0001
  @BDBN-730 @SICQ002
  Scenario: Review Security Settings - Change Security Questions
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
      And Navigate to Privacy and Security
      And Click Challenge Questions section
    When UnChange Security Questions and Verify Answers are masked
      And Change one security Question and Verify Answer
      And Change All Security Questions
    Then Verify Security Question Confirmation page appears
      And Click Got it
