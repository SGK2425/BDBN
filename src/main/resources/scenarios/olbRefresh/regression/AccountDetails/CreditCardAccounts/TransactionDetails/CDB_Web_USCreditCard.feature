@Web-Regression-USCreditCard @BDBN-3038 @BDBN-2016
Feature: BDBN 2016 - Web - Regression - US Credit Card

  @USCCD0001
  Scenario: Login - Credit Card Transaction History (Current Balance/Available Credit/Credit Limit)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User select US Credit Card
      And Wait For Account Details Screen to Load
    Then User validate card balance credit payment and balances
      And All transactions shown in US is displayed

# card used: 5510290013014310 and Linked US Credit card 5192690000007513