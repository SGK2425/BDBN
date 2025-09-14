@Web-Regression-CrossCurrency @Web-Regression-CrossCurrencySB @BDBN-4183 @BDBN-4228 @BDBN-1129 @BDBN-3744 @BDBN-9207 @BDBN-12030
Feature: CDB - Web - Regression - Account Transfers - Cross Currency

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And Get To/FROM Account List from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts

    @CrossCurrencyAccountTrf001
    Scenario: Cross Currency Transfer between FROM USD to CAD Bank Accounts
      Given Verify TakeOver is not Open and reset the Data Object
        And Select USD Account in FROM Account on Account Transfers Page
        And Select "0" index TO Account on Account Transfers Page
        And Enter Default Cross Currency transfer Amount on Account Transfers Page
        And Verify Default Cross Currency drop down on Account Transfers Page
        And Select CAD Currency on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
        And Verify Amount change warning on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click EDIT on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
        And Verify Amount change warning on Account Transfers Page
        And Select USD Currency on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
        And Verify Amount change warning on Account Transfers Page
        And Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
        And Verify Transfer Back Msg Box on Step-2 Account Transfers
        And Click On Confirm Transfer Button
      Then Verify Cross Currency account transfer Step 3
        And Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
        And Click On All Done Button


    @CrossCurrencyAccountTrf002
    Scenario: Cross Currency Transfer between FROM CAD to USD Bank Accounts
      Given Verify TakeOver is not Open and reset the Data Object
        And Select "0" index FROM Account on Account Transfers Page
        And Select USD Account in To Account on Account Transfers Page
        And Enter Default Cross Currency transfer Amount on Account Transfers Page
        And Verify Default Cross Currency drop down on Account Transfers Page
        And Select CAD Currency on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
        And Verify Amount change warning on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click EDIT on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
        And Verify Amount change warning on Account Transfers Page
        And Select USD Currency on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
        And Verify Amount change warning on Account Transfers Page
        And Select CAD Currency on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
        And Verify Amount change warning on Account Transfers Page
        And Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
        And Verify Transfer Back Msg Box on Step-2 Account Transfers
        And Click On Confirm Transfer Button
      Then Verify Cross Currency account transfer Step 3
        And Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
        And Click On All Done Button

    @CrossCurrencyERR001
    Scenario: Account Transfer Cross Currency Negative Scenario - USD Amount Entered Over Limit banner Error
      Given Verify TakeOver is not Open and reset the Data Object
        And Select USD Account in FROM Account on Account Transfers Page
        And Select "0" index TO Account on Account Transfers Page
      When Enter more than account Balance Amount on Account Transfers Page
        And Select USD Currency on Account Transfers Page
      Then Verify More than USD Amount Limit Error Banner

    @CrossCurrencyERR002
    Scenario: Account Transfer Cross Currency Negative Scenario - USD Exchange Limit above banner Error
      Given Verify TakeOver is not Open and reset the Data Object
        And Select "0" index FROM Account on Account Transfers Page
        And Select USD Account in To Account on Account Transfers Page
      When Enter "70000" amount on Account Transfers Page
        And Select CAD Currency on Account Transfers Page
      Then Verify More than USD Exchange Limit Error Banner
