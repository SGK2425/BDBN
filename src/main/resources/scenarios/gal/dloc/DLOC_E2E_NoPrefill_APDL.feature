@Web-Regression-DLOC-APDL-NoPrefill
Feature: Navigate through DLOC pages with Noprefill profile

  Scenario: Launch GAL via CDB-PL and complete E2E test for APDL application

    Given Launch app and Verify Home Screen
    And Login customer with card number
    And User Click on the Apply for a line of credit link
    When User clicks the Apply Now button
    And User provides his/her MB Phone Number starting with 204
    And User Provides his/her email address
    And User provides or confirms His/Her Address for APDL
    And User provides Live Here Since Date and clicks Next
    And User clicks on the Housing Status and Selects the Housing Status from the dropdown
    And User Populate the Monthly Payment field and Clicks Next
    And User confirms Employment details
    And User Populates employment Address field
    And User Provides Source and Annual Income Amount For Employment. Customize the income amount using the String parameter
    And User Authorizes Credit Bureau and Click Next to navigate to SIN Page
    And User Skips the SIN Step and navigate to Account Purpose
    And User Confirms Account Purpose and navigates to Credit Protection Page
    And User denies Credit Protection by clicking No and Next to navigate to Review Page
    And User crosscheck the review page to match data for APDL, clicks Submit and wait for Decision Page to display
    Then User Verifies that Application has been submitted and APDL decision is displayed
    And User Accepts Terms & Condition and APDL LOC and navigates to Reference
    And User Verifies the APDL Reference page and clicks All Done and is redirected BMO Main page










