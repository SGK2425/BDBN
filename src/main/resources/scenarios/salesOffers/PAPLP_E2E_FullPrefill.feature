@CDB-Web-Regression-Navigate-to-PAPLP
Feature: Navigate through PAPLP pages with FullPrefill profile

  Scenario: Launch PAPLP through CDB platform and complete E2E test for successful application

    Given Launch app and Verify Home Screen
    And Login customer with card number
    When PAPLP - User clicks the Accept Now button
    And PAPLP - User clicks on Continue button on Landing Page
    And PAPLP - User clicks on Checkbox on T/C Page
    And PAPLP - User clicks on Continue button on T/C Page
    And PAPLP - User clicks on DatePicker in Address Section
    And PAPLP - User clicks on Work Phone Number
    And PAPLP - User clicks on Loan Purpose Dropdown
    And PAPLP - User selects No for Insurance
    And PAPLP - User clicks on Submit button
    Then PAPLP - User verifies if submission is successful