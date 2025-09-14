@Web-Regression-DLOC-FullPrefill-Ineligible
Feature: Navigate through DLOC pages with FullPrefill profile

  Scenario: Launch GAL via CDB-PL and complete E2E test for Ineligible application

    Given Launch app and Verify Home Screen
    And Login customer with card number
    When User Click on the Apply for a line of credit link for Ineligible page
    Then User Verify the user is on Ineligible page and Exit
