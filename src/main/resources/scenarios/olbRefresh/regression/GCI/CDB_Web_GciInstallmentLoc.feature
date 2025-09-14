@Web-Regression-GCIInstallmentLOC
Feature: Navigate through Account Details page to validate GCI Link

  @GCIINS-001
  Scenario:  Launch and verify GCI through CDB Home Screen for Installment
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Go to Lending account with transactions
    And Wait For Account Details Screen to Load
    And Account Details - Click Add Creditor Insurance link on screen
    Then GCI - Validate customer is successfully on landing page


