@BDBN-793
Feature: Test table

  Scenario: Login and Verify Left Rail user Menu is In After login
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Indicate which left navigation menu item the user is in

  Scenario: Verify Table is present
    Given  Go to account with table
    Then  Check table is present
    And Default Sorting
    And Initial Sorting
    And Column Sorting
#    And Check Scroll button
#    And Scroll to top
#    And Check button on bottom