@Web-Regression-PurchaseAnRRSPVal @BDBN-4659 @BDBN-2440 @BDBN-3228 @BDBN-5943 @BDBN-5944 @BDBN-7765 @BDBN-6573 @BDBN-2441 @BDBN-6198 @BDBN-2442

Feature: Check Purchase an RRSP Post Sign In for Validations Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Purchase an RRSP Link for Validations Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    Then User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  #Required Field Validations Start

  @PRRSP0013
  Scenario: Check Required Field Validations For Purchase an RRSP on Initial View
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    Then Verify Purchase an RRSP Required Field Validation on Initial View
    And User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PRRSP0014
  Scenario: Check Required Field Validations For Purchase an RRSP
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
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And Verify Purchase an RRSP Required Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  @PRRSP0015
  Scenario: Check Job Related Required Field Validations For Purchase an RRSP
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And Verify Purchase an RRSP Job Related Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  #Required Field Validations End

  #Format Field Validations Start

  @PRRSP0016
  Scenario: Check Format Field Validations For Purchase an RRSP
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And Verify Purchase an RRSP Format Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  @PRRSP0017
  Scenario: Check Valid Sin Validations For Purchase an RRSP
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing RRSP "True"
    And Verify Purchase an RRSP Form Components
    And User Enters Valid Data to Purchase an RRSP Form
    And User Enters Invalid SIN to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And Verify Purchase an RRSP Invalid SIN Format Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  #Format Field Validations End

  #Amount Format Field Validations Start

  @PRRSP0018
  Scenario: Check Amount Format Field Validations For Purchase an RRSP With BMO Cashable Rate Riser GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Amount Format Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  Scenario: Check Amount Format Field Validations For Purchase an RRSP With BMO Guaranteed Investment Certificate GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Guaranteed Investment Certificate GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Amount Format Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  Scenario: Check Amount Format Field Validations For Purchase an RRSP With BMO Rate Optimizer Max GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Rate Optimizer Max GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Amount Format Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  Scenario: Check Amount Format Field Validations For Purchase an RRSP With BMO Rate Optimizer Plus GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Rate Optimizer Plus GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Amount Format Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  Scenario: Check Amount Format Field Validations For Purchase an RRSP With BMO Rate Riser MAX GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Rate Riser MAX GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Amount Format Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  Scenario: Check Amount Format Field Validations For Purchase an RRSP With BMO Rate Riser PLUS GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Rate Riser PLUS GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Amount Format Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  Scenario: Check Amount Format Field Validations For Purchase an RRSP With BMO RRSP Premium Rate Savings Account Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO RRSP Premium Rate Savings Account" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Amount Format Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  Scenario: Check Amount Format Field Validations For Purchase an RRSP With BMO Term Deposit Receipt Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Term Deposit Receipt" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Amount Format Field Validation
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  #Amount Format Field Validations End