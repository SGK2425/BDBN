@Web-Regression-PropertyTaxAccount @BDBN-1568 @BDBN-5917 @BDBN-2211
Feature: Check Mortgage Account Property Tax Account Page Post Sign In

  @MAPT-0001 @MAPT-0002
  Scenario: Launch and Verify Mortgage Account Property Tax Account Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User select Mortgage account with Joint Life Insurance
    And Wait For Account Details Screen to Load
    When User Click on Property Tax Account Tab on Mortgage Details page
    Then User verifying all the info on Property Tax Account tab on Mortgage Details page

# card used 5510 2900 1301 5085