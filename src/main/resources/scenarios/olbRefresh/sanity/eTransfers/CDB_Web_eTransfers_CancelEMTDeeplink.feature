@Web-Sanity-CancelEMTDeeplink
Feature: Sanity - Deeplink - Cancel Request Money Forms / Review / Confirm

    @CDB_SAN_CancelEMTDeeplink_0001
  Scenario: Navigate to Cancel Money Request Form via Bridge link or Cancel link
    Given CHS - EMT: Get and Save EMT Profile ID
      And CHS - EMT: Cancel all pending Money Transfers
    When Send a Money Transfer via API and use token to Navigate to Cancel Money Form

    @CDB_SAN_CancelEMTDeeplink_0002
  Scenario: Verify Cancel Money Transfer form, Enter Details and Proceed to Review
    Given Login customer with card number
    When Verify Cancel E-Transfer form and Inline Errors
    Then Select account and enter message "Automation Test Cancel" on Cancel Money Request form and proceed to review

    @CDB_SAN_CancelEMTDeeplink_0003
  Scenario: Verify Cancel Money Transfer Review Screen, Proceed to Confirmation
    Given Verify Cancel Money Transfer Review screen
    Then Click on Cancel E Transfer Button on Review Screen

    @CDB_SAN_CancelEMTDeeplink_0004
  Scenario: Verify Confirmation Screen
    Given Wait and Verify Cancel Money Transfer Confirmation screen