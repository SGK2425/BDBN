@Web-Regression-PurchaseGICAlt

Feature: Check Purchase GIC Post Sign In for Alternate Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Purchase GIC Link for Alternate Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    Then User Click on Purchase GIC Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  #Alternate Flow With Exit Stay/Leave Start

  @PGICA0001
  Scenario: Check User Exit Purchase GIC Takeover Without Entering Data on Step 0
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    Then User Click on Purchase GIC Takeover Exit Button on Step "0"
    And Verify Purchase GIC Confirm Cancellation Components on Step "0"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PGICA0002
  Scenario: Check User Exit Purchase GIC Takeover Without Entering Data on Step 1
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    Then User Click on Purchase GIC Takeover Exit Button on Step "1"
    And Wait For Account Summary Screen to Load

  @PGICA0003
  Scenario: Check User Exit Purchase GIC Takeover After Entering Data on Step 1
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Exit Button on Step "1"
    And Wait For Account Summary Screen to Load

  @PGICA0004
  Scenario: Check User Exit Purchase GIC Takeover After Entering Data on Step 2
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And Verify Purchase GIC Confirm Cancellation Components on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICA0005
  Scenario: Check User Stay on Purchase GIC Takeover
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    Then User Click on Purchase GIC Takeover Exit Button on Step "0"
    And Verify Purchase GIC Confirm Cancellation Components on Step "0"
    And User Click on Purchase GIC Confirm Cancellation Stay Button on Step "0"
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Exit Button on Step "1"
    And Verify Purchase GIC Confirm Cancellation Components on Step "1"
    And User Click on Purchase GIC Confirm Cancellation Stay Button on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And Verify Purchase GIC Confirm Cancellation Components on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Stay Button on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  #Alternate Flow With Exit Stay/Leave End