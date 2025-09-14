@Web-Sanity-CRADirectDeposit
Feature: CRA Direct Deposit Registration

  @BDBN-5622 @BDBN-7982 @BDBN-8009 @CRA001 @CDB_SAN_CRADirectDeposit_0001
  Scenario: Initial View
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Account Type Bank Account
    And Account Details - User Click on Manage button for Credit Card
    When User click on CRA Direct Deposit Link
      And Verify Enter details Header
      And User enter valid SIN
      And User click Continue on Enter details
    Then Verify User is on CRA Review page
      And User click Continue on Enter details
      And Verify User is on CRA Confirmation page
      And Verify CRA Confirmation Content
      And User click Continue on Enter details
      And  Verify CRA Direct Deposit Link