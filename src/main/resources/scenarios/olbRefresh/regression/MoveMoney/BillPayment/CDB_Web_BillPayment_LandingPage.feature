@Web-Regression-BillPayment @BDBN-1407 @BDBN-2107 @BDBN-2105 @BDBN-1394 @BDBN-2106 @BDBN-3775 @BDBN-4872

Feature: CDB - Web - Regression - Bill Payment - Landing Page

    Scenario: Pre-Condition - Login with Card - Landing Page
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Init Pay Bill
        And BOS - Bill Payment : Get Bill Payment History
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link

    @BillPay001
    Scenario: Verify Bill Payment Tab - Make a Payment Tab
      Given Verify Tabs on Bill Payments screen
      When Click on Payment Activity Tab on Bill Payments screen
        And Click on Manage Payees Tab on Bill Payments screen
      Then Click on Make a Payment Tab on Bill Payments screen
        And Verify Additional Info Card on Make a Payment Tab

    @BillPay002
    Scenario: Verify Bill Payment Tab - Payee Card and Payee List Verification
      Given Get the list of existing payees for the customer from BOS API
      Then Verify Payees on Make a Payment Tab

    @BillPay003
    Scenario: Verify Bill Payment Tab - Make A Payment Tab verification
      Then Verify Add a Payee CARD on Make a Payment Tab

    @BillPay006
    Scenario: Verify your recent payments
      Given Verify Recent Payments is seen on Bill Payments screen
      Then Verify Payment History Table Loads when click on Full Payment History Link

    @BillPay007
    Scenario: Bill Payment retain payment date on frequency change
      Given Click on Make a Payment Tab on Bill Payments screen
        And Select "0" index Payee on Bill payment
        And Verify Bill Payment Step 1 TakeOver
        And Select "0" index FROM Account on Bill Payment
        And Enter Default Amount on Bill Payment
        And Select frequency Every Six Months on Bill Payment
        And Select "2" Days Future Date on Bill payment
      When Select frequency Every Week on Bill Payment
      Then Verify Bill Payment Date on Step 1
        And Select frequency Every Day on Bill Payment
        And Verify Bill Payment Date on Step 1
        And Click On EXIT Button on Bill Payment TakeOver
        And Click On LEAVE Button on Bill Payment TakeOver