Feature: CDB - Web - Sanity - Account Transfers - Landing Page

    @CDB_SAN_AccountTrf_LP_0001
    @Web-Sanity-AccountTransfers-EligibleAccounts
    Scenario: Login with Debit Card - Landing Page (Eligible Accounts)
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts

    @CDB_SAN_AccountTrf_LP_0002
    @Web-Sanity-AccountTransfers-NOEligibleAccounts
    Scenario: Login with Debit Card - Landing Page (No Eligible Accounts)
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for No eligible accounts
