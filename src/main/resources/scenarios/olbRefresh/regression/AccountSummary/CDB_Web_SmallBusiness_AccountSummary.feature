@Web-Regression-AccountSummary-DebitCard-SB @BDBN-8043 @BDBN-14685 @BDBN-14684
Feature: Verify Small Business Account Summary Functionalities

  @SBAS0005
  Scenario:  Login and verify Account Summary page
    Given BOS - Sign In : Verify Credential and Authenticate
     And BOS - Account Summary : Get My Summary
    When Launch app and Verify Home Screen
    Then Login customer with card number
     And Wait For Account Summary Screen to Load
    And Verify Greeting Message on Account Summary Page

  @SBAS0001
  Scenario: Verify Sales links on Account Summary
    Given Verify Open An Account Link on Account Summary for Small Business
    When Verify Apply for a Line of Credit Link on Account Summary for Small Business
    Then Verify Apply for a Credit card Link on Account Summary for Small Business

  @SBAS0002
  Scenario: Verify Account Summary accounts display
    Given Verify Bank Accounts Overarcing Category on Account Summary Page
    When Verify Loans & Credit cards Overarcing Category on Account Summary Page
    Then Verify Account Number contains 4 digit only on Account Summary

  @SBAS0003
  Scenario: Check and Verify the Total Balance label for Bank Accounts and Loans & Credit cards category
    Given Verify Bank Accounts Overarcing Category on Account Summary Page
     And Check for Total Balance Header label in Bank Accounts category
    When Verify Headerlabel of Total Balance on Account Summary Page for Bank Accounts
    Then Verify Loans & Credit cards Overarcing Category on Account Summary Page
     And Check for Total Balance Header label in Loans & Credit cards category
     And Verify Headerlabel of Total Balance on Account Summary Page for Loans & credit cards

  @SBAS0004
  Scenario: Check for the Overdrawn and Overpaid indicators on Account Summary Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When Verify Overdrawn Format on Account Summary Page for Bank Account
    Then Verify Overpaid Indicator on Account Summary Page for Loans and Credit cards category