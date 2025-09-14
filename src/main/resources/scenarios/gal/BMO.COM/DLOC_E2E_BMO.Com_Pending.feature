@Web-Regression-DLOC-BMOCOM-Pending
Feature: Navigate through BMO.Com pages with FullPrefill profile

  Scenario: Launch and verify PA BMO.com and navigate through application to reach BMO.com Pending decision page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When BMO.COM-User Launches PA BMO.com application, enter offer ID
    And BMO.COM-User clicks on continue and navigate to Review page and verify all the prefilled values
    And BMO.COM-User changes Employment as UnEmployed
    Then BMO.COM-Submit the application and Verify application is submitted successfully with approved page




