@Mob-Regression-MCD-Ineligible
Feature: Mobile Cheque Deposit Error Handling for Ineligible cards

  @MCDIn-0001
  Scenario: Verify the full page error for the ineligible cards
    Given Launch app and Verify Home Screen
    When Login with Remember card without Nickname
      And Click on Bank Services Link
    Then Verify Deposit a cheque link exists or not
      And Click on Move Money Link
      And Click on Deposit a Cheque Link
    Then Verify full page error for the ineligible card