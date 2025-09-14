@Web-Regression-BillPayment-Add-Payee @BDBN-3484 @BDBN-1318 @BDBN-1254 @BDBN-3470 @BDBN-3850 @BDBN-11376 @BDBN-11387

Feature: CDB - Web - Regression - Bill Payment - Add Payee

  Scenario: Pre-Condition - Login with Card - Landing Page
    Given BOS - Sign In : Verify Credential and Authenticate
    And Delete CRA Payee if Already Exists
    And Get the list of existing payees for the customer from BOS API
    And BOS - Check and Add "6" Payees
    And Launch app and Verify Home Screen
    And Verify Bill Payment TakeOver is not Open and reset the Data Object
    And Login customer with card number
    When Wait For Account Summary Screen to Load
    And Click on Bill Payments Link

    @AddPayee007
    Scenario: Payee DropDown list verification
      Given Reset the payee Data Object
        And Select "6" index Payee on Bill payment
        And Verify All Payee in Payee Drop Down List
      When Select Choose A Payee in Payee Drop Down List
      Then Verify Payee Mandatory Error
        And Click On EXIT Button on Bill Payment TakeOver
        And Click On LEAVE Button on Bill Payment TakeOver

    @AddPayee001
    Scenario: Verify Bill Payment Tab - Add Payee Modal Verification
      Given Verify Tabs on Bill Payments screen
      When Click on Add Payee Link
      Then Verify Add Payee Takeover

    @AddPayee002 @AddPayee003
    Scenario: Verify Predictive Search with 2 criteria
      Given BOS - Sign In : Verify Credential and Authenticate
      And Enter "rog mis" string on Search Payee
      When Verify Predictive Search Results

    @AddPayee004
    Scenario: Verify Predictive Search with Delete last 2 characters
      Given Clear "2" character from End on Search Payee Input Box
      When Verify Predictive Search Results
      Then Clear Predictive Search InputBox

    @AddPayee005
    Scenario: Add CRA Revenue Tax Installment Payee
      Given Enter CRA Revenue Tax Instalment on Search Payee
        And Verify Predictive Search Results with no match count
      When Select Searched Payee
        And Enter Fake SIN Number for CRA Payee
        And Enter Payee Nick Name
        And Click on Add Payee Button and verify snack bar alert
      Then Verify Newly Added Payee

    @ADDPAYERR004
    Scenario: Duplicate - Payee Error
      Given Click on Add Payee Link
        And Enter CRA Revenue Tax Instalment on Search Payee
        And Verify Predictive Search Results with no match count
      When Select Searched Payee
        And Enter Fake SIN Number for CRA Payee
        And Click On Add Payee Button On Takeover
      Then Verify Duplicate Payee Banner Alert
        And Click on 'Cancel' Button on Add Payee takeover
        And Click on 'Leave' Button on Exit Add Payee banner

    @ADDPAYERR001
    Scenario: Add Payee mandatory account Number In line error
      Given Verify Bill Payment TakeOver is not Open and reset the Data Object
        And Click on Add Payee Link
      When Enter "ROGERS CABLE TV" string on Search Payee
        And Verify Predictive Search Results with no match count
        And Select Searched Payee
        And Click On Add Payee Button On Takeover
      Then Verify mandatory inline Account Number error

    @ADDPAYERR002
    Scenario: Add Payee invalid account Number In line error
      Given Enter Invalid account Number on Add Payee
      When Click On Add Payee Button On Takeover
      Then Verify Invalid Account Number inline error

    @ADDPAYERR002
    Scenario: Add Payee single digit account Number In line error
      Given Enter Single Digit account Number on Add Payee Screen
      When Click On Add Payee Button On Takeover
      Then Verify Invalid Account Number inline error

   @ADDPAYERR003
    Scenario: Invalid Payee nick name inline error
      Given Enter Fake Account Number
        And Enter invalid payee Nick Name on Add Payee Takeover
      When Click On Add Payee Button On Takeover
      Then Verify invalid payee Nick Name Inline Error on Add Payee Takeover

    @ADDPAYERR003
    Scenario: Duplicate Payee nick name banner error
      Given Enter Fake Account Number
        And Enter duplicate payee Nick Name on Add Payee Takeover
      When Click On Add Payee Button On Takeover
      Then Verify Duplicate Payee NickName Alert
        And Click on 'Cancel' Button on Add Payee takeover
        And Click on 'Leave' Button on Exit Add Payee banner

    Scenario: Delete CRA payee
      Given BOS - Sign In : Verify Credential and Authenticate
      Then Delete CRA Payee if Already Exists

    @ADDPAY006
    Scenario: Add BellOne Payee Successfully
      Given Delete BellOne Payee if Already Exists
        And Click on Add Payee Link
        And Enter BellOne Payee on Search Payee
      When Select Searched Payee
        And Enter Fake BelLOne Number for Payee
        And Enter Payee Nick Name
        And Click on Add Payee Button and verify snack bar alert
      Then Verify Newly Added Payee