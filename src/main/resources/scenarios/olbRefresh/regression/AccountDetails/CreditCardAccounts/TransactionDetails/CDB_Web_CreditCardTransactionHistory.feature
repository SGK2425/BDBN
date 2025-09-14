@Web-Regression-CreditCardTransaction @BDBN-431 @BDBN-728 @BDBN-4658 @BDBN-6102
Feature: BDBN 431 - 728 - Web - Regression - Credit Card Transaction History

  @CCTH0002 @CCTD0001
  Scenario: Login - Credit Card Transaction History (Initial view and transaction table validation Default/Initial/Sorting columns)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Navigate to VISA Card Account Details page
      And Wait For Account Details Screen to Load
      And User select transaction hyperlink validate transaction Details
    Then User validate Transaction Table

# Card 5510290013007439