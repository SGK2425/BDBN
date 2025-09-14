@Mob-Regression-ApplePay-ErrorHandling
Feature: Setup Apple Pay Error Handling

  Scenario: Reset debit card password
    And BOS - Reset Debit card Password to default

  @ApplePayError001
  Scenario: Verify full page error for password change within 14 days
    Given Launch app and Verify Home Screen
    When Login with Remember card without Nickname
    Then User Click on Profile header link
     And Click on Profile and Settings
     And Click Apple Pay on Profile and Settings page
     And Verify full page error for password change within fourteen days
     And Click Back to Accounts link on full page error
     And Navigate back to Account Summary from Apple Pay full page error
