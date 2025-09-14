@Web-Regression-BillPayment-OneTime-SameDay @BDBN-2584 @BDBN-1212 @BDBN-1213 @BDBN-1214 @BDBN-3701 @BDBN-3846
@BDBN-4727 @BDBN-10208 @BDBN-10015
Feature: CDB - Web - Regression - BillPayment - One Time Same Day

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Init Pay Bill
        And BOS - Bill Payment : Get Bill Payment History
        And Cancel Existing Bill Payments from BOS with Once Frequency and Default Amount
        And Get the list of existing payees for the customer from BOS API
        And BOS - Check and Add "8" Payees
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
      Then Verify Tabs on Bill Payments screen

    @BillPay001
    Scenario: One Time Bill Payment for same day - EDIT on Step2
      Given Verify Bill Payment TakeOver is not Open and reset the Data Object
        And Select "0" index Payee on Bill payment
        And Verify Bill Payment Step 1 TakeOver
        And Select "2" index FROM Account on Bill Payment
        And Enter Default Amount on Bill Payment
        And Select frequency Once on Bill Payment
        And Select Today's Date on Bill Payment
      When Click On Bill Payment Primary Button
        And Verify Step 2 on Bill Payment
        And Click EDIT on Bill Payment STEP-2
        And Verify values on Bill Payment Step 1 when EDIT click on STEP 2
        And Click On Bill Payment Primary Button
        And Verify Step 2 on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify SameDay Payment Step 3 on Bill Payment
#        And Verify From Account Balance Cards Based on BOS API
        And Click on 'Make another Payment' Button on Bill Payment Step-3 Page

    #Another Payment
    @BillPay001a
    Scenario: Make another One Time Bill Payment for same day
      Given Verify Bill Payment TakeOver is Open and from account is preselected with first payment values
        And Select "7" index Payee from drop down on Bill payment takeover
        And Verify Bill Payment Step 1 TakeOver
        And Enter Default Amount on Bill Payment
        And Select frequency Once on Bill Payment
        And Select Today's Date on Bill Payment
      When Click On Bill Payment Primary Button
        And Verify Step 2 on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify SameDay Payment Step 3 on Bill Payment
#        And Verify From Account Balance Cards Based on BOS API
        And Click on 'All Done' Button on Bill Payment Step-3 Page

    @CancelPayment001
    Scenario: Verify OneTime SameDay bill payment and cancel one time Same Day bill payment
#      Given Verify Tabs on Bill Payments screen
      When Navigate to Payment History table and wait/retry for it to load
      Then Cancel all created payment from Payment History

    Scenario: Clean-up Bill payment in Case UI step unsuccessful
      Then Cancel Existing Bill Payments from BOS in case UI unsuccessful