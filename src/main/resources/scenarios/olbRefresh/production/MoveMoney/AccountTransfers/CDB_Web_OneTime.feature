@Web-Prod-OneTime
Feature: CDB - Web - Prod - Account Transfers - One Time Today

    Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
      Given BOS - Sign In : Verify Credential and Authenticate
        And Cancel Upcoming Transfer from BOS with Once Frequency
        And Get To/FROM Account List from BOS API
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts

    Scenario: One Time Transfer with EDIT for same day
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

#      Commenting this Scenario since Prod account to reverse is Savings and  debiting money out of it cost fees to the account
#    Scenario: One Time Transfer with EDIT for same day - Reverse Transaction
#      Given Click on Account Transfers Link
#        And Verify TakeOver is not Open and reset the Data Object
#        And Select "1" index FROM Account on Account Transfers Page
#        And Select "0" index TO Account on Account Transfers Page
#        And Enter Random transfer Amount on Account Transfers Page
#        And Select frequency Once on Account Transfers Page
#        And Select Today's Date on Account Transfers Page
#      When Click Continue on Account Transfers Page
#        And Verify Step 2 on Account Transfers Page
#        And Click On Confirm Transfer Button
#      Then Verify today's account transfer Step 3 on Account Transfers Page
#        And Click On All Done Button