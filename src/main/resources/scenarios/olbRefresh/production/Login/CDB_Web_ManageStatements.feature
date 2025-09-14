@Web-Prod-ManageStatements
Feature: Change Statements Option

  Scenario: Verify Change Statement Option screen from Bank services
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Bank Services
      And Verify Banking Services Page
    When User click on Change Statements Option from Banking Services
    Then Verify User is on Make changes page
      And Verify Primary Button is disabled

  Scenario: Change Statement Type
    When Change Account Statement type to Paper
      And User click on Primary button
      And Verify Changes Header
    Then Verify Statement Type "Paper" changes for Account

  Scenario: Edit Changes and Verify
    When User click Edit on Takeover
    Then Verify User is on Make changes page

  Scenario: Cancel changes and leave the flow
    When User click Cancel on Takeover
      And User Leave the Change statements flow
    Then Verify Banking Services Page
