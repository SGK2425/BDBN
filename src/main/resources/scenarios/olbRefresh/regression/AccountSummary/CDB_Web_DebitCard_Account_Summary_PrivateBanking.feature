@Web-Regression-AccountSummary-PrivateBanking @BDBN-351 @BDBN-165 @BDBN-933 @BDBN-1205 @BDBN-1621 @BDBN-3039 @BDBN-4136
Feature: Verify Account Summary page for BMO Private Banking

  Scenario:  Login and verify Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    When Wait For Account Summary Screen to Load

  @ACCS0043 @ACCS0055
  Scenario: Verify Sub-Categories under Investments on Account Summary page
    Given Verify BMO PrivateBanking Sub-Category on Account Summary Page for Investments

  @ACCS0057
  Scenario: Verify BMO Private Banking links on Account Summary page
    Given Click and Verify BMO Private Banking link and Navigation on Account Summary

#=================Notes======================
# 5007660000010705 Debit card needs to use to Verify Account Summary page for Private Banking
