@Web-Regression-DLOC-PACLI-NoPrefill
Feature: Navigate through DLOC pages with FullPrefill profile

  Scenario: Launch and verify GAL through CDB Home Screen
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When PACLI-User Click PACLI Banner Continue Button to Apply for PACLI
    And PACLI-User verifies the PACLI product info page and clicks Continue
    And PACLI-Confirm terms and condition for PACLI and clicks Continue
    And PACLI-User Confirm Phone input in PACLI Review page
    And PACLI-User Confirm Live here since in PACLI Review page
    Then PACLI-User Submits the PACLI application by clicking Submit button
    And PACLI-User Verifies that Application has been submitted and PACLI decision page has been displayed




