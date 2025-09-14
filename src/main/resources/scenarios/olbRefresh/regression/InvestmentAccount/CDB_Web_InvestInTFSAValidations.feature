@Web-Regression-InvestInTFSAVal @BDBN-2439 @BDBN-5629 @BDBN-5579 @BDBN-5334 @BDBN-5357 @BDBN-5821 @BDBN-5743 @BDBN-5121 @BDBN-5122

Feature: Check Invest in TFSA Post Sign In for Validations Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Invest in TFSA Link for Validations Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    Then User Click on Invest in TFSA Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  #Required Field Validations Start

  @IITFSA0005
  Scenario: Check Required Field Validations For Invest in TFSA on Initial View
    Given Invest in TFSA Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
    Then Verify Invest in TFSA Required Field Validation on Initial View
    And User Click on Invest in TFSA Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  @IITFSA0006
  Scenario: Check Required Field Validations For Invest in TFSA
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
    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
    And Verify Invest in TFSA Required Field Validation
    And User Click on Invest in TFSA Takeover Exit Button on Step "1"
    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  #Required Field Validations End

  #Format Field Validations Start

  @IITFSA0007
  Scenario: Check Format Field Validations For Invest in TFSA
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
    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
    And Verify Invest in TFSA Format Field Validation
    And User Click on Invest in TFSA Takeover Exit Button on Step "1"
    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  @IITFSA0008
  Scenario: Check Valid Sin Validations For Invest in TFSA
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
    And User Enters Invalid SIN to Invest in TFSA Form
    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
    And Verify Invest in TFSA Invalid SIN Format Field Validation
    And User Click on Invest in TFSA Takeover Exit Button on Step "1"
    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  #Format Field Validations Start