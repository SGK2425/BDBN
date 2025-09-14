@RequestMoney @PS-36
Feature: PS-36 - [RM] Choose an account for my Request Money deposit

  @PS-1903
  Scenario: PS-1903 ==> 36 - [MOB] - Verify that the user is able to choose an account where Request for Money will be deposited.
    Given I launch application by name "BMO"
    When Login with a "DebitCard" card
      And Select Request Money from eTransfer Menu and wait for Contacts to load
    And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
      And Navigate to select an Account screen
      And Select a Account by Index "1" from Request Money Account list
    Then Select Back Button on Request Money Form
    
  @PS-2040
  Scenario: PS-2040 ==> 36 - [MOB] - Verify that user is able to choose an account and cancel it, Verify the account is not listed in Request Money Page.
    And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
      And Navigate to select an Account screen
      And Select a Account by Name "Chequing" from Request Money Account list
      And Navigate back from Request Money form but select NO in Action Sheet of contacts list screen
    And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
      And Navigate to 'Account List' screen, and go back to Request Money Form
      And Navigate to select an Account screen
      And Select a Account Randomly from Request Money Screen Account List
    Then Navigate back from Request Money form but select Yes in Action Sheet of contacts list screen
