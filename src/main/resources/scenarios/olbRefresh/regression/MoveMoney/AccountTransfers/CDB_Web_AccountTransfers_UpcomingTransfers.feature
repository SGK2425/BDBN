@Web-Regression-UpcomingTransfers @Web-Regression-UpcomingTransfers-SB @BDBN-769 @BDBN-788
Feature: CDB - Web - Regression - Account Transfers - Upcoming Transfers

    Scenario: Pre-Condition - Login - Upcoming Transfers
      Given BOS - Pre-Condition: Make few Scheduled Account Transfers if Upcoming Transfer History is Empty
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load

    @UpcomingTrf0001
    Scenario: Verify Sorting for Upcoming Transfer Table
      Given Navigate to Upcoming Transfer table and wait/retry for it to load
      When Verify Columns on Upcoming Transfer table
      Then Verify Default sorting for Upcoming Transfers table

    @UpcomingTrf0003
    Scenario: Verify Sorting for Frequency Column
      Given Verify descending sorting for Frequency on Upcoming Transfers table
      Then Verify ascending sorting for Frequency on Upcoming Transfers table

    @UpcomingTrf0004
    Scenario: Verify Sorting for TO Column
      And Verify ascending sorting for To on Upcoming Transfers table
      And Verify descending sorting for To on Upcoming Transfers table

    @UpcomingTrf0005
    Scenario: Verify Sorting for FROM Column
      And Verify descending sorting for FROM on Upcoming Transfers table
      And Verify ascending sorting for FROM on Upcoming Transfers table

    @UpcomingTrf0006
    Scenario: Verify Sorting for Next Transfer Column
      And Verify descending sorting for Next Transfer on Upcoming Transfers table
      And Verify ascending sorting for Next Transfer on Upcoming Transfers table

    @UpcomingTrf0007
    Scenario: Verify Sorting for Amount Column
      And Verify descending sorting for Amount on Upcoming Transfers table
      And Verify ascending sorting for Amount on Upcoming Transfers table

