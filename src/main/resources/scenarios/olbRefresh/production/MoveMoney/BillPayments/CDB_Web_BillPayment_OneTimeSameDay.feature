@Web-Prod-BillPayment-OneTime-SameDay

Feature: CDB - Web - Prod - BillPayment - One Time Same Day

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Bill Payment : Init Pay Bill
        And BOS - Bill Payment : Get Bill Payment History
        And Cancel Existing Bill Payments from BOS with Once Frequency and Default Amount
        And Get the list of existing payees for the customer from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
      Then Verify Tabs on Bill Payments screen

  Scenario: Verify Bill Payment Tab - Make a Payment Tab
    Given Click on Payment Activity Tab on Bill Payments screen
    Then Click on Make a Payment Tab on Bill Payments screen
      And Verify Additional Info Card on Make a Payment Tab

  Scenario: Verify Bill Payment Tab - Payee Card and Payee List Verification
    Given Get the list of existing payees for the customer from BOS API
    Then Verify Payees on Make a Payment Tab

  Scenario: Verify Bill Payment Tab - Make A Payment Tab verification
    Then Verify Add a Payee CARD on Make a Payment Tab

  Scenario: Verify your recent payments
    Given Verify Recent Payments is seen on Bill Payments screen
    Then Verify Payment History Table Loads when click on Full Payment History Link

    Scenario: One Time Bill Payment for same day - EDIT on Step2
      Given Click on Make a Payment Tab on Bill Payments screen
        And Verify Bill Payment TakeOver is not Open and reset the Data Object
        And Select "0" index Payee on Bill payment
        And Verify Bill Payment Step 1 TakeOver
        And Select "0" index FROM Account on Bill Payment
        And Enter Default Amount on Bill Payment
        And Select frequency Once on Bill Payment
        And Select Today's Date on Bill Payment
      When Click On Bill Payment Primary Button
        And Verify Step 2 on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify SameDay Payment Step 3 on Bill Payment
        And Click on 'All Done' Button on Bill Payment Step-3 Page

    Scenario: Verify OneTime SameDay bill payment and cancel one time Same Day bill payment
      Given Verify Tabs on Bill Payments screen
      When Navigate to Payment History table and wait/retry for it to load
      Then Cancel all created payment from Payment History

    Scenario: Clean-up Bill payment in Case UI step unsuccessful
      Then Cancel Existing Bill Payments from BOS in case UI unsuccessful