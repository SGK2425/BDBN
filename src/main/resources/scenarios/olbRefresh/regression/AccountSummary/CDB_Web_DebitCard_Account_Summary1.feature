@Web-Regression-AccountSummary-DebitCard1 @BDBN-351 @BDBN-165 @BDBN-933 @BDBN-1205 @BDBN-1621 @BDBN-3039 @BDBN-4136
Feature: Verify Account Summary page

  Scenario:  Login and verify Account Summary page
    Given BOS - Sign In : Verify Credential and Authenticate
      And BOS - Account Summary : Get My Summary
    When Launch app and Verify Home Screen
    Then Login customer with card number
      And Wait For Account Summary Screen to Load

  @ACCS001
  Scenario: Verify Quick Links on Account Summary Page
    Given Verify Quick Links Heading exists on Account Summary

  @ACCS0001 @ACCS0017 @ACCS0025
  Scenario: Verify Overarcing Categories on Account Summary Page
    Given Verify Bank Accounts Overarcing Category on Account Summary Page
    And Verify Credit Cards Overarcing Category on Account Summary Page
    And Verify Loans & Mortgages Overarcing Category on Account Summary Page
    And Verify Investments Overarcing Category on Account Summary Page

  @ACCS0002 @ACCS0011 @ACCS0012 @ACCS0021 @ACCS0028 @ACCS0039 @ACCS0041 @ACCS0049 @ACCS0053 @ACCS0061
  Scenario: Verify "Total Balance" headerlabel for Overarcing Categories on Account Summary page
    Given Verify Headerlabel of Total Balance on Account Summary Page for Bank Accounts
    When Verify Headerlabel of Total Balance on Account Summary Page for Credit Cards
    And Verify Headerlabel of Total Balance on Account Summary Page for Loans & Mortgages
    And Verify Headerlabel of Total Balance on Account Summary Page for Investments
    Then Verify Amount format for Investment Accounts on Account Summary
    And Verify Amount format for Lending Accounts on Account Summary
    And Verify Amount format for Bank Accounts on Account Summary

  @ACCS0043 @ACCS0055
  Scenario: Verify Sub-Categories under Investments on Account Summary page
    Given Verify BMO SmartFolio Sub-Category on Account Summary Page for Investments
    When Verify BMO NesbittBurns Sub-Category on Account Summary Page for Investments
    Then Verify BMO InvestorLine Sub-Category on Account Summary Page for Investments

  @ACCS0008 @ACCS0019 @ACCS0036
  Scenario: Verify Balance as of Date on Account Summary page for Loans & Mortgages Section
    Given Verify Balance as of Date on Account Summary Page for Loans and Mortgages

  @ACCS0008 @ACCS0019 @ACCS0048
  Scenario: Verify Balance as of Date on Account Summary page for Investments Section
    Given Verify Balance as of Date on Account Summary Page for Investments

  @ACCS0003 @ACCS0007 @ACCS0010 @ACCS0011 @ACCS0012
  Scenario: Verify USD Accounts on Account Summary page for Bank Accounts Section and compare with header
    Given Verify USD Accounts on Account Summary Page for Bank Accounts and Compare with Header

  @ACCS0033
  Scenario: Verify 'Apply For A Line Of Credit' link on Account Summary page
    Given Verify Apply For A Line Of Credit link on Account Summary

  @ACCS0032
  Scenario: Verify 'Pre-Approved For A Mortgage' link on Account Summary page
    Given Verify Get Pre-Approved For A Mortgage link on Account Summary

  @ACCS0003 @ACCS0009 @ACCS0016 @ACCS0022 @ACCS0023 @ACCS0030 @ACCS0042 @ACCS0029
  Scenario: Verify CAD Currency on Account Summary page
    Given Verify CAD Currency should not appear for Accounts on Account Summary

  @ACCS0006 @ACCS0020 @ACCS0035 @ACCS0047 @ACCS0031 @ACCS0034
  Scenario: Verify 4 digits of Account Number on Account Summary
    Given Verify Account Number contains 4 digit only on Account Summary

#  @ACCS0027
#  Scenario:  Verify Overpaid text in Header of Loans and Mortgages category
#    Given Verify Overpaid text in Loans and Mortgages category balance total on Account Summary

  @ACCS0027 @ACCS0018
  Scenario:  Verify click for each Credit Card on Account Summary
    Given Verify each Credit Card is clickable on Account Summary

#=================Notes======================
# 5007660011004747 Debit card needs to use to Verify Account Summary page