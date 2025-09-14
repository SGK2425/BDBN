@RequestMoney @PS-28
Feature: PS-28 - enter an amount for Request Money Feature

  @PS-1814
  Scenario: PS-1814 enter an amount in "Request Money"
    Given I launch application by name "BMO"
    When Login with a "DebitCard" card
      And Select Request Money from eTransfer Menu and wait for Contacts to load
      And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
      And Enter amount "22.12" in Request Money form
      And Navigate to select an Account screen
      And Select a Account Randomly from Request Money Screen Account List
      And Enter message "Request For Money via Prod Lane Testing Automation Script" in Request Money form
    Then Select Continue Button on Request Money Form
