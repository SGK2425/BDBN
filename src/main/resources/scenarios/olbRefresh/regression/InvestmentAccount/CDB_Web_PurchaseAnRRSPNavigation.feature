@Web-Regression-PurchaseAnRRSPNav @BDBN-4659 @BDBN-2440 @BDBN-3228 @BDBN-5943 @BDBN-5944 @BDBN-7765 @BDBN-6573 @BDBN-2441 @BDBN-6198 @BDBN-2442

Feature: Check Purchase an RRSP Post Sign In for Links Navigation Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Purchase an RRSP Link for Links Navigation Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    Then User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  #Alternate Navigation Flow Start

  @PRRSP0027
  Scenario: Check Purchase an RRSP Step 0 Navigation Links When User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    Then Verify the Navigation Links on Purchase an RRSP Takeover Initial Step
    And User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PRRSP0028
  Scenario: Check Purchase an RRSP Form Tooltips
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Tooltips
    And User Click on Purchase an RRSP Takeover Exit Button on Step "1"
    And Wait For Account Summary Screen to Load

  @PRRSP0029
  Scenario: Check User Exit Purchase an RRSP Takeover on Step 1 to Update Contact Details
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    Then Verify Update Contact Details Navigation from Purchase an RRSP Takeover

  #Alternate Navigation Flow Start