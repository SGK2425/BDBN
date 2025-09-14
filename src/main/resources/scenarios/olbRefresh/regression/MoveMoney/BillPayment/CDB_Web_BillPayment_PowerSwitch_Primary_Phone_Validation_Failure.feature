@Web-Regression-PowerSwitch-PrimaryPhone-Fail @BDBN-8511 @BDBN-8509 @BDBN-10182 @BDBN-8473

Feature: CDB - Web - Regression - Bill Payment - PowerSwitch - Error Handling - Primary Phone Validation Failure

  Scenario: Pre-Condition - Login with Card - PowerSwitch Landing page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When Wait For Account Summary Screen to Load
    And Click on Bill Payments Link
    And Verify Tabs on Bill Payments screen

  @PowerSwitch007
  Scenario: Bill-payments to PowerSwitch Landing page
    Given Verify Additional Info Card on Make a Payment Tab
    Then Click on PreAuthorized payment Link

  @PowerSwitch008
  Scenario: Verify PowerSwitch Landing Page With Primary Phone Validation Failure Error Banner and Description
    Given Verify PowerSwitch screen header
    Then Verify PowerSwitch Page With Primary Phone Validation Failure Error Banner Message and Code
    And  Verify content of PowerSwitch feature description

  @PowerSwitch009
  Scenario: Verify Links on the PowerSwitch landing page
    Given Verify PowerSwitch screen breadcrumb link
    Then Verify PowerSwitch screen Profile link
    And Verify PowerSwitch External Link is Not Present