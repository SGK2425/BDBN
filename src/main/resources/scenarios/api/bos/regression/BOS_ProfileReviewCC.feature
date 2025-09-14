@BOS-ProfileReviewCC
Feature: BOS API - Init Profile View Credit Card

  Scenario: BOS API - Initialize OSFI Credit Card Profile Info
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Initialize OSFI Credit Card Profile Info - Success message
    And BOS - Initialize OSFI Credit Card Profile Info - Unknown message