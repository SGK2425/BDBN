@BOS-MessageCenter
Feature: BOS API - Message Center

  Scenario: BOS API - Message Center - Get Count (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Message Center : Get Count

  Scenario: BOS API - Message Center - Get All Messages (NEW)
    Given BOS - Message Center : Get All Messages

  Scenario: BOS API - Message Center - Open Message (NEW)
    Given BOS - Message Center : Open Message

  Scenario: BOS API - Message Center - Send Message (NEW)
    Given BOS - Message Center : Send Message

  Scenario: BOS API - Message Center - Delete Messages (NEW)
    Given BOS - Message Center : Delete Messages