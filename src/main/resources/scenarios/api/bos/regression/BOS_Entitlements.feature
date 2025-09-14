@BOS-ProfileEntitlements
Feature: BOS API - Init Profile View

  Scenario: BOS API - Entitlements
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Entitlements - Bank Entitlements Success message
    Then BOS - Entitlements - Bank Entitlements Unknown message