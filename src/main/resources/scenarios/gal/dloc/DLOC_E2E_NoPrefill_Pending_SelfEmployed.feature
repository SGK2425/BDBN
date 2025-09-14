@Web-Regression-DLOC-Pending-NoPrefill-SelfEmployed
Feature: Navigate through DLOC pages with NoPrefill profile

  Scenario: Launch GAL via CDB-PL and complete E2E test for Pending application with SelfEmployed Status.

    Given Launch app and Verify Home Screen
    And Login customer with card number
    And User Click on the Apply for a line of credit link
    When User clicks the Apply Now button
    And User provides his/her ON Phone Number starting with 416
    And User Provides his/her email address
    And User provides or confirms His/Her Address for Pending
    And User provides Live Here Since Date and clicks Next
    And User clicks on the Housing Status and Selects the Housing Status from the dropdown
    And User Populate the Monthly Payment field and Clicks Next
    And User confirms Employment status as SelfEmployed, custom select employment fields
    And User Populates employment Address field
    And User Provides Source and Annual Income Amount for Pending Decision Page
    And User Authorizes Credit Bureau and Click Next to navigate to SIN Page
    And User Skips the SIN Step and navigate to Account Purpose
    And User Confirms Account Purpose and navigates to Credit Protection Page
    And User denies Credit Protection by clicking No and Next to navigate to Review Page
    And User crosscheck the review page to match data for Pending, clicks Submit and wait for Decision Page to display
    Then User verifies Pending Decision Page and Exits











