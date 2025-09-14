@Web-Regression-PurchaseAnRRSPImpInfo @BDBN-4659 @BDBN-2440 @BDBN-3228 @BDBN-5943 @BDBN-5944 @BDBN-7765 @BDBN-6573 @BDBN-2441 @BDBN-6198 @BDBN-2442

Feature: Check Purchase an RRSP Post Sign In for Important Information Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Purchase an RRSP Link for Important Information Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    Then User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  #Verify Important Information About Your Investment Start

  @PRRSP0019
  Scenario: Check Important Information About BMO Cashable Rate Riser GIC For Purchase an RRSP
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Important Information For Purchase an RRSP
    And Verify Important Information Links For Purchase an RRSP

  @PRRSP0020
  Scenario: Check Important Information About BMO Guaranteed Investment Certificate GIC For Purchase an RRSP
    Given User is on Purchase an RRSP Takeover on Step "2"
    And User Click on Purchase an RRSP Takeover Edit Button
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Guaranteed Investment Certificate GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Important Information For Purchase an RRSP
    And Verify Important Information Links For Purchase an RRSP

  Scenario: Check Important Information About BMO Rate Optimizer Max GIC For Purchase an RRSP
    Given User is on Purchase an RRSP Takeover on Step "2"
    And User Click on Purchase an RRSP Takeover Edit Button
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Rate Optimizer Max GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Important Information For Purchase an RRSP
    And Verify Important Information Links For Purchase an RRSP

  Scenario: Check Important Information About BMO Rate Optimizer Plus GIC For Purchase an RRSP
    Given User is on Purchase an RRSP Takeover on Step "2"
    And User Click on Purchase an RRSP Takeover Edit Button
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Rate Optimizer Plus GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Important Information For Purchase an RRSP
    And Verify Important Information Links For Purchase an RRSP

  Scenario: Check Important Information About BMO Rate Riser MAX GIC For Purchase an RRSP
    Given User is on Purchase an RRSP Takeover on Step "2"
    And User Click on Purchase an RRSP Takeover Edit Button
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Rate Riser MAX GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Important Information For Purchase an RRSP
    And Verify Important Information Links For Purchase an RRSP

  Scenario: Check Important Information About BMO Rate Riser PLUS GIC For Purchase an RRSP
    Given User is on Purchase an RRSP Takeover on Step "2"
    And User Click on Purchase an RRSP Takeover Edit Button
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Rate Riser PLUS GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Important Information For Purchase an RRSP
    And Verify Important Information Links For Purchase an RRSP

  Scenario: Check Important Information About BMO RRSP Premium Rate Savings Account For Purchase an RRSP
    Given User is on Purchase an RRSP Takeover on Step "2"
    And User Click on Purchase an RRSP Takeover Edit Button
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO RRSP Premium Rate Savings Account" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Important Information For Purchase an RRSP
    And Verify Important Information Links For Purchase an RRSP

  Scenario: Check Important Information About BMO Term Deposit Receipt For Purchase an RRSP
    Given User is on Purchase an RRSP Takeover on Step "2"
    And User Click on Purchase an RRSP Takeover Edit Button
    And User is on Purchase an RRSP Takeover on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Term Deposit Receipt" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Important Information For Purchase an RRSP
    And Verify Important Information Links For Purchase an RRSP

  #Verify Important Information About Your Investment End