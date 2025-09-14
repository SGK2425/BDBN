@Web-Prod-ManagePayee

Feature: CDB - Web - Prod - Bill Payment - Manage Payee

    Scenario: Pre-Condition - Login with Card - Manage Payee
      Given BOS - Sign In : Verify Credential and Authenticate
        And Get the list of existing payees for the customer from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
        And Click on Manage Payees Tab on Bill Payments screen

    Scenario: Verify Manage Payee Table columns
      Given Verify Columns on Manage Payee table

    Scenario: Verify Manage Payee Tab - Add Payee Modal Verification
      Given Click on Add Payee button on Manage Payee TAB
      Then Verify Add Payee Takeover

    Scenario: Verify Manage Payee Tab - Predictive Search
      Given Reset the payee Data Object
        And Enter BMO Nesbitt Burns Deposits and Regular Contributions Payee
        And Verify Predictive Search Results with no match count