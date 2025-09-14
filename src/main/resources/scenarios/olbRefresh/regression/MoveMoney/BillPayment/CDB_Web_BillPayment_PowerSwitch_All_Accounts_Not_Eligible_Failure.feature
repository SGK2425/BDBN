@Web-Regression-PowerSwitch-Accounts-Eligibility-Fail @BDBN-5632 @BDBN-8509 @BDBN-10182 @BDBN-8473

Feature: CDB - Web - Regression - Bill Payment - PowerSwitch - Error Handling - All Accounts Not Eligible Failure

  Scenario: Pre-Condition - Login with Card - PowerSwitch Landing page
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Bank Services Link
    Then User click on Powerswitch from Banking services

  @PowerSwitch011
  Scenario: Verify PowerSwitch Landing Page All Accounts Not Eligible Failure Error Banner and Description
    Given Verify PowerSwitch screen header
    Then Verify PowerSwitch Page With All Accounts Not Eligible Failure Error Banner Message
    And  Verify content of PowerSwitch feature description

  @PowerSwitch012
  Scenario: Verify Links on the PowerSwitch landing page
    Given Verify PowerSwitch screen Profile link
    And Verify PowerSwitch External Link is Not Present