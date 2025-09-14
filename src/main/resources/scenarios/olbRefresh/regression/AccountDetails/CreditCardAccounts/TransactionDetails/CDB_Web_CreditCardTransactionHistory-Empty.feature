@Web-Regression-CreditCardTransaction-Empty @BDBN-431 @BDBN-728 @BDBN-4658 @BDBN-6102
Feature: Credit Card Transaction History - Empty Table

  @CCTH0001
  Scenario: Login - Credit Card Transaction History (Initial view empty table)
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load
    And User select Credit Card with no transactions
    And Wait For Account Details Screen to Load
    And User validate Empty table is present

# Card 5510290013007439