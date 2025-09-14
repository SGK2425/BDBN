@Web-Regression-BillPayment-EDIT-ErrorFlow @BDBN-1588 @BDBN-3846 @BDBN-4727 @BDBN-4210 @BDBN-10208 @BDBN-11311
Feature: CDB - Web - Regression - BillPayment - EDIT Details - Error Flow

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Init Pay Bill
        And BOS - Bill Payment : Get schedule payment List
        And Cancel Scheduled Bill Payments from BOS with Every2Week Frequency and Default Amount
        And Get the list of existing payees for the customer from BOS API
        And BOS - Check and Add "5" Payees
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
      Then Verify Tabs on Bill Payments screen

    Scenario: Schedule Every 2 Week with an END Date Bill Payment
      Given Verify Bill Payment TakeOver is not Open and reset the Data Object
        And Select "5" index Payee on Bill payment
        And Verify Bill Payment Step 1 TakeOver
        And Select "0" index FROM Account on Bill Payment
        And Enter Default Amount on Bill Payment
        And Select frequency Every 2 Week on Bill Payment
        And Select "10" Days Future Date on Bill payment
        And Select End Date Radio on Bill Payment
        And Select "20" Days future End Transfer Date on Bill Payment
        And Click On Bill Payment Primary Button
      When Verify Step 2 on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify Recurring Bill Payment Step 3
        And Click on 'All Done' Button on Bill Payment Step-3 Page

    Scenario: Verify Every 2 Week Payment with an End Date
      Given Navigate to Upcoming Payments table and wait/retry for it to load
        And Search and click on 'Details' for one pending Upcoming Payment
        And Verify Upcoming Payment Details
      When Click on Edit Payment Link on Details page
        And Verify original values on Edit Payments Step-1
        And Verify Payment Ending on EDIT Step 1 Bill Payment

    @BillPayErr0018
    Scenario: Bill Payment Negative Scenario - Check Mandatory Amount - Inline Error
      Given Clear amount field on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Mandatory Bill Payment Amount Inline Error

    @BillPayErr018
    Scenario: Bill Payment Negative Scenario - Alphanumeric Amount Inline Error
      Given Enter Alphanumeric Amount on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Invalid Amount InLine Error On Bill Payment

    @BillPayErr019
    Scenario: Bill Payment Negative Scenario - Max Amount Inline Error
      Given Enter Max Amount on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Max Amount InLine Error on Bill Payment
        And Enter Default Amount on Bill Payment

    @BillPayErr020
    Scenario: EDIT negative scenario - Payment Date mandatory/invalid Error
      Given Clear Date field on Bill Payment
        And Enter Alphanumeric Payment Date on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify Invalid Date Format Inline Error on Bill Payment

    @BillPayErr031
    Scenario: EDIT negative scenario - 30 year in Future on next Bill Payment Error
      Given Enter greater than 30 yr Payment Date on Bill Payment
      Given Select No Ending on Bill Payments
      When Click On Bill Payment Primary Button
      Then Verify Payment Date greater than 30 yr Error
        And Clear Date field on Bill Payment

    @BillPayErr032
    Scenario: EDIT negative scenario - Todays next Payment Date on Bill Payment Error
      Given Enter today on first Payment Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify next payment Date cannot be today or past Error
        And Clear Date field on Bill Payment

    @BillPayErr021
    Scenario: EDIT negative scenario - Invalid Payment END Date Error
      Given Select "10" Days Future Date on EDIT Bill payment
        And Clear END Date field on Bill Payment Page
        And Verify Mandatory End Date Inline Error On Bill Payment
        And Enter "5" Days End Payment Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Invalid End Date Inline Error on EDIT Bill Payment
        And Verify next Payment Date should be after End Date InLine Error on Bill Payment

    @BillPayErr022
    Scenario: EDIT negative scenario - Alphanumeric Payment END Date Error
      Given Clear END Date field on Bill Payment Page
        And Enter Alphanumeric End Transfer Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Invalid Date Format End Date Inline Error on Bill Payment

    @BillPayErr033
    Scenario: Bill Payment Scenario - End Date greater than 30 yr
      Given Enter greater than 30 yr Payment End Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Payment End Date greater than 30 yr Error
        And Clear END Date field on Bill Payment Page

    @BillPayErr023
    Scenario: EDIT negative scenario - Mandatory Number of Payments Error
      Given Select "20" Days future End Transfer Date on Bill Payment
        And Select Number of Payments Radio button
      When Click On Bill Payment Primary Button
      Then Verify To Mandatory Number of Payments Inline Error on Bill Payments

    @BillPayErr024
    Scenario: EDIT negative scenario - 1 Number of Payment - Inline Error
      Given Enter "1" Number of Payments on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify To Invalid Number of Payments Inline Error

    @BillPayErr025
    Scenario: EDIT negative scenario - 0 Number of Payment - Inline Error
      Given Enter "0" Number of Payments on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify To Invalid Number of Payments Inline Error

    @BillPayErr026
    Scenario: EDIT negative scenario - Alphanumeric Number of Payments - Inline Error
      Given Enter "AB" Number of Payments on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify To Mandatory Number of Payments Inline Error on Bill Payments

    Scenario: EXIT the TakeOver
      Given Select "10" Days Future Date on EDIT Bill payment
        And Select End Date Radio on Bill Payment
        And Select "20" Days future End Transfer Date on Edit Bill Payment
        And Click On EXIT Button on Bill Payment TakeOver
      When Click On LEAVE Button on Bill Payment TakeOver

    @CancelPayment002
    Scenario: Verify Weekly with EndDate bill payment and cancel the bill payment
      Given Verify Upcoming Payment Details
        And Verify Payment Ending for pending transaction on Details page
      When Click on Cancel Upcoming Payments on details page
      Then Verify Cancel upcoming payments confirmation Banner
        And Click Cancel on cancel upcoming payment confirmation banner
        And Verify snack bar alert is seen
        And Verify Cancelled Payment is not seen in Upcoming Payments table

    Scenario: Clean-up Bill payment in Case UI step unsuccessful
     Then Cancel Scheduled Bill Payments from BOS in case UI unsuccessful