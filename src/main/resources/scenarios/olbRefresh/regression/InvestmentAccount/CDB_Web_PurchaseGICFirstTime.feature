@Web-Regression-PurchaseGICFT @BDBN-6494 @BDBN-4743 @BDBN-7951 @BDBN-8504 @BDBN-4744 @BDBN-4683 @BDBN-7770 @BDBN-8263 @BDBN-3229 @BDBN-8233

Feature: Check Purchase GIC Post Sign In for First Time Investment

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  #Happy Flow Start

  Scenario: Launch and Verify Purchase GIC Link for First Time Investment
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    Then User Click on Purchase GIC Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PGICFT0002
  Scenario: Check Purchase GIC Flow With BMO Air Miles GIC Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Air Miles GIC" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICFT0003
  Scenario: Check Purchase GIC Flow With BMO Cashable Rate Riser GIC Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICFT0004
  Scenario: Check Purchase GIC Flow With BMO Guaranteed Investment Certificate GIC Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Guaranteed Investment Certificate GIC" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICFT0005
  Scenario: Check Purchase GIC Flow With BMO Rate Optimizer Max GIC Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Rate Optimizer Max GIC" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICFT0006
  Scenario: Check Purchase GIC Flow With BMO Rate Optimizer Plus GIC Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Rate Optimizer Plus GIC" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICFT0007
  Scenario: Check Purchase GIC Flow With BMO Rate Riser MAX GIC Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Rate Riser MAX GIC" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICFT0008
  Scenario: Check Purchase GIC Flow With BMO Rate Riser PLUS GIC Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Rate Riser PLUS GIC" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICFT0009
  Scenario: Check Purchase GIC Flow With BMO Redeemable Short Term Investment Certificate Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Redeemable Short Term Investment Certificate" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICFT0010
  Scenario: Check Purchase GIC Flow With BMO Term Deposit Receipt Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Term Deposit Receipt" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICFT0011
  Scenario: Check Purchase GIC Flow With BMO US Dollar Redeemable Short Term Investment Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO US Dollar Redeemable Short Term Investment" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICFT0012
  Scenario: Check Purchase GIC Flow With BMO US Dollar Term Deposit Receipt Investment Option Selected for First Time Investment
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO US Dollar Term Deposit Receipt" Investment Option Selected and Has an Existing GIC "False"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And Verify Purchase GIC Percentage Details on Step "1"
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And Verify Purchase GIC Percentage Details on Step "2"
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And Verify Purchase GIC Percentage Details on Step "3"
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  #Happy Flow End