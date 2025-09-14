@Web-Regression-OverLimit-CC-AccountTransfers @BDBN-1138
Feature: CDB - Web - Regression - CreditCard - Account Transfers

    Scenario: Pre-Condition - Login with Card - OverLimit Transfer CC
      Given BOS - Sign In : Verify Credential and Authenticate
        And Cancel Upcoming Transfer from BOS with Every Month Frequency
        And Cancel Upcoming Transfer from BOS with Once Frequency
        And Get To/FROM Account List from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts

    @OverLimitCCAccountTrf002
    Scenario: Once Over the Limit transfer for Future Date - FROM CC
      Given Verify TakeOver is not Open and reset the Data Object
        And Get To/FROM Account List from BOS API
        And Select OverLimit Credit Card FROM Account on Account Transfers Page
        And Select "2" index TO Account on Account Transfers Page
        And Enter OverLimit transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select "10" Days Future Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click On Primary Button
      Then Verify Error Banner and "H002" Error Code on Account Transfers Step-3
        And Click On EXIT Button on TakeOver
        And Verify Dismiss Banner on Account Transfers
        And Click On LEAVE Button on TakeOver
        And Verify Account Transfers Landing Page for eligible accounts

    @OverLimitCCAccountTrf003
    Scenario: Recurring Over the Limit transfer for Future Date - FROM CC
      Given Verify TakeOver is not Open and reset the Data Object
        And Get To/FROM Account List from BOS API
        And Select OverLimit Credit Card FROM Account on Account Transfers Page
        And Select "0" index TO Account on Account Transfers Page
        And Enter OverLimit transfer Amount on Account Transfers Page
        And Select frequency Every Day on Account Transfers Page
        And Select "10" Days Future Date on Account Transfers Page
        And Select No Ending on when Transfer will end
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click On Primary Button
      Then Verify Error Banner and "H002" Error Code on Account Transfers Step-3
        And Click On EXIT Button on TakeOver
        And Verify Dismiss Banner on Account Transfers
        And Click On LEAVE Button on TakeOver
        And Verify Account Transfers Landing Page for eligible accounts

    @OverLimitCCAccountTrf001
    Scenario: Once Over the Limit transfer for SameDay - FROM CC
      Given Verify TakeOver is not Open and reset the Data Object
        And Get To/FROM Account List from BOS API
        And Select OverLimit Credit Card FROM Account on Account Transfers Page
        And Select "0" index TO Account on Account Transfers Page
        And Enter OverLimit transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select Today's Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Verify OverLimit Transfer MsgBox on Account Transfers Step 2
        And Click On Primary Button
      Then Verify Same Day Over the Limit Transfer Step3


    @OverLimitCCAccountTrf004
    Scenario: Once Over the Limit transfer for Future Date - FROM CC To CC
      Given Verify TakeOver is not Open and reset the Data Object
        And Get To/FROM Account List from BOS API
        And Select OverLimit Credit Card FROM Account on Account Transfers Page
        And Select "2" index Credit Card TO Account on Account Transfers Page
        And Enter OverLimit transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select "10" Days Future Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click On Primary Button
      Then Verify Error Banner and "H002" Error Code on Account Transfers Step-3
        And Click On EXIT Button on TakeOver
        And Verify Dismiss Banner on Account Transfers
        And Click On LEAVE Button on TakeOver
        And Verify Account Transfers Landing Page for eligible accounts

    @OverLimitCCAccountTrf005
    Scenario: Recurring Over the Limit transfer for Future Date - FROM CC
      Given Verify TakeOver is not Open and reset the Data Object
        And Get To/FROM Account List from BOS API
        And Select OverLimit Credit Card FROM Account on Account Transfers Page
        And Select "2" index Credit Card TO Account on Account Transfers Page
        And Enter OverLimit transfer Amount on Account Transfers Page
        And Select frequency Every Day on Account Transfers Page
        And Select "10" Days Future Date on Account Transfers Page
        And Select No Ending on when Transfer will end
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click On Primary Button
      Then Verify Error Banner and "H002" Error Code on Account Transfers Step-3
        And Click On EXIT Button on TakeOver
        And Verify Dismiss Banner on Account Transfers
        And Click On LEAVE Button on TakeOver
        And Verify Account Transfers Landing Page for eligible accounts

    @OverLimitCCAccountTrf006
    Scenario: Once Over the Limit transfer for SameDay - FROM CC
      Given Verify TakeOver is not Open and reset the Data Object
        And Get To/FROM Account List from BOS API
        And Select OverLimit Credit Card FROM Account on Account Transfers Page
        And Select "2" index Credit Card TO Account on Account Transfers Page
        And Enter OverLimit transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select Today's Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Verify OverLimit Transfer MsgBox on Account Transfers Step 2
        And Click On Primary Button
      Then Verify Error Banner and "H001" Error Code on Account Transfers Step-3