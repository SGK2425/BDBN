@Web-Regression-SubHeader
  Feature: Check SubHeader Links post sign in

    @BDBN-9831 @BDBN-11013
    Scenario: Login and Verify CDB web SubHeader post Sign-In
      Given Launch app and Verify Home Screen
      When Login customer with card number
      Then User navigates and verifies all link on SubHeader section