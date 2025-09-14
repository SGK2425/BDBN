@Web-Prod-PurchaseAnRRSPFT

Feature: Check Purchase an RRSP Post Sign In for First Time Investment

  #Happy Flow Start

  Scenario: Launch and Verify Purchase an RRSP Link for First Time Investment
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened

  Scenario: Check Purchase an RRSP Flow With Dynamic Investment Option Selected for First Time Investment
    Given User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    And User is on Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Takeover on Step "1"
    And Verify Purchase an RRSP Form Initial View
    Then User Initiate Purchase an RRSP With "Dynamic" Investment Option Selected and Has an Existing RRSP "False"
    And Verify Purchase an RRSP Form Components
    And User Enters Valid Data to Purchase an RRSP Form
    And Verify Purchase an RRSP Percentage Details on Step "1"
    And User Click on Purchase an RRSP Takeover Primary Button on Step "1"
    And User is on Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Takeover on Step "2"
    And Verify Purchase an RRSP Details Based on Data Provided by User
    And Verify Purchase an RRSP Percentage Details on Step "2"
    And User Click on Purchase an RRSP Takeover Exit Button on Step "2"
    And Verify Purchase an RRSP Confirm Cancellation Components on Step "2"
    And User Click on Purchase an RRSP Confirm Cancellation Leave Button on Step "2"
    And Wait For Account Summary Screen to Load

  #Happy Flow End