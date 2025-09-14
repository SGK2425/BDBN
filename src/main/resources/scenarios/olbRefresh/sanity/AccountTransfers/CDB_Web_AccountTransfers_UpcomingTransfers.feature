@Web-Sanity-UpcomingTransfers
Feature: CDB - Web - Sanity - Account Transfers - Upcoming Transfers

    @CDB_SAN_AccountTrf_UpcomingTrf_0001
    Scenario: Pre-Condition - Login - Upcoming Transfers
        Given BOS - Pre-Condition: Make few Scheduled Account Transfers if Upcoming Transfer History is Empty
          And Launch app and Verify Home Screen
        When Login customer with card number
        Then Wait For Account Summary Screen to Load

    @CDB_SAN_AccountTrf_UpcomingTrf_0002
    Scenario: Verify Sorting for Upcoming Transfer Table
      Given Navigate to Upcoming Transfer table and wait/retry for it to load
      When  Verify Columns on Upcoming Transfer table
      Then Verify Default sorting for Upcoming Transfers table
        And Verify ascending sorting for To on Upcoming Transfers table
        And Verify descending sorting for FROM on Upcoming Transfers table
        And Verify descending sorting for Next Transfer on Upcoming Transfers table
        And Verify ascending sorting for Amount on Upcoming Transfers table

    @CDB_SAN_AccountTrf_UpcomingTrf_0003
    Scenario: Verify Sorting for Frequency Column
      And Verify descending sorting for Frequency on Upcoming Transfers table