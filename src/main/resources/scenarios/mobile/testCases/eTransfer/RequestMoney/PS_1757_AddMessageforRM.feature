@RequestMoney @PS-1757
Feature: PS-1757 - Add Message for Request Money Feature

  @PS-1905
  Scenario: PS-1905 Add Message for  "Request Money"
    Given I launch application by name "BMO"
    When Login with a "DebitCard" card
      And Select Request Money from eTransfer Menu and wait for Contacts to load
    And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
      And Wait for Request Money form to load
      And Navigate to select an Account screen
      And Select a Account Randomly from Request Money Screen Account List
    Then Enter message "Request For Money via Prod Lane Testing Automation Script" in Request Money form
