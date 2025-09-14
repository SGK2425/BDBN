@Web-Regression-TransferHistory @BDBN-151 @BDBN-1967
Feature: CDB - Web - Regression - Account Transfers - TransferHistory

    Scenario: Pre-Condition - Login with Card - Transfer History
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Account Transfers : Init Transfer
        And BOS - Account Transfers : Get Transfer History
      When Launch app and Verify Home Screen
        And Login customer with card number
      Then Wait For Account Summary Screen to Load

    @TrfHistory0001
    Scenario: Verify Sorting for Transfer History Table
      Given Navigate to Transfer History table and wait/retry for it to load
      When Verify Columns on Transfer History table
      Then Verify Default sorting for Transfer History table
        And Verify Default Filter on Transfer History table
        And Verify ascending sorting for Date on Transfer History table

    @TrfHistory0014
    Scenario: Search a random record and Verify its details on scheduled Transfer History Table
      Then Verify Random Account Transfer on scheduled Transfer History Table and Details Page
      And Verify Random Account Transfer on scheduled Transfer History Table and Details Page

    @TrfHistory0015
    Scenario: Search a invalid reference number record and Verify its details on scheduled Transfer History Table
      Then Verify Invalid Account Transfer on scheduled Transfer History Table and Details Page

    @TrfHistory0009
    Scenario: Verify To Column Sorting for Transfer History Table
      And Verify ascending sorting for To on Transfer History table
      And Verify descending sorting for To on Transfer History table

    @TrfHistory0010
    Scenario: Verify From Column Sorting for Transfer History Table
      And Verify ascending sorting for FROM on Transfer History table
      And Verify descending sorting for FROM on Transfer History table

    @TrfHistory0011
    Scenario: Verify Amount Column Sorting for Transfer History Table
      And Verify ascending sorting for Amount on Transfer History table
      And Verify descending sorting for Amount on Transfer History table

    @TrfHistory0012
    Scenario: Verify Type Column Sorting for Transfer History Table
      And Verify ascending sorting for Type on Transfer History table
      And Verify descending sorting for Type on Transfer History table

    @TrfHistory0013
    Scenario: Verify Ref Column Sorting for Transfer History Table
      And Verify ascending sorting for Ref on Transfer History table
      And Verify descending sorting for Ref on Transfer History table

    @TrfHistory0008
    Scenario: Verify 6 Month Filtering for Transfer History Table
      Given Wait for Transfer History page to load
      When Select "6" Filter on Transfer History table
      Then Verify Filter on Transfer History table
        And Click on Upcoming Transfers tab
        And Click on Transfer History tab
        And Verify Filter on Transfer History table

    @TrfHistory0007
    Scenario: Verify 5 Month Filtering for Transfer History Table
      Given Wait for Transfer History page to load
      When Select "5" Filter on Transfer History table
      Then Verify Filter on Transfer History table
        And Click on Upcoming Transfers tab
        And Click on Transfer History tab
        And Verify Filter on Transfer History table

    @TrfHistory0006
    Scenario: Verify 4 Month Filtering for Transfer History Table
      Given Wait for Transfer History page to load
      When Select "4" Filter on Transfer History table
      Then Verify Filter on Transfer History table
        And Click on Upcoming Transfers tab
        And Click on Transfer History tab
        And Verify Filter on Transfer History table

    @TrfHistory0002
    Scenario: Verify 3 Month Filtering for Transfer History Table
      Given Wait for Transfer History page to load
      When Select "3" Filter on Transfer History table
      Then Verify Filter on Transfer History table
        And Click on Upcoming Transfers tab
        And Click on Transfer History tab
        And Verify Filter on Transfer History table

    @TrfHistory0004
    Scenario: Verify 2 Month Filtering for Transfer History Table
      Given Wait for Transfer History page to load
      When Select "2" Filter on Transfer History table
      Then Verify Filter on Transfer History table
        And Click on Upcoming Transfers tab
        And Click on Transfer History tab
        And Verify Filter on Transfer History table

    @TrfHistory0005
    Scenario: Verify Filter is Reset on navigating to Make a transfer
      Given Wait for Transfer History page to load
      When Select "3" Filter on Transfer History table
      Then Verify Filter on Transfer History table
        And Click on Make a Transfer tab
        And Click on Transfer Activity tab
        And Verify Default Filter on Transfer History table

    @TrfHistory0009
    Scenario: Verify Filter menu Reset functionality
      Given Wait for Transfer History page to load
      When Select "3" Filter on Transfer History table
        And Verify Filter on Transfer History table
        And Reset Filter on Transfer History table
      Then Verify Default Filter on Transfer History table

    @TrfHistory0003
    Scenario: Verify 1 Month Filtering for Transfer History Table
      Given Wait for Transfer History page to load
      When Select "1" Filter on Transfer History table
      Then Verify Filter on Transfer History table
        And Click on Upcoming Transfers tab
        And Click on Transfer History tab
        And Verify Filter on Transfer History table