@Web-Sanity-CrossCurrency
Feature: CDB - Web - Sanity - Account Transfers - Cross Currency

    @CDB_SAN_CrossCurrency_0001
    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And Get To/FROM Account List from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts

    @CDB_SAN_CrossCurrency_0002
    Scenario: Cross Currency Transfer between FROM USD to CAD Bank Accounts
      Given Verify TakeOver is not Open and reset the Data Object
        And Select USD Account in FROM Account on Account Transfers Page
        And Select "2" index TO Account on Account Transfers Page
        And Enter Default Cross Currency transfer Amount on Account Transfers Page
        And Verify Default Cross Currency drop down on Account Transfers Page
        And Select CAD Currency on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
        And Verify Amount change warning on Account Transfers Page
      When Click Continue on Account Transfers Page
      Then Verify Step 2 on Account Transfers Page

    @CDB_SAN_CrossCurrency_0003
    Scenario: EDIT Flow Cross Currency Transfer between FROM USD to CAD Bank Accounts
      Given Click EDIT on Account Transfers Page
        And Select USD Currency on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
        And Select CAD Currency on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers Step - 1
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
        And Verify Transfer Back Msg Box on Step-2 Account Transfers
        And Click On Confirm Transfer Button
      Then Verify Cross Currency account transfer Step 3
        And Verify Exchange Rate and Estimated Amount on Account Transfers TakeOver
        And Click On All Done Button