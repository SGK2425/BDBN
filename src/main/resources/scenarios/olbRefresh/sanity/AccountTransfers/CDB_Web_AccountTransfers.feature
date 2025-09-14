@Web-Sanity-AccountTransfers
Feature: CDB - Web - Sanity - Account Transfers

    @CDB_SAN_AccountTrf_0001
    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And Cancel Upcoming Transfer from BOS with 6 month Frequency
        And Get To/FROM Account List from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts

    @CDB_SAN_AccountTrf_0002
    Scenario: One Time Transfer for SameDay
      Given Verify TakeOver is not Open and reset the Data Object
        And Select "0" index FROM Account on Account Transfers Page
        And Select "1" index TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select Today's Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click On Confirm Transfer Button
      Then Verify today's account transfer Step 3 on Account Transfers Page
        And Click On All Done Button

    @CDB_SAN_AccountTrf_0003
    Scenario: Schedule Every Six Months transfer with Number of Transfers
      Given Verify TakeOver is not Open and reset the Data Object
        And Get To/FROM Account List from BOS API
        And Select "0" index Credit Card FROM Account on Account Transfers Page
        And Select "1" index TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Every Six Months on Account Transfers Page
        And Select "15" Days Future Date on Account Transfers Page
        And Verify Heads UP txt on Account Transfer Page
        And Select Number of Transfers Radio when Transfer will end
        And Enter "5" transfer on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Verify Seeing is Believing Scheduled Message Box on Step-2 Account Transfers
        And Click On Confirm Transfer Button
      Then Verify Recurring transfer Step 3 on Account Transfers Page
        And Verify Credit Card Transfer Scheduled Msg Box on Step-3 Account Transfers
        And Click On All Done Button

    @CDB_SAN_AccountTrf_0004
    Scenario: Verify Details on Upcoming Transfer Table and Cancel the transfer
      Given Navigate to Upcoming Transfer table and wait/retry for it to load
      When Click on Row Details on Upcoming Transfers table
        And Verify Transfer Ending on Details page
      When Click on Cancel Transfer on Details page
      Then Verify Cancel upcoming transfers confirmation Banner
        And Click Cancel Transfers on confirmation Banner
        And Verify snack bar alert is seen
        And Verify Cancelled Transaction is not seen in Upcoming Transfers table

    @CDB_SAN_AccountTrf_0005
    Scenario: Clean-up In Case UI step unsuccessful
      Then Cancel Upcoming Transfer from BOS in case UI unsuccessful