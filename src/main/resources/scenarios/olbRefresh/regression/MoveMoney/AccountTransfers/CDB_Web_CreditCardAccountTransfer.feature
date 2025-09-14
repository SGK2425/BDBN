@Web-Regression-CC-AccountTransfers @BDBN-1131 @BDBN-1134 @BDBN-1874 @BDBN-1131 @BDBN-13277
Feature: CDB - Web - Regression - CreditCard - Account Transfers

    Scenario: Pre-Condition - Login with Card - Account Transfers
      Given BOS - Sign In : Verify Credential and Authenticate
        And Cancel Upcoming Transfer from BOS with Every Month Frequency
        And Get To/FROM Account List from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
      Then User Click on linked card to select on Account Summary Page
        And Wait For Account Details Screen to Load

    @CCAccountTrf001
    Scenario: Validate Account Transfers Page
      Given Wait for Credit Card Overview screen to load
      When Verify and Click On 'Pay Credit Card' Button
        And  Wait for Account Transfers page to load
      Then Verify Account Transfers Landing Page for Credit Card Transfers

    @CCAccountTrf006
    Scenario: Validate Account Transfers Page Non Selected CC
      Given BOS - Sign In : Verify Credential and Authenticate
      And Verify TakeOver is not Open and reset the Data Object
      When Select any Credit Card in To Account on Account Transfers Page that is not on Sheet
      Then Verify Minimum Payment and Statement Balance Buttons are hidden

    @CCAccountTrf007
    Scenario: Validate Same Day Account Transfers to Selected CC
      Given Verify TakeOver is not Open and reset the Data Object
        And Select Linked Credit Card in To Account on Account Transfers Page
        And Verify Account Transfers Landing Page for Credit Card Transfers
        And Select "0" index FROM Account on Account Transfers Page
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

    @CCAccountTrf002
    Scenario: Schedule Every Month transfer with Number of Transfers - FROM CC
      Given Verify TakeOver is not Open and reset the Data Object
        And Get To/FROM Account List from BOS API
        And Select "2" index Credit Card FROM Account on Account Transfers Page
        And Select "1" index TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Every Month on Account Transfers Page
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

    Scenario: Verify Details on Upcoming Transfer Table and Cancel every month with number of transfers transfer
      Given Navigate to Upcoming Transfer table and wait/retry for it to load
        And Click on Row Details on Upcoming Transfers table
        And Verify Transfer Ending on Details page
      When Click on Cancel Transfer on Details page
      Then Verify Cancel upcoming transfers confirmation Banner
        And Click Cancel Transfers on confirmation Banner
        And Verify snack bar alert is seen
        And Verify Cancelled Transaction is not seen in Upcoming Transfers table

    Scenario: Clean-up In Case UI step unsuccessful
      Then Cancel Upcoming Transfer from BOS in case UI unsuccessful



