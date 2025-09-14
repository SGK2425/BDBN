@Web-Regression-GCIMortgage
Feature: Navigate through Account Details page to validate GCI Link

  @GCIMTG-001
  Scenario:  Launch and verify GCI through CDB Home Screen for Mortgage
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Account Summary - Click on First Mortgage account
    Then Account Details - Click on Mortgage Add Creditor Insurance link
    Then GCI - Validate customer is successfully on landing page


