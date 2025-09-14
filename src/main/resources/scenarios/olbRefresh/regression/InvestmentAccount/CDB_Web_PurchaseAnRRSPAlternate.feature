@Web-Regression-PurchaseAnRRSPAlt @BDBN-4659 @BDBN-2440 @BDBN-3228 @BDBN-5943 @BDBN-5944 @BDBN-7765 @BDBN-6573 @BDBN-2441 @BDBN-6198 @BDBN-2442

Feature: Check Purchase an RRSP Post Sign In for Alternate Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Purchase an RRSP Link for Alternate Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    Then User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  #Alternate Flow With Exit Stay/Leave Start

  @PRRSP0022
  Scenario: Check User Exit Purchase an RRSP Takeover Without Entering Data on Step 0
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    Then User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And Verify Purchase an RRSP Confirm Cancellation Components on Step "0"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PRRSP0023
  Scenario: Check User Exit Purchase an RRSP Takeover Without Entering Data on Step 1
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    Then User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    #And Verify Purchase an RRSP Confirm Cancellation Components on Step "1"
    #And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  @PRRSP0024
  Scenario: Check User Exit Purchase an RRSP Takeover After Entering Data on Step 1
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And Wait For Account Summary Screen to Load

  @PRRSP0025
  Scenario: Check User Exit Purchase an RRSP Takeover After Entering Data on Step 2
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And User Click on Purchase an RRSP Takeover Exit Button on Step "2"
    And Verify Purchase an RRSP Confirm Cancellation Components on Step "2"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PRRSP0026
  Scenario: Check User Stay on Purchase an RRSP Takeover
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    Then User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And Verify Purchase an RRSP Confirm Cancellation Components on Step "0"
    And User Click on Purchase an RRSP Confirm Cancellation Stay Button on Step "0"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And Verify Purchase an RRSP Confirm Cancellation Components on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Stay Button on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And User Click on Purchase an RRSP Takeover Exit Button on Step "2"
    And Verify Purchase an RRSP Confirm Cancellation Components on Step "2"
    And User Click on Purchase an RRSP Confirm Cancellation Stay Button on Step "2"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "2"
    And User is on Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Confirmation Details
    And User Click on Purchase an RRSP Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  #Alternate Flow With Exit Stay/Leave End