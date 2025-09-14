@E2E-CHS-EMT-Resiliency
Feature: CHS API - End to End EMT Resiliency

  Scenario: E2E - Money Transfer - Send and Receive Security Q&A - Multiple Transactions
    Given CHS - EMT: Get and Save EMT Profile ID
    Then CHS - EMT: Resiliency : Money Transfer Q&A Multiple Txns OR Receive Previously Failed QA Payment Refs