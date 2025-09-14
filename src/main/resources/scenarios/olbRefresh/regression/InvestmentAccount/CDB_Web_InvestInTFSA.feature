@Web-Regression-InvestInTFSA @BDBN-2439 @BDBN-5629 @BDBN-5579 @BDBN-5334 @BDBN-5357 @BDBN-5821 @BDBN-5743 @BDBN-5121 @BDBN-5122

Feature: Check Invest in TFSA Post Sign In

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  #Happy Flow Start

  @IITFSA0001
  Scenario: Launch and Verify Invest in TFSA Link
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    Then User Click on Invest in TFSA Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  @IITFSA0002
  Scenario: Check Invest in TFSA Step 0 Content When User Confirms that He Will be the Only One Using this Account as "True"
    Given Invest in TFSA Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True"
    Then Verify the Content on Invest in TFSA Takeover Initial Step
    And User Click on Invest in TFSA Takeover Exit Button on Step "0"
    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "0"
    And Wait For Account Summary Screen to Load

  @IITFSA0003
  Scenario: Check Invest in TFSA Step 0 Content When User Confirms that He Will be the Only One Using this Account as "False"
    Given Invest in TFSA Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "False"
    Then Verify the Content on Invest in TFSA Takeover Initial Step
    And User Click on Invest in TFSA Takeover Exit Button on Step "0"
    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "0"
    And Wait For Account Summary Screen to Load

  @IITFSA0004
  Scenario: Check Invest in TFSA Flow
    Given Invest in TFSA Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True"
    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
    And User is on Invest in TFSA Takeover on Step "1"
    And Verify Invest in TFSA Takeover on Step "1"
    And Verify Invest in TFSA Form Initial View
    Then User Initiate Invest in TFSA and Has an Existing TFSA "True"
    And Verify Invest in TFSA Form Components
    And User Enters Valid Data to Invest in TFSA Form
    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
    And User is on Invest in TFSA Takeover on Step "2"
    And Verify Invest in TFSA Takeover on Step "2"
    And Verify Invest in TFSA Details Based on Data Provided by User
    And User Click on Invest in TFSA Takeover Primary Button on Step "2"
    And User is on Invest in TFSA Takeover on Step "3"
    And Verify Invest in TFSA Takeover on Step "3"
    And Verify Invest in TFSA Confirmation Details
    And User Click on Invest in TFSA Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  #Happy Flow End