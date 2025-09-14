@Web-Regression-PowerSwitch-Address-Fail @BDBN-8511 @BDBN-8509 @BDBN-10182 @BDBN-8473

Feature: CDB - Web - Regression - Bill Payment - PowerSwitch - Error Handling - Address Validation Failure

  Scenario: Pre-Condition - Login with Card - PowerSwitch Landing page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Bank Services Link
    Then User click on Powerswitch from Banking services

  @PowerSwitch005
  Scenario: Verify PowerSwitch Landing Page Address Validation Failure Error Banner and Description
    Given Verify PowerSwitch screen header
    Then Verify PowerSwitch Page With Address Validation Failure Error Banner Message and Code
    And  Verify content of PowerSwitch feature description

  @PowerSwitch004 @PowerSwitch006
  Scenario: Verify Links on the PowerSwitch landing page
    Given Verify PowerSwitch screen Profile link
    And Verify PowerSwitch External Link is Not Present