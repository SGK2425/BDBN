@Web-Regression-MortAccLumpSumPayAlt @BDBN-2710 @BDBN-2711 @BDBN-2712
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

  #Alternate Flow With Exit Stay/Leave Start

  @MALSP0005
  Scenario: Check User Exit Lump Sum Payment Takeover Without Entering Data on Step 1
    Given Lump Sum Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Lump Sum Payment Card Link
    And Verify Lump Sum Payment Takeover Opened
    And User is on Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Takeover on Step "1"
    Then User Click on Lump Sum Payment Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  @MALSP0006
  Scenario: Check User Exit Lump Sum Payment Takeover After Entering Data on Step 1
    Given Lump Sum Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Lump Sum Payment Card Link
    And Verify Lump Sum Payment Takeover Opened
    And User is on Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Form Initial View
    Then User Initiate Lump Sum Payment
    And User Enters Valid Data to Lump Sum Payment Form
    And User Click on Lump Sum Payment Takeover Exit Button
    And Verify Lump Sum Payment Confirm Cancellation Components
    And User Click on Lump Sum Payment Confirm Cancellation Leave Button
    And User is on Mortgage Account Payments Hub Page

  @MALSP0007
  Scenario: Check User Exit Lump Sum Payment Takeover After Entering Data on Step 2
    Given Lump Sum Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Lump Sum Payment Card Link
    And Verify Lump Sum Payment Takeover Opened
    And User is on Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Form Initial View
    Then User Initiate Lump Sum Payment
    And User Enters Valid Data to Lump Sum Payment Form
    And User Click on Lump Sum Payment Takeover Primary Button
    And User is on Lump Sum Payment Takeover on Step "2"
    And Verify Lump Sum Payment Takeover on Step "2"
    And Verify Lump Sum Payment Details Based on Data Provided by User
    And User Click on Lump Sum Payment Takeover Exit Button
    And Verify Lump Sum Payment Confirm Cancellation Components
    And User Click on Lump Sum Payment Confirm Cancellation Leave Button
    And User is on Mortgage Account Payments Hub Page

  @MALSP0008
  Scenario: Check User Stay on Lump Sum Payment Takeover
    Given Lump Sum Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Lump Sum Payment Card Link
    And Verify Lump Sum Payment Takeover Opened
    And User is on Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Takeover on Step "1"
    And Verify Lump Sum Payment Form Initial View
    Then User Initiate Lump Sum Payment
    And User Enters Valid Data to Lump Sum Payment Form
    And User Click on Lump Sum Payment Takeover Exit Button
    And Verify Lump Sum Payment Confirm Cancellation Components
    And User Click on Lump Sum Payment Confirm Cancellation Stay Button
    And User Click on Lump Sum Payment Takeover Primary Button
    And User is on Lump Sum Payment Takeover on Step "2"
    And Verify Lump Sum Payment Takeover on Step "2"
    And Verify Lump Sum Payment Details Based on Data Provided by User
    And User Click on Lump Sum Payment Takeover Exit Button
    And Verify Lump Sum Payment Confirm Cancellation Components
    And User Click on Lump Sum Payment Confirm Cancellation Stay Button
    And User Click on Lump Sum Payment Takeover Primary Button
    And User is on Lump Sum Payment Takeover on Step "3"
    And Verify Lump Sum Payment Takeover on Step "3"
    And Verify Lump Sum Payment Confirmation Details
    And User Click on Lump Sum Payment Takeover Primary Button
    And User is on Mortgage Account Payments Hub Page

  #Alternate Flow With Exit Stay/Leave End