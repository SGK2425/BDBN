@Web-Regression-English-RACLI-Submission
Feature: Navigate through RACLI pages with FullPrefill profile

  Scenario: Launch and verify GAL through CDB Home Screen and launch RACLI application for Submission
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When RACLI-User Click RACLI Links to Apply for RACLI
    And RACLI-User verifies the RACLI product info page and clicks Continue
    And RACLI-Confirm terms and condition for RACLI and clicks Continue
    And RACLI-User Confirm Phone input in RACLI Review page
    And RACLI-User Confirm Live here since in RACLI Review page
    And RACLI-User verifies the RACLI Optional Insurance Container is displayed
    Then RACLI-User Submits the PACLI application by clicking Submit button
    And RACLI-User verifies the PACLI submission response page and exits




