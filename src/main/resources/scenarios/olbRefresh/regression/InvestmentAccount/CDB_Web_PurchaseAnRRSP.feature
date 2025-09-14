@Web-Regression-PurchaseAnRRSP @BDBN-4659 @BDBN-2440 @BDBN-3228 @BDBN-5943 @BDBN-5944 @BDBN-7765 @BDBN-6573 @BDBN-2441 @BDBN-6198 @BDBN-2442 @BDBN-7157

Feature: Check Purchase an RRSP Post Sign In

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  #Happy Flow Start

  @PRRSP0001
  Scenario: Launch and Verify Purchase an RRSP Link
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    Then User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PRRSP0002
  Scenario: Check Purchase an RRSP Step 0 Content When User Confirms that He Will be the Only One Using this Account as "True"
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    Then Verify the Content on Purchase an RRSP Takeover Initial Step
    And User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PRRSP0003
  Scenario: Check Purchase an RRSP Step 0 Content When User Confirms that He Will be the Only One Using this Account as "False"
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "False" on Purchase an RRSP Form
    Then Verify the Content on Purchase an RRSP Takeover Initial Step
    And User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PRRSP0004
  Scenario: Check Purchase an RRSP Flow With Profile Details With BMO Cashable Rate Riser GIC Investment Option Selected
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Secure Forms - Purchase an RRSP Init
    And Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Contact Details on Step "1"
    Then User Initiate Purchase an RRSP With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing RRSP "True"
    And User Enters Valid Data to Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Contact Details on Step "2"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "2"
    And User is on Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Contact Details on Step "3"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PRRSP0005
  Scenario: Check Purchase an RRSP Flow With BMO Cashable Rate Riser GIC Investment Option Selected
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
    And Verify Purchase an RRSP Form Components
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Percentage Details on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And Verify Purchase an RRSP Percentage Details on Step "2"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "2"
    And User is on Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Confirmation Details
    And Verify Purchase an RRSP Percentage Details on Step "3"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PRRSP0006
  Scenario: Check Purchase an RRSP Flow With BMO Guaranteed Investment Certificate GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "BMO Guaranteed Investment Certificate GIC" Investment Option Selected and Has an Existing RRSP "True"
    And Verify Purchase an RRSP Form Components
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Percentage Details on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And Verify Purchase an RRSP Percentage Details on Step "2"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "2"
    And User is on Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Confirmation Details
    And Verify Purchase an RRSP Percentage Details on Step "3"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PRRSP0007
  Scenario: Check Purchase an RRSP Flow With BMO Rate Optimizer Max GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "BMO Rate Optimizer Max GIC" Investment Option Selected and Has an Existing RRSP "True"
    And Verify Purchase an RRSP Form Components
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Percentage Details on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And Verify Purchase an RRSP Percentage Details on Step "2"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "2"
    And User is on Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Confirmation Details
    And Verify Purchase an RRSP Percentage Details on Step "3"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PRRSP0008
  Scenario: Check Purchase an RRSP Flow With BMO Rate Optimizer Plus GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "BMO Rate Optimizer Plus GIC" Investment Option Selected and Has an Existing RRSP "True"
    And Verify Purchase an RRSP Form Components
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Percentage Details on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And Verify Purchase an RRSP Percentage Details on Step "2"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "2"
    And User is on Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Confirmation Details
    And Verify Purchase an RRSP Percentage Details on Step "3"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PRRSP0009
  Scenario: Check Purchase an RRSP Flow With BMO Rate Riser MAX GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "BMO Rate Riser MAX GIC" Investment Option Selected and Has an Existing RRSP "True"
    And Verify Purchase an RRSP Form Components
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Percentage Details on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And Verify Purchase an RRSP Percentage Details on Step "2"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "2"
    And User is on Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Confirmation Details
    And Verify Purchase an RRSP Percentage Details on Step "3"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PRRSP0010
  Scenario: Check Purchase an RRSP Flow With BMO Rate Riser PLUS GIC Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "BMO Rate Riser PLUS GIC" Investment Option Selected and Has an Existing RRSP "True"
    And Verify Purchase an RRSP Form Components
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Percentage Details on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And Verify Purchase an RRSP Percentage Details on Step "2"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "2"
    And User is on Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Confirmation Details
    And Verify Purchase an RRSP Percentage Details on Step "3"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PRRSP0011
  Scenario: Check Purchase an RRSP Flow With BMO RRSP Premium Rate Savings Account Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "BMO RRSP Premium Rate Savings Account" Investment Option Selected and Has an Existing RRSP "True"
    And Verify Purchase an RRSP Form Components
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Percentage Details on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And Verify Purchase an RRSP Percentage Details on Step "2"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "2"
    And User is on Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Confirmation Details
    And Verify Purchase an RRSP Percentage Details on Step "3"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PRRSP0012
  Scenario: Check Purchase an RRSP Flow With BMO Term Deposit Receipt Investment Option Selected
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "BMO Term Deposit Receipt" Investment Option Selected and Has an Existing RRSP "True"
    And Verify Purchase an RRSP Form Components
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Percentage Details on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And Verify Purchase an RRSP Percentage Details on Step "2"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "2"
    And User is on Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Takeover on Step "3"
    And Verify Purchase an RRSP Confirmation Details
    And Verify Purchase an RRSP Percentage Details on Step "3"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  #Happy Flow End