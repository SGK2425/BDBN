@Web-Regression-BillPayment-ErrorFlow @BDBN-1380 @BDBN-3815 @BDBN-10208
Feature: CDB - Web - Regression - BillPayment - ErrorFlow

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Init Pay Bill
        And BOS - Bill Payment : Get Bill Payment History
        And Cancel Existing Bill Payments from BOS with Once Frequency and Default Amount
        And Get the list of existing payees for the customer from BOS API
        And BOS - Check and Add "6" Payees
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
      Then Verify Tabs on Bill Payments screen

    @BillPayErr001
    Scenario: Bill Payment Negative Scenario - Check Mandatory From/Amount - Inline Error
      Given Verify Bill Payment TakeOver is not Open and reset the Data Object
        And Select "6" index Payee on Bill payment
        And Verify Bill Payment Step 1 TakeOver
      When Click On Bill Payment Primary Button
      Then Verify Mandatory Bill Payment Amount Inline Error
        And Verify Mandatory FROM Bill Payment Drop Down Inline Error

    @BillPayErr005
    Scenario: Bill Payment Negative Scenario - Alphanumeric Account Balance Amount Inline Error
      Given Enter Alphanumeric Amount on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Invalid Amount InLine Error On Bill Payment

    @BillPayErr002
    Scenario: Bill Payment Negative Scenario - Max Amount Inline Error
      Given Enter Max Amount on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Max Amount InLine Error on Bill Payment

    @BillPayErr003
    Scenario: Bill Payment Negative Scenario - More than Account Balance Amount Inline Error
      Given Select "0" index FROM Account on Bill Payment
        And Enter more than account Balance Amount on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify More than Account Balance Amount InLine Error on Bill Payment

    @BillPayErr004
    Scenario: Bill Payment Negative Scenario - Zero Account Balance Amount Inline Error
      Given Enter Zero Amount on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Zero Amount InLine Error On Bill Payment

    @BillPayErr006
    Scenario: Bill Payment Scenario - Start Date Max/Min check
      Given Enter Default Amount on Bill Payment
      When Select frequency Once on Bill Payment
      #Then Verify Date Max and Min Field Values On Bill Payment

    @BillPayErr007
    Scenario: Bill Payment Scenario - Start Date Mandatory Check
      Given Clear Date field on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Mandatory Date Inline Error on Bill Payment

    @BillPayErr008
    Scenario: Bill Payment Scenario - Invalid Date format
      Given Enter Alphanumeric Payment Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Invalid Date Format Inline Error on Bill Payment
        And Clear Date field on Bill Payment

    @BillPayErr027
    Scenario: Bill Payment Scenario - Past Date on Bill Payment Error
      Given Enter past Payment Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Past Date InLine Error for payment Date
        And Clear Date field on Bill Payment

    @BillPayErr028
    Scenario: Bill Payment Scenario - 30 year in Future on Bill Payment Error
      Given Enter greater than 30 yr Payment Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Payment Date greater than 30 yr Error
        And Clear Date field on Bill Payment

    @BillPayErr009
    Scenario: Bill Payment Scenario - First Start Date Mandatory Check
      Given Select frequency Every Week on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Mandatory First Payment Date Inline Error

    @BillPayErr029
    Scenario: Bill Payment Scenario - Todays First Payment Date on Bill Payment Error
      Given Select frequency Every Week on Bill Payment
        And Enter today on first Payment Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify First payment Date cannot be today or past Error
        And Clear Date field on Bill Payment

    @BillPayErr030
    Scenario: Bill Payment Scenario - 30 year in Future on First Bill Payment Error
      Given Select frequency Every Week on Bill Payment
        And Enter greater than 30 yr Payment Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Payment Date greater than 30 yr Error
        And Clear Date field on Bill Payment

    @BillPayErr010
    Scenario: Bill Payment Scenario - End Date Mandatory Check
      Given Select End Date Radio on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Mandatory End Date Inline Error On Bill Payment

    @BillPayErr011
    Scenario: Bill Payment Scenario - End Date before start Date Error
      Given Select "10" Days Future Date on Bill payment
        And Enter "5" Days End Payment Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Invalid End Date Inline Error on Bill Payment
        And Verify First Payment Date should be after End Date InLine Error on Bill Payment

    @BillPayErr012
    Scenario: Bill Payment Scenario - AlphaNumeric End Date
      Given Enter Alphanumeric End Transfer Date on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify Invalid Date Format End Date Inline Error on Bill Payment
        And Clear END Date field on Bill Payment Page

    @BillPayErr031
    Scenario: Bill Payment Scenario - End Date greater than 30 yr
      Given Enter greater than 30 yr Payment End Date on Bill Payment
        When Click On Bill Payment Primary Button
      Then Verify Payment End Date greater than 30 yr Error
        And Clear END Date field on Bill Payment Page

    @BillPayErr013
    Scenario: Bill Payment Scenario - Mandatory number of Payments
      Given Select Number of Payments Radio button
      When Click On Bill Payment Primary Button
      Then Verify To Mandatory Number of Payments Inline Error on Bill Payments

    @BillPayErr014
    Scenario: Bill Payment Scenario - "1" Invalid number of Payments
      Given Enter "1" Number of Payments on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify To Invalid Number of Payments Inline Error

    @BillPayErr015
    Scenario: Bill Payment Scenario - "0" Invalid number of Payments
      Given Enter "0" Number of Payments on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify To Invalid Number of Payments Inline Error

    @BillPayErr016
    Scenario: Bill Payment Scenario - "AB" Invalid number of Payments
      Given Enter "AB" Number of Payments on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify To Mandatory Number of Payments Inline Error on Bill Payments

    @BillPayErr017
    Scenario: Bill Payment Scenario - "E" Invalid number of Payments
      Given Enter "E" Number of Payments on Bill Payment
      When Click On Bill Payment Primary Button
      Then Verify To Mandatory Number of Payments Inline Error on Bill Payments