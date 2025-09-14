@Web-Sanity-BillPayment-OneTime-Scheduled
Feature: CDB - Web - Regression - BillPayment - One Time - Scheduled

    @CDB_SAN_OneTime-Scheduled_0001
    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Init Pay Bill
        And BOS - Bill Payment : Get schedule payment List
        And Cancel Scheduled Bill Payments from BOS with Once Frequency and Default Amount
        And Get the list of existing payees for the customer from BOS API
        And BOS - Check and Add "2" Payees
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
      Then Verify Tabs on Bill Payments screen

    @CDB_SAN_OneTime-Scheduled_0002
    Scenario: Schedule One Time Bill Payment
      Given Verify Bill Payment TakeOver is not Open and reset the Data Object
        And Select "1" index Payee on Bill payment
        And Verify Bill Payment Step 1 TakeOver
        And Select "0" index FROM Account on Bill Payment
        And Enter Default Amount on Bill Payment
        And Select frequency Once on Bill Payment
        And Select "10" Days Future Date on Bill payment
        And Click On Bill Payment Primary Button
      When Verify Step 2 on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify SameDay Payment Step 3 on Bill Payment
        And Click on 'All Done' Button on Bill Payment Step-3 Page

    @CDB_SAN_OneTime-Scheduled_0003
    Scenario: Verify Once Scheduled Bill Payment and Cancel the Bill Payment
      Given Verify Tabs on Bill Payments screen
        And Navigate to Upcoming Payments table and wait/retry for it to load
        And Search and click on 'Details' for one pending Upcoming Payment
        And Verify Upcoming Payment Details
      When Click on Cancel Upcoming Payments on details page
      Then Verify Cancel upcoming payments confirmation Banner
        And Click Cancel on cancel upcoming payment confirmation banner
        And Verify snack bar alert is seen
        And Verify Cancelled Payment is not seen in Upcoming Payments table

    @CDB_SAN_OneTime-Scheduled_0004
    Scenario: Clean-up Bill payment in Case UI step unsuccessful
     Then Cancel Scheduled Bill Payments from BOS in case UI unsuccessful