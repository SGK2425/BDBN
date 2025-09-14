@Web-Regression-DLOC-PrivacyCode-LearnMore
Feature: Navigate through DLOC learn More and Privacy code pages with FullPrefill profile

  Scenario: Launch GAL via CDB-PL and verify Learnmore-Privacycode pages
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When User Click on the Apply for a line of credit link
    And User clicks on Privacy_Code and Verify privacy code link work as expected
    And User click on LearnMore and Verifies LearnMore page
    Then User clicks the Apply Now button






