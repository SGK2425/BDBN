@BOS-IPSSSO
Feature: BOS API - SSO

  Scenario: BOS - SSO - GenerateIPSToken (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - SSO - GenerateIPSToken
    And BOS - SSO - GenerateIPSToken Unknown message

  Scenario: BOS - SSO - Generate SSO JumpDetails (NEW)
    Then BOS - SSO - Generate SSO JumpDetails
    And BOS - SSO - Generate SSO JumpDetails Unknown message

  Scenario: BOS - SSO - BOS - SSO - Get Rio SSO JumpData (NEW)
    Then BOS - SSO - Get Rio SSO JumpData
    And BOS - SSO - Get Rio SSO JumpData Unknown message