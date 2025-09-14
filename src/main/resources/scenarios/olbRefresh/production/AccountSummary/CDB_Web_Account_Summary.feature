@Web-Prod-AccountSummary
Feature: Verify Account Summary page

  Scenario:  Login and verify Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load

  Scenario:  Verify Greeting Message on Account Summary page
    Given Verify Greeting Message on Account Summary Page

  Scenario:  Verify Bank Account container on Account Summary page
    Given Verify Bank Accounts Overarcing Category on Account Summary Page
    When Verify Headerlabel of Total Balance on Account Summary Page for Bank Accounts
    Then Verify Amount format for Bank Accounts on Account Summary

  Scenario:  Verify Credit Card Account container on Account Summary page
    Given Verify Credit Cards Overarcing Category on Account Summary Page
    When Verify Headerlabel of Total Balance on Account Summary Page for Credit Cards
    Then Verify Amount format for Credit Card on Account Summary

  Scenario:  Verify Loan & Mortgages Account container on Account Summary page
    Given Verify Loans & Mortgages Overarcing Category on Account Summary Page
    When Verify Headerlabel of Total Balance on Account Summary Page for Loans & Mortgages
    Then Verify Amount format for Lending Accounts on Account Summary

  Scenario:  Verify Investment Account container on Account Summary page
    Given Verify Investments Overarcing Category on Account Summary Page
    When Verify Headerlabel of Total Balance on Account Summary Page for Investments
    Then Verify Amount format for Investment Accounts on Account Summary

  Scenario: Verify Sub-Categories under Investments on Account Summary page
    Given Verify BMO SmartFolio Sub-Category on Account Summary Page for Investments
    When Verify BMO InvestorLine Sub-Category on Account Summary Page for Investments
    Then Verify BMO PrivateBanking Sub-Category on Account Summary Page for Investments

  Scenario: Verify CAD Currency on Account Summary page
    Given Verify CAD Currency should not appear for Accounts on Account Summary

  Scenario: Verify Open New Bank Account Link on Account Summary
    Given Verify Open New Bank Account Link on Account Summary

  Scenario: Verify Apply New Credit Card Link on Account Summary
    Given Verify Apply New Credit Card Link on Account Summary

  Scenario: Verify 4 digits of Account Number on Account Summary
    Given Verify Account Number contains 4 digit only on Account Summary

  Scenario: Verify 'Apply For A Line Of Credit' link on Account Summary page
    Given Verify Apply For A Line Of Credit link on Account Summary

  Scenario: Verify 'Pre-Approved For A Mortgage' link on Account Summary page
    Given Verify Get Pre-Approved For A Mortgage link on Account Summary

  Scenario: Verify BMO Private Banking links on Account Summary page
    Given Click and Verify BMO Private Banking link and Navigation on Account Summary