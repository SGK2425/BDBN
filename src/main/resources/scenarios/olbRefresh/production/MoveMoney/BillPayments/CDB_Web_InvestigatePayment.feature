@Web-Prod-InvestigatePayment

Feature: Check Investigate Payment Post Sign In

  #Happy Flow Start

  Scenario: Launch and Verify Investigate a Payment Link
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When Click on Bill Payments Link
    And Verify Tabs on Bill Payments screen
    And Click on Payment Activity Tab on Bill Payments screen
    Then Verify Payment Activity Tab
    And User is on Payment Activity Tab Under Bill Payment Hub Page

  Scenario: Check Investigate Payment Flow
    Given User Click on Investigate Payment Link From Payment Activity Tab Under Bill Payment Hub Page
    And Verify Investigate Payment Takeover Opened
    And User is on Investigate Payment Takeover on Step "1"
    And Verify Investigate Payment Takeover on Step "1"
    And Verify Investigate Payment Form Initial View
    Then User Initiate Investigate Payment
    And Verify Investigate Payment Form Components
    And User Enters Valid Data to Investigate Payment Form
    And User Click on Investigate Payment Takeover Primary Button
    And User is on Investigate Payment Takeover on Step "2"
    And Verify Investigate Payment Takeover on Step "2"
    And Verify Investigate Payment Details Based on Data Provided by User
    And User Click on Investigate Payment Takeover Exit Button
    And Verify Investigate Payment Confirm Cancellation Components
    And User Click on Investigate Payment Confirm Cancellation Leave Button
    And User is on Payment Activity Tab Under Bill Payment Hub Page

  #Happy Flow End