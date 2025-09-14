@Web-Regression-ChequeImageOrder @BDBN-2075
Feature: Bank Account Transaction Details - Order Cheque Image

  @CIO001
  Scenario: Verify Bank Account Transaction Detail page and Order for Cheque Image
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And Click on Chequing Account by Last 4 Digit
    And Wait For Bank Account Details Screen to Load
    Then Apply filter to Get Transaction with Cheque image on Bank Account Detail page
    And Open Bank Account Transaction Detail page
    And Verify Bank Account transaction detail page and Order for Cheque Image

#Card: 5007 6600 0008 9642