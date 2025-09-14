@Web-Prod-AutoPayBill
Feature: BDBN - Web - Regression - Auto Pay Credit Card Bill

  Scenario: Login - Auto Pay Credit Card Bill (Initial view)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Account Type Credit Card
      And Wait For Account Details Screen to Load
      And User Click on Account Options Tab
      And User click on Auto Pay card
    Then Verify Auto Pay Credit Card Bill Header
      And Verify Auto Pay Credit Card Bill Explanatory Text
      And Verify Tool Tip for Account to Debit

  Scenario: Auto Pay Credit Card Bill (Error Fields)
    Given Verify Auto Pay Credit Card Bill Header
    When User Click on Continue Button
    Then Check Inline error for all fields

  Scenario: Auto Pay Credit Card Bill (Verify Mandatory field values)
    Given Click Drop down for Account to Debit and verify list of Account to Debit
    Then Click Drop down for Payment Options and Verify Payment Options

  Scenario: Auto Pay Credit Card Bill (Tool Tip - Account to Debit)
    Given Click on ToolTip and Verify tooltip Account to Debit Instructions

  Scenario: Login - Auto Pay Credit Card Bill (Verify Details)
    Given User entered mandatory fields
      And User Click on Continue Button
      And User is moved to verify request details
      And Click on Terms and Conditions user navigate to Public site Terms and Conditions
    Then Validate Review page for BMO Bank