@BOS-Alerts
Feature: BOS API - Alerts

    #getAlertsProfile
    Scenario: BOS API - Alerts - getAlertsProfile
      Given BOS - Sign In : Verify Credential and Authenticate
      Then BOS - Alerts : Get Alerts Profile

    #getCustomerAlertsToken
    Scenario: BOS API - Alerts - getCustomerAlertsToken
      Then BOS - Alerts : Get Customer Alerts Token

    #Fetch Token Service Rest call
    Scenario: Fetch API - Alerts SPA
      Then API - Alerts : Fetch Alerts SPA