@Web-Regression-AccountSummary-CreditCard @BDBN-428 @BDBN-165
Feature: Verify Account Summary page for Credit Cards

  @ACCS0084
  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @ACCS001
  Scenario: Verify Quick Links on Account Summary Page
    Given Verify Quick Links Heading exists on Account Summary

  @ACCS002
  Scenario: Verify Navigation Bar on Account Summary Page
    Given Verify SubHeader Navigation Bar on Account Summary

  @ACCS003
  Scenario: Verify Print Button on Account Summary Page
    Given Verify Print button is displayed on Account Summary Page

  @ACCS0082
  Scenario:  Verify Greeting Message for Credit Card on Account Summary page
    Given Verify Greeting Message on Account Summary Page

  @ACCS0080
  Scenario: Verify Overarcing Categories for Credit Card on Account Summary Page
    Given Verify Credit Cards Overarcing Category on Account Summary Page
    Then Verify the Credit Accounts on Account Summary Page

  @ACCS0085
  Scenario: Verify "Total Balance" headerlabel for Overarcing Category for Credit Card on Account Summary page
    Given Verify Headerlabel of Total Balance on Account Summary Page for Credit Cards

  @ACCS0081
  Scenario: Verify CAD Currency for Credit Card on Account Summary page
    Given Verify CAD Currency should not appear for Accounts on Account Summary

  @ACCS0079
  Scenario: Verify 4 digits of Account Number for Credit Card on Account Summary
    Given Verify Account Number contains 4 digit only on Account Summary

  @ACCS0083
  Scenario:  Verify Overpaid indicator for Credit Card on Account Summary Page
    Given Verify Overpaid Indicator on Account Summary Page for Credit Card

  @ACCS0078 @ACCS0015
  Scenario:  Verify Amount format for Credit Card on Account Summary Page
    Given Verify Amount format for Credit Card on Account Summary

  @ACCS0086
  Scenario: Verify Investment Account links on Account Summary page
  Given Verify Investment Account links on Account Summary page
#=================Notes======================
# 5191330000036029 Debit card needs to use to Verify Account Summary page
