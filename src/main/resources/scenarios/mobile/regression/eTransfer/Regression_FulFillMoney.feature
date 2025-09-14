@Regression-FulFill
Feature: Regression - FullFill Money Forms / Review / Send and Confirm

  Scenario: Navigate to FulFill Money Form via Bridge link or FulFill link
    Given CHS - EMT: Get and Save EMT Profile ID
    Then Send a Money Request via API and use token to Navigate to FulFill Money Form

  Scenario: Verify FullFill Money form, Enter Details and Proceed to Review
    Given Verify FulFill Money form and Inline Errors
    Then Select Account in FulFill Money form and Proceed to Review

  Scenario: Verify Review Screen, Proceed to Confirmation
    Given Verify FulFill Money Review screen and Select Accept Request

  Scenario: Verify Confirmation Screen and Dismiss it
    Given Wait and Verify FulFill Money Confirmation screen
    Then Dismiss FulFill Money Confirmation and Wait for Account Summary