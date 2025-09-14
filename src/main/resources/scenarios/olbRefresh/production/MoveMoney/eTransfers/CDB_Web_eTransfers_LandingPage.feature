@Web-Prod-eTransfer-LandingPage

Feature: CDB - Web - Prod - eTransfers - Landing Page

    Scenario: Pre-Condition - Login with E-Transfer Card - Landing Page
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : Get EMT Recipient List V02
        And Get Registered EMT Email Address
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed

    Scenario: Verify Send or Request Money Tab - Send or Request Money TAB verification
      Given Click on Send or Request Money Tab on ETransfer
      When Verify Add or Search a Contact section on Send or Request Money Tab

    Scenario: Verify Send or Request Money Tab - Contact Card Verification
      Given Verify Recipients on Send or Request Money Tab
      When Click on "0" Contact Card
        And Verify Send or Request Money Buttons for "0" Contact Card

    Scenario: Verify your recent EMT Transaction History
      Given BOS - EMT : Get EMT Transaction History V03
      And Verify Recent EMT Transactions History on the Send or Request Money Tab

    Scenario: Verify your e-Transfer email address
      Given Verify ETransfer Email Address on the Send or Request Money Tab