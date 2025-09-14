@Web-Regression-FullPrefill-PAPLOC-SelfEmployed
Feature: Navigate through PAPLOC pages with FullPrefill profile

  Scenario: Launch and verify GAL through CDB Home Screen
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When PAPLOC-User Click PAPLOC Banner Continue Button to Apply for PAPLOC
    And PAPLOC-User verifies the PAPLOC product info page and clicks Continue
    And PAPLOC-User Confirm terms and condition for PAPLOC and clicks Continue
    And PAPLOC-User provides Addres in PAPLOC review page
    And PAPLOC-User Confirm Live here since in PAPLOC Review page
    And PAPLOC-User Confirm Work Address in PAPLOC Review page
    And PAPLOC-User Selects No for PAPLOC Optional Insurance
    Then PAPLOC-User Clicks Submit and verifies PAPLOC decision page and exits
    And User Verify User has exited the application and is redirected to BMO's Main page




