@BOS-ProfileReview
Feature: BOS API - Init Profile View

  Scenario: BOS API - Get Profile Info (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Get Profile Info - Success message
    And BOS - Get Profile Info - Unknown message

  Scenario: BOS API - Get Confirm Profile Info
    Given BOS - Get Confirm Profile Info - Success message
    Then BOS - Get Confirm Profile Info - Unknown message

  Scenario: BOS API - Send Customer Event Remind me later
    Given BOS - Send Customer Event - Success message
    Then BOS - Send Customer Event - Unknown message

  Scenario: BOS API - ValidatePostalAddress
    Given   BOS - ValidatePostalAddress - Success message
    Then BOS - ValidatePostalAddress - ERROR401 Schema
    And BOS - ValidatePostalAddress - Unknown message