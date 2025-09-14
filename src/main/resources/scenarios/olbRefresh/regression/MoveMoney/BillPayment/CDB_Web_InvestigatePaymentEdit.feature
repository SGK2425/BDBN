@Web-Regression-InvestigatePaymentEdit @BDBN-1356 @BDBN-1357 @BDBN-1358 @BDBN-2294 @BDBN-4856

Feature: Check Investigate Payment Post Sign In

  @BSAIP01
  Scenario: Launch and Verify Investigate a Payment Link
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When Click on Bill Payments Link
    And Verify Tabs on Bill Payments screen
    And Click on Payment Activity Tab on Bill Payments screen
    Then Verify Payment Activity Tab
    And User is on Payment Activity Tab Under Bill Payment Hub Page

  #Alternate Flow With Editing Data Start

  @BSAIP05
  Scenario: Check Investigate Payment Edit Flow
    Given Investigate Payment Takeover Is Not Opened
    And User is on Payment Activity Tab Under Bill Payment Hub Page
    When User Click on Investigate Payment Link From Payment Activity Tab Under Bill Payment Hub Page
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
    And User Click on Investigate Payment Takeover Edit Button
    And User is on Investigate Payment Takeover on Step "1"
    And Verify Investigate Payment Takeover on Step "1"
    And Verify Investigate Payment Form Data Still Persists
    Then User Initiate Investigate Payment Edit
    And Verify Investigate Payment Form Components
    And User Enters Valid Data to Investigate Payment Form
    And User Click on Investigate Payment Takeover Primary Button
    And User is on Investigate Payment Takeover on Step "2"
    And Verify Investigate Payment Takeover on Step "2"
    And Verify Investigate Payment Details Based on Data Provided by User
    And User Click on Investigate Payment Takeover Primary Button
    And User is on Investigate Payment Takeover on Step "3"
    And Verify Investigate Payment Takeover on Step "3"
    And Verify Investigate Payment Confirmation Details
    And User Click on Investigate Payment Takeover Primary Button
    And User is on Payment Activity Tab Under Bill Payment Hub Page

  #Alternate Flow With Editing Data End