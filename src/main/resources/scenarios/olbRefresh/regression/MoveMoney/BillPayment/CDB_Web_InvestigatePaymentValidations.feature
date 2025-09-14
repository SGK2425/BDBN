@Web-Regression-InvestigatePaymentVal @BDBN-1356 @BDBN-1357 @BDBN-1358 @BDBN-2294 @BDBN-4856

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

  #Required Field Validations Start

  @BSAIP03
  Scenario: Check Required Field Validations For Investigate Payment
    Given Investigate Payment Takeover Is Not Opened
    And User is on Payment Activity Tab Under Bill Payment Hub Page
    When User Click on Investigate Payment Link From Payment Activity Tab Under Bill Payment Hub Page
    And Verify Investigate Payment Takeover Opened
    And User is on Investigate Payment Takeover on Step "1"
    And Verify Investigate Payment Takeover on Step "1"
    And Verify Investigate Payment Form Initial View
    Then User Initiate Investigate Payment
    And User Click on Investigate Payment Takeover Primary Button
    And Verify Investigate Payment Required Field Validation
    And User Click on Investigate Payment Takeover Exit Button
    And User Click on Investigate Payment Confirm Cancellation Leave Button
    And User is on Payment Activity Tab Under Bill Payment Hub Page

  #Required Field Validations End

  #Format Field Validations Start

  @BSAIP04
  Scenario: Check Format Field Validations For Investigate Payment
    Given Investigate Payment Takeover Is Not Opened
    And User is on Payment Activity Tab Under Bill Payment Hub Page
    When User Click on Investigate Payment Link From Payment Activity Tab Under Bill Payment Hub Page
    And Verify Investigate Payment Takeover Opened
    And User is on Investigate Payment Takeover on Step "1"
    And Verify Investigate Payment Takeover on Step "1"
    And Verify Investigate Payment Form Initial View
    Then User Initiate Investigate Payment
    And User Click on Investigate Payment Takeover Primary Button
    And Verify Investigate Payment Format Field Validation
    And User Click on Investigate Payment Takeover Exit Button
    And User Click on Investigate Payment Confirm Cancellation Leave Button
    And User is on Payment Activity Tab Under Bill Payment Hub Page

  #Format Field Validations Start