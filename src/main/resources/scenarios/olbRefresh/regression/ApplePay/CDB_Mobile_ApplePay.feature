@Mob-Regression-ApplePay
Feature: Set up Apple Pay step 1 page content verification and error handling

  @AP001
  Scenario: iOS In App Wallet Verification step 1
    Given Launch app and Verify Home Screen
    When Login with Remember card without Nickname
      And User Click on Profile header link
      And Click on Profile and Settings
      And Click Apple Pay on Profile and Settings page
    Then Navigate to the Set up Apple Pay page step one
      And Verify Set up Apple Pay step one page content

  @AP002
  Scenario: Set up Apple Pay step 1 -  cancel flow
    Given User click Cancel on Set up Apple Pay page
    When User will navigate to profile and settings page
      And Click Apple Pay on Profile and Settings page
      And Navigate to the Set up Apple Pay page step one
      And Enter 3 Digit invalid CVC at Set up Apple Pay page
    Then User click Cancel on Set up Apple Pay page
      And Verify dismissal banner on Set up Apple Pay page
      And User will navigate to profile and settings page

  @AP003
  Scenario: Apple pay step 1 error handling - Card and CVC empty
    Given Click Apple Pay on Profile and Settings page
    When Navigate to the Set up Apple Pay page step one
      And Click on Add to Apple Wallet button
      And Verify banner and inline error for card and CVC fields
    Then User click Cancel on Set up Apple Pay page
      And User will navigate to profile and settings page

  @AP004
  Scenario: Apple pay step 1 error handling - CVC empty
    Given Click Apple Pay on Profile and Settings page
    When Navigate to the Set up Apple Pay page step one
    Then User choose a card from the list for set up apple pay
      And Click security code input box and tab away
      And Verify inline error for empty security code
      And Click on Add to Apple Wallet button
      And Verify banner and inline error for empty security code
      And Enter 2 Digit invalid CVC at Set up Apple Pay page
      And Verify inline error for invalid security code
      And Click on Add to Apple Wallet button
      And Verify banner and inline error for invalid security code
    Then Click cancel button and confirm cancel on Set up Apple Pay page
      And User will navigate to profile and settings page

  @AP005
  Scenario: Apple pay step 1 error handling - Card empty
    Given Click Apple Pay on Profile and Settings page
    When Navigate to the Set up Apple Pay page step one
    Then Enter 3 Digit invalid CVC at Set up Apple Pay page
      And Click on Add to Apple Wallet button
      And Verify banner and inline error for choose card filed
