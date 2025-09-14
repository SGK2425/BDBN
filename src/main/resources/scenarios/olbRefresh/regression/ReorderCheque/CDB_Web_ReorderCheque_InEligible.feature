@CDB-Web-Regression-ReorderChequesInEligible @BDBN-12360

Feature: Reorder cheques for Ineligible user

 #This script will check the display of Reorder Cheque for Ineligble card
  @ROCIE-001
  Scenario: Verify Reorder cheque tile for Ineligible users
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Bank Services Link
    Then Verify Reorder Cheque Not Displayed