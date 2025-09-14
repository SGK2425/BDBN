@Regression-ViewHistory
Feature: Regression - View History

  #verify history landing and categories
  Scenario: Verify History categories
    Given Launch app and Login with card type "DebitCard" and Navigate to INTERAC eTransfer via More Menu
    When  Select "View history" from eTransfer landing screen
    Then Verify EMT History categories for money sent, money request, and money received
    
  Scenario: Verify History List and Detail for money sent
    Given Verify EMT History categories for money sent, money request, and money received
    Then Verify EMT History list and detail page for money sent

  Scenario: Verify History List and Detail for money requested
    Given Verify EMT History categories for money sent, money request, and money received
    Then Verify EMT History list and detail page for money requested

  #TODO: Commenting this scenario until v3.5 is released, so all cards see 'Money Received' category.
#  Scenario: Verify History List and Detail for money received
#    Given Verify EMT History categories for money sent, money request, and money received
#    Then Verify EMT History list and detail page for money received
