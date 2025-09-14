@Web-Regression-AutoPayBill @BDBN-573 @BDBN-574 @BDBN-575 @BDBN-1496 @BDBN-1781 @BDBN-3652
Feature: BDBN - Web - Regression - Auto Pay Credit Card Bill

  @APCC0004
  Scenario: Login - Auto Pay Credit Card Bill (Initial view)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Account Type Credit Card
      And Wait For Account Details Screen to Load
      And Account Details - User Click on Manage button for Credit Card
      And User click on Auto Pay card
    Then Verify Auto Pay Credit Card Bill Header
      And Verify Auto Pay Credit Card Bill Explanatory Text
      And Verify Tool Tip for Account to Debit

  @APCC0005
  Scenario: Login - Auto Pay Credit Card Bill (Error Fields)
    Given Verify Auto Pay Credit Card Bill Header
    When User Click on Continue Button
    Then Check Inline error for all fields

  @APCC0004
  Scenario: Login - Auto Pay Credit Card Bill (Enter data for Mandatory fields)
    Given Verify Auto Pay Credit Card Bill Header
    When Click Drop down for Account to Debit and verify list of Account to Debit
    Then Click Drop down for Payment Options and Verify Payment Options

  @APCC0007
  Scenario: Login - Auto Pay Credit Card Bill (Tool Tip - Account to Debit)
    Given Verify Auto Pay Credit Card Bill Header
    When Click on ToolTip and Verify tooltip Account to Debit Instructions


  @APCC0002 @APCC0005 @APCC0006
  Scenario: Login - Auto Pay Credit Card Bill (Verify Details)
    Given Verify Auto Pay Credit Card Bill Header
    When User entered mandatory fields
      And User Click on Continue Button

  @APCC0004 @APCC0002 @APCC0008
  Scenario: Login - Auto Pay Credit Card Bill (Success sent on BMO to BMO scenario)
    Given User is moved to verify request details
      And Click on Terms and Conditions user navigate to Public site Terms and Conditions
      Then Validate Review page for BMO Bank
      And User Click on I Agree Button
      And Validate Confirmation Page for BMO Bank
      And User Click On GotIt Button


  @APCC0001 @APCC0005
  Scenario: Login - Auto Pay Credit Card Bill (Other Bank Error Fields and enter proper fields)
    Given User click on Auto Pay card
      And Verify Auto Pay Credit Card Bill Header
      And Verify Auto Pay Credit Card Bill Explanatory Text
      And Verify Tool Tip for Account to Debit
    When User validate errors and enter fields for Other Financial Institution
    Then Validate InLine Errors for Other Bank are empty after proper values entered
      And User Click on Continue Button
      And User is moved to verify request details
      And Click on Terms and Conditions user navigate to Public site Terms and Conditions


  @APCC0008
  Scenario: Login - Auto Pay Credit Card Bill (Other Bank Verify Page and Success Flow)
    Given User is moved to verify request details
    When Validate Review page for Other Bank
      And User Click on I Agree Button
    Then Validate Confirmation Page for Other Bank
      And User Click On GotIt Button
