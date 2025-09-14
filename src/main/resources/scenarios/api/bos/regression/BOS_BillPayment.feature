@BOS-BillPayment
Feature: BOS API - Bill Payments

    #InitBillPay
    Scenario: BOS API - Bill Payments - Init Pay Bill
      Given BOS - Sign In : Verify Credential and Authenticate
      Then BOS - Bill Payment : Init Pay Bill
        And BOS - Sign-In : Keep Alive

    #GetBillerList
    Scenario: BOS API - Bill Payments - Get Biller List
      Then BOS - Bill Payment : Get Biller List

    #GetAccountValidationRules
    Scenario: BOS API - Bill Payments - Get Account Validation Rules
      Given BOS - Bill Payment : Get Account Validation Rules

    #GetCustomerPayeeList
    Scenario: BOS API - Bill Payments - Get Customer Payee List
      Given BOS - Bill Payment : Get Customer Payee List

    Scenario: BOS API - Pre-condition - If Payee already exist then Delete it
      Given BOS - Bill Payment : Payee Exist - Delete

    #AddPayeeNonOTP
    Scenario: BOS API - Bill Payments - Add Payee Non OTP
      Then BOS - Bill Payment : Add Payee Non OTP

    #updatePayeeNonOTP
    Scenario: BOS API - Bill Payments - Update Payee Non OTP
      Then BOS - Bill Payment : Update Payee Non OTP

    #payBill
    Scenario: BOS API - Bill Payments - Pay Bill One Time
      Then BOS - Pay Bill : One time Bill Pay

    #getBillPaymentHistory
    Scenario: BOS API - Bill Payments - Get Bill Payment History and Verify
      Then BOS - Bill Payment : Get Bill Payment History
        And Get Payment History : Reference number present

    #cancelBillPayment
    Scenario: BOS API - Bill Payments - Cancel Bill Payment
      Then BOS - Bill Payment : Cancel Bill Payment

    Scenario: BOS API - Bill Payments - Init Pay Bill
      Then BOS - Bill Payment : Init Pay Bill

    #payBill - Recurring
    Scenario: BOS API - Bill Payments - Scheduled Recurring Bill Payment
      Then BOS - Pay Bill : Scheduled Recurring Bill Payment

    #getScheduledPaymentListV02
    Scenario: BOS API - Bill Payments - Get Schedule Payment List and Verify Recurring Payment
      Then BOS - Bill Payment : Get schedule payment List
        And Verify recurring reference number present in schedule payment list

     #updateScheduledPayment
    Scenario: BOS API - Bill Payments - Update Recurring Payment Schedule
      Then BOS - Bill Payment : Update Recurring Scheduled Payment

    #getScheduledPaymentListV02
    Scenario: BOS API - Bill Payments - Get Schedule Payment List and Verify Recurring Payment
      Then BOS - Bill Payment : Get schedule payment List
      And Verify recurring reference number present in schedule payment list

    #cancelScheduledPaymentsV02
    Scenario: BOS API - Bill Payments - Cancel Scheduled Recurring Payment
      Then BOS - Bill Payment : Cancel Scheduled Recurring Bill Payment

    #DeletePayee
    Scenario: BOS API - Bill Payments - Delete Payee
        Given BOS - Bill Payment : Get Customer Payee List
        When BOS - Bill Payment : Verify Payee Added
        Then BOS - Bill Payment : Delete Payee