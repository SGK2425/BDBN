@Web-Regression-eTransfer-Register @BDBN-1488 @BDBN-1498 @BDBN-9207

Feature: CDB - Web - Regression - eTransfers - Register

    Scenario: Pre-Condition - DeRegister for EMT if already registered
      Given CHS - EMT: De-Register a retail Debit card for EMT if already registered

    Scenario: Launch and Navigate to Interac E Transfer screen
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
      Then Click on Interac e-Transfers Link

    @RegisterEMT001
    Scenario: Verify Non Registered EMT Screen
      Then Verify Register EMT Landing Page

    @RegisterEMT002
    Scenario: Verify Register EMT TakeOver
      When Click on Register EMT Button
      Then Verify Register EMT TakeOver

    @RegisterEMT003
    Scenario: Verify mandatory email Inline Error
      When Click on Agree and Register Button on TakeOver
      Then Verify Mandatory email Address Inline Error for register EMT

    @RegisterEMT004
    Scenario: Verify email format invalid Inline Error
      Given Enter Invalid format email Address on register EMT
      Then Verify Invalid format email Address Inline Error on register EMT

    @RegisterEMT005
    Scenario: Verify email contains invalid character Inline Error
      Given Enter Invalid character email Address on register EMT
      Then Verify Invalid character email Address Inline Error on register EMT

    @RegisterEMT006
    Scenario: Verify more than max length email Inline Error
      Given Enter more than max length email Address for register EMT
      Then Verify max length email Address Inline Error for register EMT

    @RegisterEMT007
    Scenario: Exit form and verify Landing Page
      Given Click on Cancel Button on Register TakeOver
        And Click on Leave Button on Register Exit banner
      Then Verify Register EMT Landing Page

    @RegisterEMT008
    Scenario: Register for EMT
      Given Click on Register EMT Button
      When Verify Register EMT TakeOver
       And Enter random valid email Address on register EMT takeover
       And Click on Agree and Register Button on TakeOver
      Then Verify EMT Register confirmed modal

    @RegisterEMT009
    Scenario:Navigate to AutoDeposit form verify and Dismiss it
      Given Click on 'Setup AutoDeposit' on EMT Register confirmed modal
        And Verify snack bar alert is seen
        And Wait For AutoDeposit Form to Load
        And BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And Get Registered EMT Email Address
      Then Verify Autodeposit Registration form
        And Verify Email is Pre-Populated in Registration form
        And Click Cancel to Close Autodeposit Registration Form

    @RegisterEMT010
    Scenario:Verify Registered Email on Landing Page
      Given Verify Tabs on ETransfer screen
      When Click on Send or Request Money Tab on ETransfer
      Then Verify ETransfer Email Address on the Send or Request Money Tab
        And Verify Empty ETransfer Landing page

    Scenario: Clean-up - Delete the registered Email ID
      Given CHS - EMT: De-Register a retail Debit card for EMT if already registered
