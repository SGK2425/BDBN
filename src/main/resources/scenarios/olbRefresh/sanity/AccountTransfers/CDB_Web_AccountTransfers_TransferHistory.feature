@Web-Sanity-TransferHistory @BDBN-151 @BDBN-1967
Feature: CDB - Web - Sanity - Account Transfers - TransferHistory

    @CDB_SAN_AccountTrf_TrfHist_0001
    Scenario: Pre-Condition - Login with Card - Transfer History
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load

    @CDB_SAN_AccountTrf_TrfHist_0002
    Scenario: Verify Sorting for Transfer History Table
      Given Navigate to Transfer History table and wait/retry for it to load
      When Verify Columns on Transfer History table
      Then Wait for Transfer History Table to load
        And Verify Default sorting for Transfer History table
        And Verify ascending sorting for To on Transfer History table
        And Verify descending sorting for Amount on Transfer History table

    @CDB_SAN_AccountTrf_TrfHist_0003
    Scenario: Verify 3 Month Filtering Retained Transfer History Table
      Given Wait for Transfer History page to load
      When Select "3" Filter on Transfer History table
      Then Verify Filter on Transfer History table
        And Click on Upcoming Transfers tab
        And Click on Transfer History tab
        And Verify Filter on Transfer History table