 @BDBN-14680

Feature: Western Union Money Transfer functionality for Ineligible cards
 #This script will check the Western Union functionality

  @Web-Regression-WU-LandingPage-Ineligible-CC @WUINE0001
  Scenario: Verify Western Union is not displayed for Retails Creditcard
    Given Launch app and Verify Home Screen
    When Login customer with card number
       And  Wait For Account Summary Screen to Load
    Then Verify Western Union Money Transfer not displayed

  @Web-Regression-WU-LandingPage-Ineligible-SB @WUINE0002
  Scenario: Verify Western Union is not displayed for Small Business
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then Verify Western Union Money Transfer not displayed

  @Web-Regression-WU-LandingPage-Ineligible-SB-CC @WUINE0003
  Scenario: Verify Western Union is not displayed for Small Business Creditcard
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then Verify Western Union Money Transfer not displayed