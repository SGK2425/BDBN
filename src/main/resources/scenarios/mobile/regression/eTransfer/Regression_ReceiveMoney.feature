@Regression-ReceiveMoney
Feature: Regression - Request Money Forms / Review / Deposit and Confirm

  Scenario: Navigate to Receive Money Form via Bridge link or Receive link
    Given CHS - EMT: Get and Save EMT Profile ID
    Then Send a Money Transfer via API and use token to Navigate to Receive Money Form

  Scenario: Verify Receive Money form, Enter Details and Proceed to Review
    Given Verify Receive Money form and Inline Errors
    Then Enter details in Receive Money form and Proceed to Review

  Scenario: Verify Review Screen, Proceed to Confirmation
    Given Verify Receive Money Review screen and Select Deposit Money

  Scenario: Verify Confirmation Screen, Navigate to AutoDeposit form and Dismiss it
    Given Wait and Verify Receive Money Confirmation screen
    When Select 'Setup Now' to get to Auto Deposit Registration form.
    Then Verify Autodeposit Registration form
      And Select X to Close Autodeposit Registration Form
      And Select Yes Button
      And Wait For Account Summary Screen to Load