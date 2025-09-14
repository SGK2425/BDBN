@Web-Prod-BalanceTransfer
Feature: Check Balance Transfer from Other FI or CC Post Sign In

  #Happy Flow Start
  Scenario: Launch and Verify Balance Transfer Quick Link on Overview Tab
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
      And Wait For Account Details Screen to Load
      And Verify Balance Transfer Quick Link on Overview Tab
      And User Click on Balance Transfer Takeover Exit Button

  Scenario: Check User Move to Account Options Tab
    Given Balance Transfer Takeover Is Not Opened
    Then User Click on Account Options Tab
      And Verify Account Options Tab Title
      And User is on Manage Account Hub Account Options Page

  Scenario: Check Balance Transfer Flow With 1 Balance Transfers
    Given User Click on Balance Transfer Card on Manage Account Hub Page
      And Verify Balance Transfer Takeover Opened
      And User is on Balance Transfer Takeover on Step "1"
      And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "1" Balance Transfer(s)
      And User Enters Valid Data to Balance Transfer Form
      And User Changed the Transfer Amount Greater Then Available Limit on Balance Transfer "1" Form
      And User Click on Balance Transfer Takeover Primary Button
      And Verify Available Balance Transfer Error Banner Appear on Balance Transfer Form
      And User Click on Balance Transfer Takeover Exit Button
      And Verify Balance Transfer Confirm Cancellation Components
      And User Click on Balance Transfer Confirm Cancellation Leave Button
      And User is on Manage Account Hub Account Options Page

  #Happy Flow End