@BOS-AccountSummary
Feature: BOS API - Account Summary

    Scenario: BOS API - Account Summary - Get My Summary
      Given BOS - Sign In : Verify Credential and Authenticate
      Then BOS - Account Summary : Get My Summary