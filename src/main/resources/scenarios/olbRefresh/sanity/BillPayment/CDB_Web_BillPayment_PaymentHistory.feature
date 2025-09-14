@Web-Sanity-BillPaymentHistory

Feature: CDB - Web - Sanity - Bill Payment - Payment History

    @CDB_SAN_BillPaymentHistory_0001
    Scenario: Pre-Condition - Login with Card - Payment History
      Given BOS - Pre-Condition: Make few Bill Payment if Payment History is Empty
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load

    @CDB_SAN_BillPaymentHistory_0002
    Scenario: Verify Sorting for Payment History Table
        Given Navigate to Payment History table and wait/retry for it to load
        When Verify Columns on Payment History table
        Then Verify Default sorting for Payment History table
          And Verify ascending sorting for Payee on Payment History table
          And Verify descending sorting for Amount on Payment History table
          And Verify ascending sorting for Date on Payment History table
          And Verify descending sorting for Type on Payment History table
          And Verify ascending sorting for Status on Payment History table