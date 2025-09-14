@BDBN-14511

Feature: Trace a cheque functionality for Ineligible Users

  @TACIE001
  @CDB-Web-Regression-TraceAChequeIneligibleCC
  Scenario: Verify Trace a Cheque tile is not displayed for Retail CreditCard
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Bank Services Link
    Then Verify Trace a Cheque Not Displayed

  @TACIE002
  @CDB-Web-Regression-TraceAChequeIneligibleRC
  Scenario: Verify Trace a Cheque tile is not displayed for Retail Debit
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Bank Services Link
    Then Verify Trace a Cheque Not Displayed

  @TACIE003
  @CDB-Web-Regression-TraceAChequeIneligibleSBCC
  Scenario: Verify Trace a Cheque tile is not displayed for SB CreditCard
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Bank Services Link
    Then Verify Trace a Cheque Not Displayed