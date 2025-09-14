@E2E-CHS-EMT-API
Feature: CHS API - End to End EMT Channel Services

  Scenario: E2E - Money Transfer - Send / Receive / History
    Given CHS - EMT: Get and Save EMT Profile ID
    Then CHS - EMT: E2E Money Transfer Send by Customer A and Receive by Customer B

  Scenario: E2E - Money Request - Send / FulFill / History
    Given CHS - EMT: E2E Money Request by Customer A and FulFill by Customer B