
Feature: BOS API - Manage Profile > Change Password

  @BOS-ChangePassword
  Scenario: BOS API - Change Password
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Manage Profile : Change Password

  @BOS-ResetPasswordDebit
  Scenario: BOS API - Reset Debit card Password
    Given BOS - Reset Debit card Password to default

  @BOS-ResetPasswordMastercard
  Scenario: BOS API - Reset Master card Password
    Given BOS - Reset Master card Password to default