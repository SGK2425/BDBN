@Web-Regression-AlternateAccess-MoveMoney @BDBN-6993 @BDBN-5631 @BDBN-6994

Feature: CDB - Web - Regression - MoveMoney - AlternateAccess

    Scenario: Pre-Condition - Setup API calls
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Entitlements - Bank Entitlements Success message
      When Launch app and Verify Home Screen
        And Login customer with card number
      Then Wait For Account Summary Screen to Load

    @MoveMoneyAltAccess001
    Scenario: Bill Payment Alternate Access Path
      Given User Click on Bank account with enabled Bill Payment link on Account Summary Page
        And Wait For Account Details Screen to Load
      When Verify and click on Bill Payment link on overview page
      Then Verify Bill Payment TakeOver is Open and from account is preselected with Bill Pay from overview values
        And Click On EXIT Button on Bill Payment TakeOver
        #And Click On LEAVE Button on Bill Payment TakeOver
        And Wait For Account Details Screen to Load

    @MoveMoneyAltAccess002
    Scenario: E-Transfer Alternate Access Path
      Given Navigate to Account Summary page
        And Wait For Account Summary Screen to Load
      When User Click on Bank account with enabled E-Transfer link on Account Summary Page
        And Wait For Account Details Screen to Load
        And Verify and click on E-Transfer link on overview page
      Then Verify Send Money from account is preselected from overview values
        And Click 'Cancel' on Send Money Form TakeOver
        And Wait For Account Details Screen to Load

    @MoveMoneyAltAccess003
    Scenario: Account Transfer Alternate Access Path
      Given Navigate to Account Summary page
        And Wait For Account Summary Screen to Load
      When User Click on Bank account with enabled Account Transfer link on Account Summary Page
        And Wait For Account Details Screen to Load
        And Verify and click on Transfers link on overview page
        And Verify Account Transfers Landing Page for eligible accounts
      Then Verify Account Transfers Landing Page for eligible accounts

    @MoveMoneyAltAccess004
    Scenario: Account Transfer Alternate Access Path - Not Eligible Credit Card
      Given Navigate to Account Summary page
        And Wait For Account Summary Screen to Load
      When User Click on linked card to select on Account Summary Page
        And Wait for Credit Card Overview screen to load
        And Verify and Click On 'Pay Credit Card' Button
      Then Verify Account Transfers Landing Page for Ineligible Credit Card
        And Click on 'Back to Bill Payments' Button
        And Verify Tabs on Bill Payments screen

    @MoveMoneyAltAccess005
    Scenario: Account Transfer Alternate Access Path - Not Eligible Credit Card - Tab Change behaviour
      Given Navigate to Account Summary page
        And Wait For Account Summary Screen to Load
      When User Click on linked card to select on Account Summary Page
        And Wait for Credit Card Overview screen to load
        And Verify and Click On 'Pay Credit Card' Button
        And Verify Account Transfers Landing Page for Ineligible Credit Card
        And Click on Transfer Activity tab
        And Click on Make a Transfer tab
      Then Verify Account Transfers Landing Page for eligible accounts