@Web-Regression-BalanceTransferVal @BDBN-564 @BDBN-565 @BDBN-566 @BDBN-4851
Feature: Check Balance Transfer from Other FI or CC Post Sign In

  Scenario: Launch and Verify Balance Transfer Quick Link on Overview Tab for Validation Flow
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And Account Details - User Click on Manage button for Credit Card
    Then Account Details - Wait For Manage your Credit card page to load
  #Alternate Flow With Max Amount Exceeds Banner Error Start

  @BTF0006
  Scenario: Check Balance Transfer Error Banner
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "3" Balance Transfer(s)
    And User Enters Valid Data to Balance Transfer Form
    And User Changed the Transfer Amount Greater Then Available Limit on Balance Transfer "1" Form
    And User Click on Balance Transfer Takeover Primary Button
    And Verify Available Balance Transfer Error Banner Appear on Balance Transfer Form
    And User Click on Balance Transfer Takeover Exit Button
    And User Click on Balance Transfer Confirm Cancellation Leave Button
    And Account Details - Wait For Manage your Credit card page to load

  #Alternate Flow With Max Amount Exceeds Banner Error Start

  #Required Field Validations Start

  @BTF0012
  Scenario: Check Required Field Validations For Balance Transfer
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "3" Balance Transfer(s)
    And User Click on Balance Transfer Takeover Primary Button
    And Verify Balance Transfer Required Field Validation
    And User Click on Balance Transfer Takeover Exit Button
    And User Click on Balance Transfer Confirm Cancellation Leave Button
    And Account Details - Wait For Manage your Credit card page to load

  Scenario: Check Account Number Required Field Validations For Balance Transfer
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "3" Balance Transfer(s)
    And User Click on Balance Transfer Takeover Primary Button
    And Verify Balance Transfer Account Number Required Field Validation
    And User Click on Balance Transfer Takeover Exit Button
    And User Click on Balance Transfer Confirm Cancellation Leave Button
    And Account Details - Wait For Manage your Credit card page to load

  #Required Field Validations End

  #Format Field Validations Start

  @BTF0013
  Scenario: Check Format Field Validations For Balance Transfer
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "3" Balance Transfer(s)
    And User Click on Balance Transfer Takeover Primary Button
    And Verify Balance Transfer Format Field Validation
    And User Click on Balance Transfer Takeover Exit Button
    And User Click on Balance Transfer Confirm Cancellation Leave Button
    And Account Details - Wait For Manage your Credit card page to load

  #Format Field Validations End