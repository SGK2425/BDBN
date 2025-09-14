@Web-Sanity-BillPayment

Feature: CDB - Web - Sanity - Bill Payment - Landing Page

    @CDB_SAN_BillPayment_LP_0001
    Scenario: Pre-Condition - Login with Card - Bill Payment Landing Page
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Get Bill Payment History
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link

    @CDB_SAN_BillPayment_LP_0002
    Scenario: Verify Bill Payment Tab - Make a Payment Tab
      Given Verify Tabs on Bill Payments screen
      When Click on Payment Activity Tab on Bill Payments screen
        And Click on Manage Payees Tab on Bill Payments screen
      Then Click on Make a Payment Tab on Bill Payments screen
        And Verify Additional Info Card on Make a Payment Tab

    @CDB_SAN_BillPayment_LP_0003
    Scenario: Verify Bill Payment Tab - Payee Card and Payee List Verification
      Given Get the list of existing payees for the customer from BOS API
      Then Verify Payees on Make a Payment Tab

    @CDB_SAN_BillPayment_LP_0004
    Scenario: Verify Bill Payment Tab - Make A Payment Tab verification
      Then Verify Add a Payee CARD on Make a Payment Tab

    @CDB_SAN_BillPayment_LP_0005
    Scenario: Verify your recent payments
      Given Verify Recent Payments is seen on Bill Payments screen
      Then Verify Payment History Table Loads when click on Full Payment History Link