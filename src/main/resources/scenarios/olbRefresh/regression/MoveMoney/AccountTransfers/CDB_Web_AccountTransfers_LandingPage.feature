@BDBN-786 @BDBN-3985 @BDBN-3539 @BDBN-9207 @BDBN-4872
Feature: CDB - Web - Regression - Account Transfers - Landing Page

    @Web-Regression-AccountTransfers-EligibleAccounts @Web-Regression-AccountTransfers-SBEligibleAccounts @AcctTrf0001
    Scenario: Login with Debit Card - Landing Page (Eligible Accounts)
      #1 User checks the Account Transfer Landing page via Move Money/Pay & Transfer Dropdown
      Given BOS - Sign In : Verify Credential and Authenticate
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Account Transfers Link
      Then Verify Account Transfers Landing Page for eligible accounts
      #2 User checks the Account Transfer Landing page via Bank Account details page
        And Click on Accounts Link
        And User Click on Account Type Bank Account
        And Wait For Bank Account Details Screen to Load
        And Verify and click on Transfers link on overview page
        And Verify Account Transfers Landing Page for eligible accounts

    @Web-Regression-AccountTransfers-EligibleAccounts @Web-Regression-AccountTransfers-SBEligibleAccounts @AcctTrf0008
    Scenario: One Time Transfer for SameDay - Cancel Flow
      Given Verify TakeOver is not Open and reset the Data Object
        And Get To/FROM Account List from BOS API
        And Select "0" index FROM Account on Account Transfers Page
        And Select "1" index TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select Today's Date on Account Transfers Page
      Then Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page

    @Web-Regression-AccountTransfers-EligibleAccounts @Web-Regression-AccountTransfers-SBEligibleAccounts @AcctTrf0008
    Scenario: One Time Transfer for SameDay - Cancel Flow  - EDIT FLOW
      Given Click EDIT on Account Transfers Page
        And Verify Selected Values on Account Transfers Step 1
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Every Day on Account Transfers Page
        And Select "10" Days Future Date on Account Transfers Page
        And Select No Ending on when Transfer will end
      When Click Continue on Account Transfers Page
      Then Verify Step 2 on Account Transfers Page
        And Click On EXIT Button on TakeOver
        And Verify Dismiss Banner on Account Transfers
        And Click On STAY Button on TakeOver
        And Verify Step 2 on Account Transfers Page
        And Click On EXIT Button on TakeOver
        And Verify Dismiss Banner on Account Transfers
        And Click On LEAVE Button on TakeOver
        And Verify Account Transfers Landing Page for eligible accounts

    @Web-Regression-AccountTransfers-EligibleAccounts @Web-Regression-AccountTransfers-SBEligibleAccounts @AcctTrf0015
    Scenario: Account Transfer retain transfer date on frequency change
      Given Select "0" index FROM Account on Account Transfers Page
        And Select "1" index TO Account on Account Transfers Page
        And Select frequency Every Week on Account Transfers Page
        And Select "10" Days Future Date on Account Transfers Page
      When Select frequency Every Week on Account Transfers Page
        And Verify Account Transfer Date value on Step-1
      Then Select frequency Every Week on Account Transfers Page
       And Verify Account Transfer Date value on Step-1

  @Web-Regression-AccountTransfers-NOEligibleAccounts  @AcctTrf0002
  Scenario: Login with Credit Card - Landing Page (No Eligible Accounts)
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When Wait For Account Summary Screen to Load
    And Click on Account Transfers Link
    Then Verify Account Transfers Landing Page for No eligible accounts

  @Web-Regression-AccountTransfers-SBNoEligibleAccounts @AcctTrf0016
  Scenario: Login with Debit Card - Landing Page (No Eligible Accounts)
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
     And Click on Account Transfers Link
    Then Verify Account Transfers Landing Page for No eligible accounts
      #Verify the error screen on Account transfer from Account summary quick links - entry point
      And Click on Accounts Link
     And Click on Quick Links - Account Transfer
     And Verify Account Transfers Landing Page for No eligible accounts
      #Verify the error screen on Account transfer from Debit card account details - entry point
     And Click on Accounts Link
     And User Click on Account Type Bank Account
     And Wait For Bank Account Details Screen to Load
     And Verify and click on Transfers link on overview page
     And Verify Account Transfers Landing Page for No eligible accounts
      #Verify the error screen on Account transfer from Credit card account details - entry point
     And Click on Accounts Link
     And Navigate to Master Card Account Details page
     And Wait For Account Details Screen to Load
     And Verify and Click On 'Pay Credit Card' Button
     And Verify Account Transfers Landing Page for No eligible accounts
     And Verify and click Open an account button on Account Transfer Page