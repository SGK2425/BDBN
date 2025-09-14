@Web-Regression-AccountSummary-ShowMoreAccountsLink @BDBN-6483
Feature: Verify ShowMore Accounts Link is not visible when <or =4 accounts in profile

  @LRAS-0001
  Scenario:  Verify ShowMore Accounts Link is not visible when <or =4 accounts in profile
    Given Launch app and Verify Home Screen
    When Login customer with card number
    When Wait For Account Summary Screen to Load
    Then Verify Greeting Message on Account Summary Page

#=================Notes======================
# 5510290013015077 Debit card needs to use