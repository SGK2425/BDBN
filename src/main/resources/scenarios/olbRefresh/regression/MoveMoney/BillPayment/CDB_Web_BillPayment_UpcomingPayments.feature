@Web-Regression-UpcomingBillPayment @BDBN-1065 @BDBN-4727

Feature: CDB - Web - Regression - Bill Payment - Upcoming Payments

    Scenario: Pre-Condition - Login with Card - Upcoming Payments
      Given BOS - Pre-Condition: Make few Scheduled Bill Payment if Upcoming Payments is Empty
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load

    @UpcomingPayment001
    Scenario: Verify Sorting for Upcoming Payments Table
      Given Navigate to Upcoming Payments table and wait/retry for it to load
      When Verify Columns on Upcoming Payments table
      Then Verify Default sorting for Upcoming Payments table

    @UpcomingPayment002
    Scenario: Verify Amount Column Sorting for Upcoming Payments Table
      And Verify ascending sorting for Amount on Upcoming Payments table
      And Verify descending sorting for Amount on Upcoming Payments table

    @UpcomingPayment004
    Scenario: Verify Frequency Column Sorting for Upcoming Payments Table
      And Verify ascending sorting for Frequency on Upcoming Payments table
      And Verify descending sorting for Frequency on Upcoming Payments table

    @UpcomingPayment005
    Scenario: Verify Next Transfer Column Sorting for Upcoming Payments Table
      And Verify ascending sorting for Next Transfer on Upcoming Payments table
      And Verify descending sorting for Next Transfer on Upcoming Payments table

    @UpcomingPayment006
    Scenario: Verify Payee Column Sorting for Upcoming Payments Table
      And Verify ascending sorting for Payee on Upcoming Payments table
      And Verify descending sorting for Payee on Upcoming Payments table

    @UpcomingPayment007
    Scenario: Verify FROM Column Sorting for Upcoming Payments Table
      And Verify ascending sorting for FROM on Upcoming Payments table
      And Verify descending sorting for FROM on Upcoming Payments table

    @UpcomingPayment003
    Scenario: Verify Data for Upcoming Payments Table
      Given Verify Upcoming Payments table data with the API response