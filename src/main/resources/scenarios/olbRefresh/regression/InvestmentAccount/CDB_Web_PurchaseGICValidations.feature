@Web-Regression-PurchaseGICVal @BDBN-6368

Feature: Check Purchase GIC Post Sign In for Validations Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Purchase GIC Link for Validations Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    Then User Click on Purchase GIC Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  #Required Field Validations Start

  @PGICV0001
  Scenario: Check Required Field Validations For Purchase GIC on Initial View
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    Then Verify Purchase GIC Required Field Validation on Initial View
    And User Click on Purchase GIC Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PGICV0002
  Scenario: Check Required Field Validations For Purchase GIC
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
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And Verify Purchase GIC Required Field Validation
    And User Click on Purchase GIC Takeover Exit Button on Step "1"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  @PGICV0003
  Scenario: Check Job Related Required Field Validations For Purchase GIC
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And Verify Purchase GIC Job Related Field Validation
    And User Click on Purchase GIC Takeover Exit Button on Step "1"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  #Required Field Validations End

  #Format Field Validations Start

  @PGICV0004
  Scenario: Check Format Field Validations For Purchase GIC
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And Verify Purchase GIC Format Field Validation
    And User Click on Purchase GIC Takeover Exit Button on Step "1"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  @PGICV0005
  Scenario: Check Valid Sin Validations For Purchase GIC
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
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And User Enters Invalid SIN to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And Verify Purchase GIC Invalid SIN Format Field Validation
    And User Click on Purchase GIC Takeover Exit Button on Step "1"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  #Format Field Validations End

#  #Amount Format Field Validations Start
#
#  @PGICV0006
#  Scenario: Check Amount Format Field Validations For Purchase GIC
#    Given Purchase GIC Takeover Is Not Opened
#    And Wait For Account Summary Screen to Load
#    When User Click on Purchase GIC Link on Account Summary Page
#    And Verify Purchase GIC Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
#    And User Click on Purchase GIC Takeover Primary Button on Step "0"
#    And User is on Purchase GIC Takeover on Step "1"
#    And Verify Purchase GIC Takeover on Step "1"
#    And Verify Purchase GIC Form Initial View
#    Then User Initiate Purchase GIC With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing GIC "True"
#    And User Enters Valid Data to Purchase GIC Form
#    And Verify Purchase GIC Amount Format Field Validation
#    And User Click on Purchase GIC Takeover Exit Button on Step "1"
#    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "1"
#    And Wait For Account Summary Screen to Load
#
#  #Amount Format Field Validations End