@Web-Prod-PowerSwitch

Feature: CDB - Web - Prod - Bill Payment - PowerSwitch

  Scenario: Pre-Condition - Login with Card - PowerSwitch Landing page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When Wait For Account Summary Screen to Load
    And Click on Bill Payments Link
    And Verify Tabs on Bill Payments screen

  Scenario: Bill-payments to PowerSwitch Landing page
    Given Verify Additional Info Card on Make a Payment Tab
    When Verify PreAuthorized payment Link Navigation
    Then Click on PreAuthorized payment Link

  Scenario: Verify PowerSwitch landing page Content
    Given Verify PowerSwitch screen header
    Then  Verify content of PowerSwitch feature description

  Scenario: Verify Links on the PowerSwitch landing page
    Given Verify PowerSwitch screen breadcrumb link
    When Verify PowerSwitch screen Profile link
      And Verify PowerSwitch External Link is Present
    Then Click on PowerSwitch external link is present on landing page
      And Verify PowerSwitch External Launched url

