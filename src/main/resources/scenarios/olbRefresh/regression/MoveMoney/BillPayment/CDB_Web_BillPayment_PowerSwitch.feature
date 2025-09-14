@Web-Regression-BillPayment-PowerSwitch @BDBN-8509 @BDBN-10182 @BDBN-8473

Feature: CDB - Web - Regression - Bill Payment - PowerSwitch

  Scenario: Pre-Condition - Login with Card - PowerSwitch Landing page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When Wait For Account Summary Screen to Load
    And Click on Bill Payments Link
    And Verify Tabs on Bill Payments screen

  @PowerSwitch001 @PowerSwitch010
  Scenario: Bill-payments to PowerSwitch Landing page
    Given Verify Additional Info Card on Make a Payment Tab
    When Verify PreAuthorized payment Link Navigation
    Then Click on PreAuthorized payment Link

  @PowerSwitch002
  Scenario: Verify PowerSwitch landing page Content
    Given Verify PowerSwitch screen header
    Then  Verify content of PowerSwitch feature description

  @PowerSwitch003
  Scenario: Verify Links on the PowerSwitch landing page
    Given Verify PowerSwitch screen breadcrumb link
    Then Verify PowerSwitch screen Profile link
    And Verify PowerSwitch External Link is Present
