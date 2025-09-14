@Web-Sanity-BillPayment-OneTime-SameDay
Feature: CDB - Web - Sanity - BillPayment - One Time Same Day

    @CDB_SAN_OneTime-SameDay_0001
    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Init Pay Bill
        And BOS - Bill Payment : Get Bill Payment History
        And Cancel Existing Bill Payments from BOS with Once Frequency and Default Amount
        And Get the list of existing payees for the customer from BOS API
        And BOS - Check and Add "1" Payees
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
      Then Verify Tabs on Bill Payments screen

    @CDB_SAN_OneTime-SameDay_0002
    Scenario: One Time Bill Payment for same day
      Given Verify Bill Payment TakeOver is not Open and reset the Data Object
        And Select "0" index Payee on Bill payment
        And Verify Bill Payment Step 1 TakeOver
        And Select "1" index FROM Account on Bill Payment
        And Enter Default Amount on Bill Payment
        And Select frequency Once on Bill Payment
        And Select Today's Date on Bill Payment
        And Click On Bill Payment Primary Button
      When Verify Step 2 on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify SameDay Payment Step 3 on Bill Payment
        And Verify From Account Balance Cards Based on BOS API
        And Click on 'All Done' Button on Bill Payment Step-3 Page

    @CDB_SAN_OneTime-SameDay_0003
    Scenario: Verify Once SameDay Bill Payment and Cancel the Bill Payment
      Given Verify Tabs on Bill Payments screen
        And Navigate to Payment History table and wait/retry for it to load
      When Search and click on 'Cancel' for one pending on Payment History
      Then Verify Cancel payments confirmation Banner
        And Click Cancel on cancel payment confirmation banner
        And Verify snack bar alert is seen
        And Verify Cancelled Payment is not seen in Payment History table

    @CDB_SAN_OneTime-SameDay_0004
    Scenario: Clean-up Bill payment in Case UI step unsuccessful
      Then Cancel Existing Bill Payments from BOS in case UI unsuccessful