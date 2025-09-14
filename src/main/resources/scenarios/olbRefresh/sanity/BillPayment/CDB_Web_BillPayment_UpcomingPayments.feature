@Web-Sanity-UpcomingBillPayment

Feature: CDB - Web - Sanity - Bill Payment - Upcoming Payments

    @CDB_SAN_UpcomingBillPayment_0001
    Scenario: Pre-Condition - Login with Card - Upcoming Payments
      Given BOS - Pre-Condition: Make few Scheduled Bill Payment if Upcoming Payments is Empty
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load

    @CDB_SAN_UpcomingBillPayment_0002
    Scenario: Verify Sorting for Upcoming Payments Table
        Given Navigate to Upcoming Payments table and wait/retry for it to load
        When Verify Columns on Upcoming Payments table
        Then Verify Default sorting for Upcoming Payments table
          And Verify ascending sorting for Next Transfer on Upcoming Payments table
          And Verify descending sorting for Payee on Upcoming Payments table
          And Verify ascending sorting for FROM on Upcoming Payments table

    @CDB_SAN_UpcomingBillPayment_0003
    Scenario: Verify Amount Column Sorting for Upcoming Payments Table
        And Verify ascending sorting for Amount on Upcoming Payments table
        And Verify descending sorting for Amount on Upcoming Payments table

    @CDB_SAN_UpcomingBillPayment_0004
    Scenario: Verify Frequency Column Sorting for Upcoming Payments Table
      And Verify descending sorting for Frequency on Upcoming Payments table