@Web-Regression-InvestInTFSAInvalidAdd @BDBN-7095

Feature: Check Invest in TFSA Post Sign In With Invalid Address

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  #Happy Flow Start

  Scenario: Launch and Verify Invest in TFSA Link With Invalid Address
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    Then User Click on Invest in TFSA Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  @TFSAIA0001
  Scenario: Check Invest in TFSA Flow With Invalid Address
    Given Invest in TFSA Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True"
    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
    Then Verify Problem With Your Address Screen Appears on Invest in TFSA Takeover

  #Happy Flow End