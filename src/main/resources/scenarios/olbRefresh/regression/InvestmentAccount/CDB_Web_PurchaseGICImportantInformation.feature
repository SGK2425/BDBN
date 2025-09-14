@Web-Regression-PurchaseGICImpInfo @BDBN-7767 @BDBN-6203 @BDBN-6563

Feature: Check Purchase GIC Post Sign In for Important Information Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Purchase GIC Link for Important Information Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    Then User Click on Purchase GIC Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  #Verify Important Information About Your Investment Start

  @PGICII0001
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Air Miles GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0002
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0003
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Guaranteed Investment Certificate GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0004
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Rate Optimizer Max GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0005
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Rate Optimizer Plus GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0006
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Rate Riser MAX GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0007
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Rate Riser PLUS GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0008
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Redeemable Short Term Investment Certificate" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0009
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Short Term Investment Certificate" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0010
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO Term Deposit Receipt" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0011
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO US Dollar Redeemable Short Term Investment" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @PGICII0012
  Scenario: Check Important Information For Purchase GIC With BMO Air Miles GIC Investment Option Selected
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    Then User Initiate Purchase GIC With "BMO US Dollar Term Deposit Receipt" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Important Information For Purchase GIC
    And Verify Important Information Links For Purchase GIC
    And User Click on Purchase GIC Takeover Exit Button on Step "2"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  #Verify Important Information About Your Investment End