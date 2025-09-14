@Web-Prod-InvestInTFSAFT

Feature: Check Invest in TFSA Post Sign In for First Time Investment

  #Happy Flow Start

  Scenario: Launch and Verify Invest in TFSA Link for First Time Investment
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened

  Scenario: Check Invest in TFSA Step 0 Content When User Confirms that He Will be the Only One Using this Account as "True"
    Given User Confirms that He Will be the Only One Using this Account as "True"
    Then Verify the Content on Invest in TFSA Takeover Initial Step
      And User Click on Invest in TFSA Takeover Exit Button on Step "0"
      And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "0"
      And Wait For Account Summary Screen to Load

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
    Then User Initiate Invest in TFSA and Has an Existing TFSA "False"
    And Verify Invest in TFSA Form Components
    And User Enters Valid Data to Invest in TFSA Form
    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
    And User is on Invest in TFSA Takeover on Step "2"
    And Verify Invest in TFSA Takeover on Step "2"
    And Verify Invest in TFSA Details Based on Data Provided by User
    And User Click on Invest in TFSA Takeover Exit Button on Step "2"
    And Verify Invest in TFSA Confirm Cancellation Components on Step "2"
    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  #Happy Flow End