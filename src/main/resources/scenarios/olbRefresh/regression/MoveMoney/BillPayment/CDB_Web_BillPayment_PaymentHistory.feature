@Web-Regression-BillPaymentHistory @BDBN-1058 @BDBN-4727

Feature: CDB - Web - Regression - Bill Payment - Payment History

    Scenario: Pre-Condition - Login with Card - Payment History
      Given BOS - Pre-Condition: Make few Bill Payment if Payment History is Empty
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load

    @PaymentHistory001
    Scenario: Verify Sorting for Payment History Table
        Given Navigate to Payment History table and wait/retry for it to load
        When Verify Columns on Payment History table
        Then Verify Default sorting for Payment History table

    @PaymentHistory002
    Scenario: Verify Sorting for Payee Column on Payment History Table
      And Verify ascending sorting for Payee on Payment History table
      And Verify descending sorting for Payee on Payment History table

    @PaymentHistory003
    Scenario: Verify Sorting for Amount Column on Payment History Table
      And Verify ascending sorting for Amount on Payment History table
      And Verify descending sorting for Amount on Payment History table

    @PaymentHistory004
    Scenario: Verify Sorting for Amount Column on Payment History Table
      And Verify ascending sorting for Date on Payment History table
      And Verify descending sorting for Date on Payment History table

    @PaymentHistory005
    Scenario: Verify Sorting for Type Column on Payment History Table
      And Verify ascending sorting for Type on Payment History table
      And Verify descending sorting for Type on Payment History table

    @PaymentHistory006
    Scenario: Verify Sorting for Satus Column on Payment History Table
      And Verify ascending sorting for Status on Payment History table
      And Verify descending sorting for Status on Payment History table