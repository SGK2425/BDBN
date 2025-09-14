@Web-Regression-BillPayment-LOC-EveryDay-NoEnding @BDBN-1213 @BDBN-1212 @BDBN-1214 @BDBN-2765 @BDBN-1119 @BDBN-3701
@BDBN-1799 @BDBN-3846 @BDBN-4727 @BDBN-10208 @BDBN-11311
Feature: CDB - Web - Regression - BillPayment - LOC - EveryDay - NoEnding

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Init Pay Bill
        And BOS - Bill Payment : Get schedule payment List
        And Cancel Scheduled Bill Payments from BOS with Every Day Frequency and Default Amount
        And Get the list of existing payees for the customer from BOS API
        And BOS - Check and Add "4" Payees
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
      Then Verify Tabs on Bill Payments screen

    @BillPay005
    Scenario: Schedule Every Day with No Ending Bill Payment
      Given Verify Bill Payment TakeOver is not Open and reset the Data Object
        And Select "4" index Payee on Bill payment
        And Verify Bill Payment Step 1 TakeOver
        And Select "0" index LOC FROM Account on Bill Payment
        And Enter Default Amount on Bill Payment
        And Select frequency Every Day on Bill Payment
        And Select "5" Days Future Date on Bill payment
        And Select No Ending on Bill Payments
        And Click On Bill Payment Primary Button
      When Verify Step 2 on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify Recurring Bill Payment Step 3
        And Click on 'All Done' Button on Bill Payment Step-3 Page

    @BillPayEDIT002
    Scenario: EDIT Every Day transfer with No ending to with Number of Transfers
      Given Navigate to Upcoming Payments table and wait/retry for it to load
        And Search and click on 'Details' for one pending Upcoming Payment
        And Verify Upcoming Payment Details
      When Click on Edit Payment Link on Details page
        And Verify original values on Edit Payments Step-1
        And Verify Payment Ending on EDIT Step 1 Bill Payment
        And Enter default updated payment Amount on Edit Payments Page
        And Select frequency Once a Year on Edit Bill Payments Page
        And Select "15" Days Future Date on EDIT Bill payment
        And Select Number of Payments Radio button
        And Enter "3" Number of Payments on Edit Bill Payment
        And Click On Bill Payment Primary Button
        And Verify Step 2 on EDIT Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify Recurring Bill Payment EDIT Step 3
        And Click On Bill Payment Primary Button

    @CancelPayment002
    Scenario: Verify Daily with no ending bill payment and cancel every day with number of transfers bill payment
      Given Verify Upcoming Payment Details
        And Verify Payment Ending for pending transaction on Details page
      When Click on Cancel Upcoming Payments on details page
      Then Verify Cancel upcoming payments confirmation Banner
        And Click Cancel on cancel upcoming payment confirmation banner
        And Verify snack bar alert is seen
        And Verify Cancelled Payment is not seen in Upcoming Payments table

    Scenario: Clean-up Bill payment in Case UI step unsuccessful
     Then Cancel Scheduled Bill Payments from BOS in case UI unsuccessful