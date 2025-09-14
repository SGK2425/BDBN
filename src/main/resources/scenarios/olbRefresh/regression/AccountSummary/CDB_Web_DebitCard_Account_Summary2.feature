@Web-Regression-AccountSummary-DebitCard2 @BDBN-179 @BDBN-166 @BDBN-279 @BDBN-1621 @BDBN-174 @BDBN-180
Feature: Verify Greeting message, Overdrawn, Overpaid indicator and Disclaimer for Investment Cash Accounts on Account Summary page

  @ACCS0062 @ACCS0063 @ACCS0064 @ACCS0072 @ACCS0077
  Scenario:  Verify greeting message on Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    When Wait For Account Summary Screen to Load
    Then Verify Greeting Message on Account Summary Page

  @ACCS0056
  Scenario:  Verify Disclaimer text if user has Investment Cash Account on Account Summary Page
    Given Verify Disclaimer For Investment Cash Account on Account Summary Page

  @ACCS0013
  Scenario:  Verify Overdrawn indicator for Bank Accounts on Account Summary Page
    Given Verify Overdrawn Format on Account Summary Page for Bank Account

  @ACCS0026 @ACCS0014
  Scenario:  Verify Overpaid indicator on Account Summary Page 'Generic'
    Given Verify Overpaid Indicator on Account Summary Page

#  @ACCS0026
#  Scenario:  Verify Overpaid indicator for Credit Card on Account Summary Page
#    Given Verify Overpaid Indicator on Account Summary Page for Credit Card

  @ACCS0040
  Scenario:  Verify Overpaid indicator for Loan and Mortgages on Account Summary Page
    Given Verify Overpaid Indicator on Account Summary Page for Loan and Mortgage

#  @ACCS0014
#  Scenario:  Verify Overpaid text in Header of Credit Cards category
#    Given Verify Overpaid text in Credit Cards category balance total on Account Summary

#=================Notes======================
# 5007660011004721 Debit card needs to use to Verify Overpaid/Overdrawn and Disclaimer for Investment Cash Accounts (Investorline or Nesbitt Burns accounts)
