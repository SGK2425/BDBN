@Web-Regression-EDIT-ErrorFlow @BDBN-1135 @BDBN-4139
Feature: CDB - Web - Regression - Account Transfers - EDIT - Error Flow

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And Cancel Upcoming Transfer from BOS with Every 2 Weeks Frequency
        And Get To/FROM Account List from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts

    Scenario: Schedule Every 2 Weeks transfer with an End Date
      Given Verify TakeOver is not Open and reset the Data Object
        And Select "0" index FROM Account on Account Transfers Page
        And Select "1" index TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Every 2 Weeks on Account Transfers Page
        And Select "10" Days Future Date on Account Transfers Page
        And Select No Ending on when Transfer will end
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click On Confirm Transfer Button
      Then Verify Recurring transfer Step 3 on Account Transfers Page
        And Click On All Done Button

    Scenario: Verify EDIT Every 2 Week transfer
      Given Navigate to Upcoming Transfer table and wait/retry for it to load
        And Click on Row Details on Upcoming Transfers table
      When Click on Edit Transfer Link on Details page
      Then Verify Edit Transfer values on Step-1 takeOver
        And Verify Transfer Ending on EDIT Step 1 Account Transfers

    @AcctTrfErr0007
    Scenario: EDIT negative scenario - Max amount Error
      Given Enter Max Amount on Account Transfers Page
      When Click On Primary Button
      Then Verify Max Amount InLine Error
        And Transfers - Enter Random transfer Amount without saving on Account Transfers Page

    @AcctTrfErr0021
    Scenario: EDIT negative scenario - Today's Date on next Transfer Date Error
      Given Clear Date field on Account Transfers Page
        And Enter today Date on Transfer Date on Account Transfers Page
      When Click On Primary Button
      Then Verify Next Transfer Date cannot be today or past Error

    @AcctTrfErr0022
    Scenario: EDIT negative scenario - Next Transfer Date greater than 30 yrs Error
      Given Clear Date field on Account Transfers Page
        And Enter Transfer Date on greater than 30 yrs on Account Transfers Page
      When Click On Primary Button
      Then Verify Transfer Date cannot be greater than 30 yrs Error

    @AcctTrfErr0008
    Scenario: EDIT negative scenario - Date mandatory Error
      Given Clear Date field on Account Transfers Page
      When Verify Mandatory Date Inline Error
        And  Enter Alphanumeric Transfer Date on Account Transfers Page
        And Click On Primary Button
      Then Verify Invalid Date Format Date Inline Error
        And Select "10" Days Future Date on EDIT Account Transfers Page

    @AcctTrfErr0009
    Scenario: EDIT negative scenario - Next Transfer/End Date Error on Edit screen
      Given Select End Date Radio on when Transfer will end
        And Clear END Date field on Account Transfers Page
        And Verify Mandatory End Date Inline Error
        And Enter "5" Days End Transfer Date on Account Transfers Page
      When Click On Primary Button
      Then Verify Invalid End Date Inline Error on Edit Screen
        And Verify Next Transfer Date cannot be after End Date Error

    @AcctTrfErr0010
    Scenario: EDIT negative scenario - Alphanumeric END Date Error
      Given Clear END Date field on Account Transfers Page
        And Enter Alphanumeric End Transfer Date on Account Transfers Page
      When Click On Primary Button
      Then Verify Invalid Date Format End Date Inline Error

    @AcctTrfErr0023
    Scenario: EDIT negative scenario - Date greater than 30 yrs on end Transfer Date Error
      Given Clear END Date field on Account Transfers Page
        And Enter Transfer End Date on greater than 30 yrs on Account Transfers Page
      When Click On Primary Button
      Then Verify Transfer End Date cannot be greater than 30 yrs Error

    @AcctTrfErr0011
    Scenario: EDIT negative scenario - Invalid Number of Account Transfers Error
      Given Select Number of Transfers Radio when Transfer will end
      When Click On Primary Button
      Then Verify To Mandatory Number of Transfer Inline Error

    @AcctTrfErr0012
    Scenario: EDIT negative scenario - 1 Number of Transfers - Inline Error
      Given Enter "1" transfer on Account Transfers Page
      When Click On Primary Button
      Then Verify To Invalid Number of Transfer Inline Error

    @AcctTrfErr0013
    Scenario: EDIT negative scenario - 0 Number of Transfers - Inline Error
      Given Enter "0" transfer on Account Transfers Page
      When Click On Primary Button
      Then Verify To Invalid Number of Transfer Inline Error

    @AcctTrfErr0014
    Scenario: EDIT negative scenario - Alphanumeric Number of Transfers - Inline Error
      Given Enter "AB" transfer on Account Transfers Page
      When Click On Primary Button
      Then Verify To Mandatory Number of Transfer Inline Error
        And Enter "E" transfer on Account Transfers Page
        And Click On Primary Button
        And Verify To Mandatory Number of Transfer Inline Error

    Scenario: Exit the Edit screen
      Given Select "10" Days Future Date on EDIT Account Transfers Page
        And Select No Ending on when Transfer will end
      When Click On EXIT Button on TakeOver
      Then Click On LEAVE Button on TakeOver
        And Click on Back To Transfer Activity Link

    @UpcomingTrf0002 @CancelTrf0001
    Scenario: Verify Details on Upcoming Transfer Table and Cancel the transfer
      Given Wait for Upcoming Transfers page to load
      When Click on Row Details on Upcoming Transfers table
        And Verify Transfer Ending on Details page
      When Click on Cancel Transfer on Details page
      Then Verify Cancel upcoming transfers confirmation Banner
        And Click Cancel Transfers on confirmation Banner
        And Verify snack bar alert is seen
        And Verify Cancelled Transaction is not seen in Upcoming Transfers table

    Scenario: Clean-up In Case UI step unsuccessful
      Then Cancel Upcoming Transfer from BOS in case UI unsuccessful