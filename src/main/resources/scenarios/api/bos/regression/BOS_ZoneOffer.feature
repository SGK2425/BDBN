@BOS-Zone
Feature: BOS API - Zone Offer

  Scenario: BOS API - Zone GET Offer
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Zone LME Offer - GET Offer
    And BOS - Zone LME Offer - GET Offer Unknown message

  Scenario: BOS API - Zone Log Contact
    Given BOS - Zone LME Offer - Zone Log Contact
    Then BOS - Zone LME Offer - Zone Log Contact Unknown Error message

  Scenario: BOS API - Zone GET Offer Outcome
    Given BOS - Zone LME Offer - Zone GET Offer Outcome
    Then BOS - Zone LME Offer - Zone GET Offer Outcome Unknown message