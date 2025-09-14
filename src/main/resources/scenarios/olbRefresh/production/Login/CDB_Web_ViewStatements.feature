@Web-Prod-ViewStatements
Feature: View eStatements via Banking services

  Scenario: View eStatements - Initial View
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Bank Services
      And Verify Banking Services Page
    When User click on View Statements and confirmations from Banking services
    Then Verify View Statements Header
      And Verify Back to Bank Services link
      And Click Back to Bank Services Link

  Scenario: View eStatements - Close Filter and Verify
    Given User click on View Statements and confirmations from Banking services
      And Verify View Statements Header
    When Select Account From Dropdown
      And Verify Year is displayed in eStatement Table
      And Click on Filter button
      And Verify Filter Header
      And Click Close Filter
    Then Verify Back to Bank Services link

  Scenario: View eStatements - Happy path
    When Click on Filter button
      And Verify Filter Header
      And Select Year from Filter
      And Click Apply Filter
    Then Verify Year on eStatement Table
      And Verify eStatements are available
      And Download eStatement And Verify

  Scenario: View eStatements - Change Account and verify Filter is retained
    When Select Account From Dropdown
    Then Verify Year on eStatement Table
      And Verify eStatements are available
