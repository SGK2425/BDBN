@Web-Regression-DLOC-APDL-FullPrefill-Decline
Feature: Navigate through DLOC pages with FullPrefill profile

  Scenario: Launch GAL via CDB-PL and complete E2E test for APDL application with Decline Status

    Given Launch app and Verify Home Screen
    And Login customer with card number
    And User Click on the Apply for a line of credit link
    When User clicks the Apply Now button
    And User provides or confirms His/Her Address for Approved Digital
    And User provides Live Here Since Date and clicks Next
    And User clicks on the Housing Status and Selects the Housing Status from the dropdown
    And User Populate the Monthly Payment field and Clicks Next
    And User Confirm His/Her Employment Start Date and Clicks Next
    And User Populates employment Address field
    And User Provides Source and Annual Income Amount
    And User Authorizes Credit Bureau and Click Next to navigate to SIN Page
    And User Skips the SIN Step and navigate to Account Purpose
    And User Confirms Account Purpose and navigates to Credit Protection Page
    And User denies Credit Protection by clicking No and Next to navigate to Review Page
    And User checks the address, phone number and income field values and asserts decision pages accordingly
    #And User Clicks Submit and waits for the decision page to display
    Then User Verifies that Application has been submitted and APDL decision is displayed
    And User Declines the APDL offer then provide reasons for abandoning and exit
    And User Verify User has exited the application and is redirected to BMO's Main page











