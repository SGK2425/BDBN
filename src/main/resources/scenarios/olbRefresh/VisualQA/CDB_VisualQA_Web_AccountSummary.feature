@Eyes-Web-Regression-HomePage
Feature: View Home Page

  Scenario: Eyes Setup is created
    Given Eyes Setup is created

  Scenario:  Verify Home Page
    Given  Launch app and Verify Home Screen
    And  Visual QA Launch app and Verify Home Screen

  Scenario:  Verify Account Summary Page
    Given Login with a "DebitCard" card
    Then Visual QA Verify Account Summary Page

    Scenario: Tear Down Batch
      Given Tear Down Batch