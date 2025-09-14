@Web-Prod-EveryDayNoEnding
Feature: CDB - Web - Prod - Account Transfers - EveryDay - NoEnding

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And Cancel Upcoming Transfer from BOS with Every Day Frequency
        And Get To/FROM Account List from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts

    Scenario: Schedule Every Day transfer with no ending
      Given Verify TakeOver is not Open and reset the Data Object
        And Select "0" index FROM Account on Account Transfers Page
        And Select "1" index TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Every Day on Account Transfers Page
        And Select "10" Days Future Date on Account Transfers Page
        And Select No Ending on when Transfer will end
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click On Confirm Transfer Button
      Then Verify Recurring transfer Step 3 on Account Transfers Page
        And Click On All Done Button

    Scenario: EDIT Every Day transfer with No ending to with Number of Transfers
      Given Navigate to Upcoming Transfer table and wait/retry for it to load
        And Click on Row Details on Upcoming Transfers table
      When Click on Edit Transfer Link on Details page
        And Verify Edit Transfer values on Step-1 takeOver
        And Verify Transfer Ending on EDIT Step 1 Account Transfers
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Once a Year on Account Transfers Page
        And Select "25" Days Future Date on EDIT Account Transfers Page
        And Select Number of Transfers Radio when Transfer will end
        And Enter "3" transfer on Account Transfers Page
        And Click On Primary Button
        And Verify Step 2 on EDIT Account Transfers Page
        And Click On Primary Button
      Then Verify Recurring transfer Step 3 on EDIT Account Transfers Page
        And Click On Primary Button
        And Click on Back To Transfer Activity Link

    Scenario: Verify Details on Upcoming Transfer Table and Cancel Once A year transfer
      Given Click on Cancel Transfer on Details page
      Then Verify Cancel upcoming transfers confirmation Banner
        And Click Cancel Transfers on confirmation Banner
        And Verify snack bar alert is seen
        And Verify Cancelled Transaction is not seen in Upcoming Transfers table

    Scenario: Clean-up In Case UI step unsuccessful
      Then Cancel Upcoming Transfer from BOS in case UI unsuccessful

    Scenario: Verify Transfer History Table
      Given Navigate to Transfer History table and wait/retry for it to load
      When Verify Columns on Transfer History table