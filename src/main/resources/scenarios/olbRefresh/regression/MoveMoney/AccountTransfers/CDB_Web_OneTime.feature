@Web-Regression-OneTime @BDBN-146 @BDBN-834 @BDBN-1137 @BDBN-1135 @BDBN-3691 @BDBN-13277
Feature: CDB - Web - Regression - Account Transfers - One Time Today

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And Cancel Upcoming Transfer from BOS with Once Frequency
        And Get To/FROM Account List from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts

    @AcctTrf0005
    Scenario: One Time Transfer with EDIT for same day
      Given Verify TakeOver is not Open and reset the Data Object
        And Select "0" index FROM Account on Account Transfers Page
        And Select "1" index TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select Today's Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click EDIT on Account Transfers Page
        And Verify Selected Values on Account Transfers Step 1
        And Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click On Confirm Transfer Button
      Then Verify today's account transfer Step 3 on Account Transfers Page
        And Click On All Done Button

    @AcctTrf0007
    Scenario: Schedule One Time Transfer for Future Date
      Given Click on Account Transfers Link
        And Verify TakeOver is not Open and reset the Data Object
        And BOS - Sign In : Verify Credential and Authenticate
        And Get To/FROM Account List from BOS API
        And Select "0" index FROM Account on Account Transfers Page
        And Select "1" index TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select "10" Days Future Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click On Confirm Transfer Button
      Then Verify future Once account transfer Step 3 on Account Transfers Page
        And Click On All Done Button

    @AcctTrf0009
    Scenario: EDIT scheduled One Time Transfer from Upcoming Transfers table
      Given Navigate to Upcoming Transfer table and wait/retry for it to load
        And Click on Row Details on Upcoming Transfers table
      When Click on Edit Transfer Link on Details page
        And Verify Edit Transfer values on Step-1 takeOver
        And Enter Random transfer Amount on Account Transfers Page
        And Select "15" Days Future Date on EDIT Account Transfers Page
        And Click On Primary Button
        And Verify Step 2 on EDIT Account Transfers Page
        And Click On Primary Button
      Then Verify future Once account transfer Step 3 on EDIT Account Transfers Page
        And Click On Primary Button
        And Verify Details page

    @UpcomingTrf0002 @CancelTrf0001
    Scenario: Verify Details on Upcoming Transfer Table and Cancel one time scheduled transfer
      Given Click on Cancel Transfer on Details page
      Then Verify Cancel upcoming transfers confirmation Banner
        And Click Cancel Transfers on confirmation Banner
        And Verify snack bar alert is seen
        And Verify Cancelled Transaction is not seen in Upcoming Transfers table

    Scenario: Clean-up In Case UI step unsuccessful
      Then Cancel Upcoming Transfer from BOS in case UI unsuccessful

    @CCAccountTrf003
    Scenario: Once transfer for SameDay - TO CC
      Given Verify TakeOver is not Open and reset the Data Object
        And Navigate to Account Summary page
        And Click on Account Transfers Link
        And BOS - Sign In : Verify Credential and Authenticate
        And Get To/FROM Account List from BOS API
        And Click on Make a Transfer tab
        And Verify Account Transfers Landing Page for eligible accounts
        And Select "2" index FROM Account on Account Transfers Page
        And Select "0" index Credit Card TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select Today's Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Verify Seeing is Believing Once Message Box on Step-2 Account Transfers
        And Click On Confirm Transfer Button
      Then Verify today's account transfer Step 3 on Account Transfers Page
        And Verify Money Ready Msg Box on Step-3 Account Transfers
        And Click On All Done Button

    @CCAccountTrf004
    Scenario: Once transfer for SameDay - FROM CC
      Given Verify TakeOver is not Open and reset the Data Object
        And BOS - Sign In : Verify Credential and Authenticate
        And Get To/FROM Account List from BOS API
        And Verify Account Transfers Landing Page for eligible accounts
        And Select "0" index Credit Card FROM Account on Account Transfers Page
        And Select "2" index TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select Today's Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Verify Seeing is Believing Once Message Box on Step-2 Account Transfers
        And Click On Confirm Transfer Button
      Then Verify today's account transfer Step 3 on Account Transfers Page
        And Verify Money Ready Msg Box on Step-3 Account Transfers
        And Click On All Done Button

    @CCAccountTrf005
    Scenario: Schedule Once transfer with EDIT for Future date - TO CC
      Given Verify TakeOver is not Open and reset the Data Object
        And BOS - Sign In : Verify Credential and Authenticate
        And Get To/FROM Account List from BOS API
        And Verify Account Transfers Landing Page for eligible accounts
        And Select "2" index FROM Account on Account Transfers Page
        And Select "1" index Credit Card TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select "10" Days Future Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Verify Seeing is Believing Scheduled Message Box on Step-2 Account Transfers
        And Click EDIT on Account Transfers Page
        And Verify Selected Values on Account Transfers Step 1
        And Select "5" Days Future Date on Account Transfers Page
        And Click Continue on Account Transfers Page
      Then Verify Step 2 on Account Transfers Page
        And Click On Confirm Transfer Button
        And Verify future Once account transfer Step 3 on Account Transfers Page
        And Verify Credit Card Transfer Scheduled Msg Box on Step-3 Account Transfers
        And Click On All Done Button

    Scenario: Verify Details on Upcoming Transfer Table and Cancel once CC scheduled transfer
      Given Navigate to Upcoming Transfer table and wait/retry for it to load
        And Click on Row Details on Upcoming Transfers table
      When Click on Cancel Transfer on Details page
      Then Verify Cancel upcoming transfers confirmation Banner
        And Click Cancel Transfers on confirmation Banner
        And Verify snack bar alert is seen
        And Verify Cancelled Transaction is not seen in Upcoming Transfers table

    Scenario: Clean-up In Case UI step unsuccessful
      Given BOS - Sign In : Verify Credential and Authenticate
      Then Cancel Upcoming Transfer from BOS in case UI unsuccessful