@Web-Regression-MortgageAccountAnnualSummary @BDBN-1391 @BDBN-2214
Feature: Check Mortgage Account Annual Summary Page Post Sign In

  @AMS-0001
  Scenario: Launch and Verify Mortgage Account Annual Summary Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Linked Mortgage Account to Select on Account Summary Page
    And Wait For Account Details Screen to Load
    When User Click on Annual Summary Tab on Mortgage Details page
    Then User verifying all the info on Annual Summary tab on Mortgage Details page

# card used 5510 2900 1301 5085