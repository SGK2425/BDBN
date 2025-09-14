@Web-Regression-MortAccLumpSumPayVal @BDBN-2710 @BDBN-2711 @BDBN-2712
Feature: Check Mortgage Account Payments Hub Page Post Sign In

  #@MALSP stands for Mortgage Account Lump Sum Payment
  Scenario: Launch and Verify Mortgage Account Payments Hub Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Linked Mortgage Account to Select on Account Summary Page
    And Wait For Account Details Screen to Load
    When User Click on Payments Tab on Mortgage Details page
    Then User is on Mortgage Account Payments Hub Page

  #Required Field Validations Start

  @MALSP0002
  Scenario: Check Required Field Validations For Lump Sum Payment
    Given Lump Sum Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Lump Sum Payment Card Link
    And Verify Lump Sum Payment Takeover Opened
    And User is on Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Form Initial View
    Then User Initiate Lump Sum Payment
    And User Click on Lump Sum Payment Takeover Primary Button
    And Verify Lump Sum Payment Required Field Validation
    And User Click on Lump Sum Payment Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  #Required Field Validations End

  #Format Field Validations Start

  @MALSP0003
  Scenario: Check Format Field Validations For Lump Sum Payment
    Given Lump Sum Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Lump Sum Payment Card Link
    And Verify Lump Sum Payment Takeover Opened
    And User is on Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Form Initial View
    Then User Initiate Lump Sum Payment
    And User Click on Lump Sum Payment Takeover Primary Button
    And Verify Lump Sum Payment Format Field Validation
    And User Click on Lump Sum Payment Takeover Exit Button
    And User Click on Lump Sum Payment Confirm Cancellation Leave Button
    And User is on Mortgage Account Payments Hub Page

  #Format Field Validations Start