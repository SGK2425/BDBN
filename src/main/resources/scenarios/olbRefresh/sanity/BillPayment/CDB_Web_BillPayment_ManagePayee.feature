@Web-Sanity-ManagePayee

Feature: CDB - Web - Regression - Bill Payment - Manage Payee

    @CDB_SAN_ManagePayee_0001
    Scenario: Pre-Condition - Login with Card - Manage Payee
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Delete new Manage Payee
        And Get the list of existing payees for the customer from BOS API
        And BOS - Check and Add "4" Payees
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
        And Click on Manage Payees Tab on Bill Payments screen

    @CDB_SAN_ManagePayee_0002
    Scenario: Verify Sorting for Manage Payee Table
      Given Verify Columns on Manage Payee table
      Then Verify Default sorting for Manage Payee table
        And Verify ascending sorting for Payee on Manage Payee table
        And Verify descending sorting for Account Number on Manage Payee table
        And Verify ascending sorting for NickName on Manage Payee table

    @CDB_SAN_ManagePayee_0003
    Scenario: Verify Manage Payee Tab - Add Payee Modal Verification
      Given Reset the payee Data Object
      When Click on Add Payee button on Manage Payee TAB
      Then Verify Add Payee Takeover

    @CDB_SAN_ManagePayee_0004
    Scenario: Verify Manage Payee Tab - Add BMO Nesbitt Payee
      Given Verify Bill Payment TakeOver is not Open and reset the Data Object
      When Enter BMO Nesbitt Burns Deposits and Regular Contributions Payee
        And Verify Predictive Search Results with no match count
        And Select Searched Payee
        And Enter Fake Account Number for Nesbitt Payee
        And Enter Payee Nick Name for Nesbitt Payee
        And Click on Add Payee Button and verify snack bar alert
      Then Search Added Payee on Manage Payee