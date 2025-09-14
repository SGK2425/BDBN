@Web-Sanity-eTransfer-LandingPage

Feature: CDB - Web - Sanity - eTransfers - Landing Page

    @CDB_SAN_eTransfer_LandingPage_0001
    Scenario: Pre-Condition - Login with E-Transfer Card - Landing Page
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : Add EMT Recipient Non OTP
        And BOS - EMT : Get EMT Recipient List V02
        And BOS - EMT : Get EMT Transaction History V03
        And Get Registered EMT Email Address
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
      Then Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed

    @CDB_SAN_eTransfer_LandingPage_0002
    Scenario: Verify Tabs - On EMT Screen
      Given Verify Tabs on ETransfer screen
      Then Click on Send or Request Money Tab on ETransfer
        And Click on E Transfer HistoryTab on ETransfer
        And Click on Manage Contacts Tab on ETransfer
        And Click on Manage AutoDeposit Tab on ETransfer

    @CDB_SAN_eTransfer_LandingPage_0003
    Scenario: Verify Send or Request Money Tab - Send or Request Money TAB verification
      Given Click on Send or Request Money Tab on ETransfer
      When Verify Add or Search a Contact section on Send or Request Money Tab

    @CDB_SAN_eTransfer_LandingPage_0004
    Scenario: Verify Send or Request Money Tab - Contact Card Verification
      Given Verify Recipients on Send or Request Money Tab
      When Click on "0" Contact Card
        And Verify Send or Request Money Buttons for "0" Contact Card
        And Click on "2" Contact Card
        And Verify Send or Request Money Buttons for "2" Contact Card
      Then Verify Collapsed state for "0" Contact Card

   @CDB_SAN_eTransfer_LandingPage_0005
    Scenario: Verify your recent EMT Transaction History
      Given Verify Recent EMT Transactions History on the Send or Request Money Tab

    @CDB_SAN_eTransfer_LandingPage_0006
    Scenario: Verify your e-Transfer email address
      Given Verify ETransfer Email Address on the Send or Request Money Tab

    @CDB_SAN_eTransfer_LandingPage_0007
    Scenario: Verify Send or Request Money Tab - Select Searched result
      Given Enter "jon" string on Search Contact
      When Verify Contacts Predictive Search Results
        And Select "0" predictive result
      Then Verify Send or Request Money Buttons for "0" Contact Card

    @CDB_SAN_eTransfer_LandingPage_0008
    Scenario: Clean-up Delete newly added EMT Recipient & Auto Deposit Registrations
      Given BOS - EMT : Delete EMT Recipient
