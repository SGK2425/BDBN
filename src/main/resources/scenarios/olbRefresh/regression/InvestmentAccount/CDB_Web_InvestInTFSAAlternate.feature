@Web-Regression-InvestInTFSAAlt @BDBN-2439 @BDBN-5629 @BDBN-5579 @BDBN-5334 @BDBN-5357 @BDBN-5821 @BDBN-5743 @BDBN-5121 @BDBN-5122

Feature: Check Invest in TFSA Post Sign In for Alternate Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Invest in TFSA Link for Alternate Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    Then User Click on Invest in TFSA Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  #Alternate Flow With Exit Stay/Leave Start

  @IITFSA0010
  Scenario: Check User Exit Invest in TFSA Takeover Without Entering Data on Step 0
    Given Invest in TFSA Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True"
    Then User Click on Invest in TFSA Takeover Exit Button on Step "0"
    And Verify Invest in TFSA Confirm Cancellation Components on Step "0"
    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "0"
    And Wait For Account Summary Screen to Load

  @IITFSA0011
  Scenario: Check User Exit Invest in TFSA Takeover Without Entering Data on Step 1
    Given Invest in TFSA Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True"
    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
    And User is on Invest in TFSA Takeover on Step "1"
    And Verify Invest in TFSA Takeover on Step "1"
    Then User Click on Invest in TFSA Takeover Exit Button on Step "1"
    #And Verify Invest in TFSA Confirm Cancellation Components on Step "1"
    #And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  @IITFSA0012
  Scenario: Check User Exit Invest in TFSA Takeover After Entering Data on Step 1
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
    And User Enters Valid Data to Invest in TFSA Form
    And User Click on Invest in TFSA Takeover Exit Button on Step "1"
    And Verify Invest in TFSA Confirm Cancellation Components on Step "1"
    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "1"
    And Wait For Account Summary Screen to Load

  @IITFSA0013
  Scenario: Check User Exit Invest in TFSA Takeover After Entering Data on Step 2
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
    And User Enters Valid Data to Invest in TFSA Form
    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
    And User is on Invest in TFSA Takeover on Step "2"
    And Verify Invest in TFSA Takeover on Step "2"
    And Verify Invest in TFSA Details Based on Data Provided by User
    And User Click on Invest in TFSA Takeover Exit Button on Step "2"
    And Verify Invest in TFSA Confirm Cancellation Components on Step "2"
    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  @IITFSA0014
  Scenario: Check User Stay on Invest in TFSA Takeover
    Given Invest in TFSA Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True"
    Then User Click on Invest in TFSA Takeover Exit Button on Step "0"
    And Verify Invest in TFSA Confirm Cancellation Components on Step "0"
    And User Click on Invest in TFSA Confirm Cancellation Stay Button on Step "0"
    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
    And User is on Invest in TFSA Takeover on Step "1"
    And Verify Invest in TFSA Takeover on Step "1"
    And Verify Invest in TFSA Form Initial View
    Then User Initiate Invest in TFSA and Has an Existing TFSA "True"
    And User Enters Valid Data to Invest in TFSA Form
    And User Click on Invest in TFSA Takeover Exit Button on Step "1"
    And Verify Invest in TFSA Confirm Cancellation Components on Step "1"
    And User Click on Invest in TFSA Confirm Cancellation Stay Button on Step "1"
    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
    And User is on Invest in TFSA Takeover on Step "2"
    And Verify Invest in TFSA Takeover on Step "2"
    And Verify Invest in TFSA Details Based on Data Provided by User
    And User Click on Invest in TFSA Takeover Exit Button on Step "2"
    And Verify Invest in TFSA Confirm Cancellation Components on Step "2"
    And User Click on Invest in TFSA Confirm Cancellation Stay Button on Step "2"
    And User Click on Invest in TFSA Takeover Primary Button on Step "2"
    And User is on Invest in TFSA Takeover on Step "3"
    And Verify Invest in TFSA Takeover on Step "3"
    And Verify Invest in TFSA Confirmation Details
    And User Click on Invest in TFSA Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @IITFSA0015
  Scenario: Check Invest in TFSA Step 0 Navigation Links When User Confirms that He Will be the Only One Using this Account as "True"
    Given Invest in TFSA Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True"
    Then Verify the Navigation Links on Invest in TFSA Takeover Initial Step
    And User Click on Invest in TFSA Takeover Exit Button on Step "0"
    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "0"
    And Wait For Account Summary Screen to Load

  @IITFSA0016
  Scenario: Check User Exit Invest in TFSA Takeover on Step 1 to Update Contact Details
    Given Invest in TFSA Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Invest in TFSA Link on Account Summary Page
    And Verify Invest in TFSA Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True"
    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
    And User is on Invest in TFSA Takeover on Step "1"
    And Verify Invest in TFSA Takeover on Step "1"
    Then Verify Update Contact Details Navigation from Invest in TFSA Takeover

  #Alternate Flow With Exit Stay/Leave End