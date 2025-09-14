@Web-Prod-BillPayment-EverySixMonths-NumberOfTransfers

Feature: CDB - Web - Prod - BillPayment - EveryWeek - EndDate

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Init Pay Bill
        And BOS - Bill Payment : Get schedule payment List
        And Cancel Scheduled Bill Payments from BOS with Every Six Months Frequency and Default Amount
        And Get the list of existing payees for the customer from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
      Then Verify Tabs on Bill Payments screen

    Scenario: Schedule Every Six Months with Number of Payments Bill Payment
      Given Verify Bill Payment TakeOver is not Open and reset the Data Object
        And Select "1" index Payee on Bill payment
        And Select "0" index FROM Account on Bill Payment
        And Enter Default Amount on Bill Payment
        And Select frequency Every Six Months on Bill Payment
        And Enter "2" Days Future Date on Bill payment
        And Verify payment sent last day of the month txt
        And Select Number of Payments Radio button
        And Enter "3" Number of Payments on Bill Payment
        And Click On Bill Payment Primary Button
      When Verify Step 2 on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify Recurring Bill Payment Step 3
        And Click on 'All Done' Button on Bill Payment Step-3 Page

    Scenario: Every six months payments with Number of payments to End Date
      Given Navigate to Upcoming Payments table and wait/retry for it to load
        And Search and click on 'Details' for one pending Upcoming Payment
        And Verify Upcoming Payment Details
      When Click on Edit Payment Link on Details page
        And Verify original values on Edit Payments Step-1
        And Verify Payment Ending on EDIT Step 1 Bill Payment
        And Enter default updated payment Amount on Edit Payments Page
        And Select frequency Every 3 Months on Edit Payment Page
        And Select "15" Days Future Date on EDIT Bill payment
        And Select End Date Radio on Bill Payment
        And Select "20" Days future End Transfer Date on Edit Bill Payment
        And Click On Bill Payment Primary Button
        And Verify Step 2 on EDIT Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify Recurring Bill Payment EDIT Step 3
        And Click On Bill Payment Primary Button

    Scenario: Verify BiYearly bill payment and cancel bi monthly with number of payments bill payment
      Given Verify Upcoming Payment Details
        And Verify Payment Ending for pending transaction on Details page
      When Click on Cancel Upcoming Payments on details page
      Then Verify Cancel upcoming payments confirmation Banner
        And Click Cancel on cancel upcoming payment confirmation banner
        And Verify snack bar alert is seen
        And Verify Cancelled Payment is not seen in Upcoming Payments table

    Scenario: Clean-up Bill payment in Case UI step unsuccessful
     Then Cancel Scheduled Bill Payments from BOS in case UI unsuccessful