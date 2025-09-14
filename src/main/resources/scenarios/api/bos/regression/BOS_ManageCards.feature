@BOS-ManageCards
Feature: BOS API - Manage Cards

  Scenario: BOS API - Manage Cards - Eligibility Check (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Manage Card : Eligibility Check

  Scenario: BOS API - Manage Cards - Credit Card Lock Status
    Given BOS - Manage Card : Credit Card Lock Status

  Scenario: BOS API - Manage Cards - Lock Credit Card
    Given BOS - PreCondition - Manage Card : Unlock Credit Card if Status is Locked
    Then BOS - Manage Card : Lock Credit Card

  Scenario: BOS API - Manage Cards - Unlock Credit Card
    Given BOS - Manage Card : Unlock Credit Card

  Scenario: BOS API - Manage Cards - Validate Eligibility
    Given BOS - Manage Card : Validate Eligibility

  Scenario: BOS API - Manage Cards - Validate Report Account Info
    Given BOS - Manage Card : Validate Report Account Info
