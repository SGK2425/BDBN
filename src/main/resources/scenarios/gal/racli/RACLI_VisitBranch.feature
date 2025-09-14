@Web-Regression-English-RACLI-VisitBranch
Feature: Navigate through RACLI pages with FullPrefill profile

  Scenario: Launch and verify GAL through CDB Home Screen and launch English RACLI application for VisitBranch Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When RACLI-User Click RACLI Link Continue Button to Apply for RACLI and is redirected to VisitBranch page
    Then RACLI-User verifies the RACLI VisitBranch page displays




