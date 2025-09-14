@Web-Regression-BillPayment-BA-EveryWeek-EndDate @BDBN-1213 @BDBN-1212 @BDBN-1214 @BDBN-2765 @BDBN-1119 @BDBN-3846 @BDBN-6994
@BDBN-5632 @BDBN-4727 @BDBN-10208 @BDBN-11311
Feature: CDB - Web - Regression - BillPayment - BA -EveryWeek - EndDate

    @BillPay003a
    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Init Pay Bill
        And BOS - Bill Payment : Get schedule payment List
        And Get the list of existing payees for the customer from BOS API
        And Cancel Scheduled Bill Payments from BOS with EveryWeek Frequency and Default Amount
        And BOS - Entitlements - Bank Entitlements Success message
        And BOS - Check and Add "2" Payees
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
      Then User Click on Bank account with enabled Bill Payment link on Account Summary Page
        And Wait For Account Details Screen to Load

    @BillPay003
    Scenario: Schedule Every Week with an END Date Bill Payment
      Given Verify and click on Bill Payment link on overview page
        And Verify Bill Payment TakeOver is Open and from account is preselected with Bill Pay from overview values
        And Select "2" index Payee from drop down on Bill payment takeover
        And Verify Bill Payment Step 1 TakeOver
        And Enter Default Amount on Bill Payment
        And Select frequency Every Week on Bill Payment
        And Select "10" Days Future Date on Bill payment
        And Select End Date Radio on Bill Payment
        And Select "20" Days future End Transfer Date on Bill Payment
        And Click On Bill Payment Primary Button
      When Verify Step 2 on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify Recurring Bill Payment Step 3
        And Click on 'All Done' Button on Bill Payment Step-3 Page

    @BillPayEDIT003
    Scenario: EDIT Every Week Payment with an End Date to No ENDING
      Given Navigate to Upcoming Payments table and wait/retry for it to load
        And Search and click on 'Details' for one pending Upcoming Payment
        And Verify Upcoming Payment Details
      When Click on Edit Payment Link on Details page
        And Verify original values on Edit Payments Step-1
        And Verify Payment Ending on EDIT Step 1 Bill Payment
        And Enter default updated payment Amount on Edit Payments Page
        And Select frequency Every 2 Months on Edit Payment Page
        And Select "15" Days Future Date on EDIT Bill payment
        And Select No Ending on Edit Bill Payment
        And Click On Bill Payment Primary Button
        And Verify Step 2 on EDIT Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify Recurring Bill Payment EDIT Step 3
        And Click On Bill Payment Primary Button

    @CancelPayment002
    Scenario: Verify Weekly with EndDate bill payment and cancel every week no ending bill payment
      Given Verify Upcoming Payment Details
        And Verify Payment Ending for pending transaction on Details page
      When Click on Cancel Upcoming Payments on details page
      Then Verify Cancel upcoming payments confirmation Banner
        And Click Cancel on cancel upcoming payment confirmation banner
        And Verify snack bar alert is seen
        And Verify Cancelled Payment is not seen in Upcoming Payments table

    Scenario: Clean-up Bill payment in Case UI step unsuccessful
     Then Cancel Scheduled Bill Payments from BOS in case UI unsuccessful