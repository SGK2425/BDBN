@Web-Regression-CreditCard-CrossCurrency @BDBN-4183 @BDBN-4228 @BDBN-3744 @BDBN-9207 @BDBN-12689
Feature: CDB - Web - Regression - Account Transfers - CreditCard - Cross Currency

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And Get To/FROM Account List from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts

    @CreditCardCrossCurrencyAccountTrf001
    Scenario: Cross Currency Transfer FROM USD Bank Accounts to CreditCard
      Given Verify TakeOver is not Open and reset the Data Object
        And Select USD Account in FROM Account on Account Transfers Page
        And Select "1" index Credit Card TO Account on Account Transfers Page
        And Enter "15.00" amount on Account Transfers Page
        And Verify Default Cross Currency drop down on Account Transfers Page
        And Select CAD Currency on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
        And Verify Amount change warning on Account Transfers Page
        And Verify Exchange Msg Box on Step-1 Account Transfers
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
        And Verify Transfer Back Msg Box on Step-2 Account Transfers
        And Verify Seeing is Believing Once Message Box on Step-2 Account Transfers
        And Verify Exchange Msg Box on Step-2 Account Transfers
        And Click On Confirm Transfer Button
      Then Verify Cross Currency account transfer Step 3
        And Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
        And Verify Exchange Msg Box on Step-3 Account Transfers
        And Verify Money Ready Msg Box on Step-3 Account Transfers
        And Click On All Done Button


    @CreditCardCrossCurrencyAccountTrf002
    Scenario: Cross Currency Transfer FROM CreditCard to USD Bank Accounts
       Given Verify TakeOver is not Open and reset the Data Object
          And Select "1" index Credit Card FROM Account on Account Transfers Page
          And Select USD Account in To Account on Account Transfers Page
          And Verify Default Cross Currency drop down on Account Transfers Page
          And Select CAD Currency on Account Transfers Page
          And Enter "15.00" amount on Account Transfers Page
          And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
          And Verify Amount change warning on Account Transfers Page
          And Verify Exchange Msg Box on Step-1 Account Transfers
        When Click Continue on Account Transfers Page
          And Verify Step 2 on Account Transfers Page
          And Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
          And Verify Transfer Back Msg Box on Step-2 Account Transfers
          And Verify Seeing is Believing Once Message Box on Step-2 Account Transfers
          And Verify Exchange Msg Box on Step-2 Account Transfers
          And Click On Confirm Transfer Button
        Then Verify Cross Currency account transfer Step 3
          And Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
          And Verify Exchange Msg Box on Step-3 Account Transfers
          And Verify Money Ready Msg Box on Step-3 Account Transfers
          And Click On All Done Button

    @CreditCardCrossCurrencyAccountTrfErr001
    Scenario: Cross Currency Transfer FROM CreditCard to USD Bank Accounts Negative Scenario - Amount below the limit Inline Error
      Given Verify TakeOver is not Open and reset the Data Object
        And Select "1" index Credit Card FROM Account on Account Transfers Page
        And Select USD Account in To Account on Account Transfers Page
      When Enter "9.00" amount on Account Transfers Page
      Then Verify Cross Currency InLine Error for amount

    @CreditCardCrossCurrencyAccountTrfErr002
    Scenario: Cross Currency Transfer To CreditCard From USD Bank Accounts Negative Scenario - Amount below the limit Inline Error
      Given Verify TakeOver is not Open and reset the Data Object
        And Select USD Account in To Account on Account Transfers Page
        And Select "1" index Credit Card FROM Account on Account Transfers Page
      When Enter "9.00" amount on Account Transfers Page
      Then Verify Cross Currency InLine Error for amount