@Web-Regression-ManagePayee @BDBN-1409 @BDBN-1319 @BDBN-1320 @BDBN-1886 @BDBN-3850 @BDBN-9840
@BDBN-11376 @BDBN-7862

Feature: CDB - Web - Regression - Bill Payment - Manage Payee

    Scenario: Pre-Condition - Login with Card - Manage Payee
      Given BOS - Sign In : Verify Credential and Authenticate
        And Get the list of existing payees for the customer from BOS API
        And BOS - Check and Add "4" Payees
        And BOS - Delete new Manage Payee
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Bill Payments Link
        And Click on Manage Payees Tab on Bill Payments screen

    @MNGPAYEE001
    Scenario: Verify Sorting for Manage Payee Table
      Given Verify Columns on Manage Payee table
      Then Verify Default sorting for Manage Payee table
        And Verify descending sorting for Payee on Manage Payee table
        And Verify ascending sorting for Account Number on Manage Payee table
        And Verify descending sorting for Account Number on Manage Payee table
        And Verify ascending sorting for NickName on Manage Payee table
        And Verify descending sorting for NickName on Manage Payee table

    @MNGPAYEE005
    Scenario: Verify Manage Payee Tab - Payee Card and Payee List Verification
      Given Get the list of existing payees for the customer from BOS API
      Then Verify Payees on Manage Payee Tab

    @MNGPAYEE003 @MNGPAYEE002
    Scenario: Verify Manage Payee Tab - Add Payee Modal Verification
      Given Reset the payee Data Object
        And Click on Add Payee button on Manage Payee TAB
      Then Verify Add Payee Takeover

     @MNGPAYEE004
    Scenario: Verify Manage Payee Tab - Add BMO Nesbitt Payee
      Given Reset the payee Data Object
      When Enter BMO Nesbitt Burns Deposits and Regular Contributions Payee
        And Verify Predictive Search Results with no match count
        And Select Searched Payee
        And Enter Fake Account Number for Nesbitt Payee
        And Enter Payee Nick Name for Nesbitt Payee
        And Click on Add Payee Button and verify snack bar alert
      Then Search and click on 'Details' for Payee on Manage Payee

    #EDIT Payees
    @EDITPAYEE001
    Scenario: Verify EDIT Payee screen
      Given Verify Payees Details page
      When Click on EDIT button on Payees Details page
      Then Verify Edit Payee screen

    @EDITPAYEE002
    Scenario: Verify No Change Banner Alert
      When Click on Update Payee Button
      Then Verify Nothing Changed Banner Alert

    @EDITPAYEE003
    Scenario: EDIT Payee mandatory account Number In line error
      Given Clear account number input field
      When Click on Update Payee Button
      Then Verify mandatory inline Account Number error

    @EDITPAYEE004
    Scenario: EDIT Payee invalid account Number In line error
      Given Clear account number input field
        And Enter Invalid account Number
      When Click on Update Payee Button
      Then Verify Invalid Account Number inline error

    @EDITPAYEE005
    Scenario: EDIT Payee invalid account Number In line error
      Given Clear account number input field
        And Enter Single Digit account Number
      When Click on Update Payee Button
      Then Verify Invalid Account Number inline error

    @EDITPAYEE006
    Scenario: EDIT - Duplicate Payee nick name banner error
      Given Get the list of existing payees for the customer from BOS API
        And Clear account number input field
        And Update Fake Account Number for Nesbitt Payee
        And Enter duplicate payee Nick Name on EDIT Payee Screen
      When Click on Update Payee Button
      Then Verify Duplicate Payee NickName Alert

    @EDITPAYEE007
    Scenario: UPDATE Payee account Number and nick name
      Given Clear nick name input field
      When Click on Update Payee Button
        And Verify snack bar alert is seen
        And Click on 'Payee details' breadcrumb on Payees Details page
      Then Search and click on 'Details' for Payee on Manage Payee

    #Delete Payee Cases
    @DELETEPAYEE001
    Scenario: Click DELETE and Keep updated Payee account Number and nick name
      Given Verify Payees Details page
        And Click on Delete Payee on Payee Details
      When Verify Delete Payee Banner
      Then Click on Keep button on Delete Payee Banner
        And Verify Payees Details page

    @DELETEPAYEE002
    Scenario: Delete updated Payee account Number and nick name
      Given Click on Delete Payee on Payee Details
        And Verify Delete Payee Banner
      When Click on Delete button on Delete Payee Banner
      Then Verify snack bar alert is seen
        And Verify Deleted Payee not seen on Manage Payee