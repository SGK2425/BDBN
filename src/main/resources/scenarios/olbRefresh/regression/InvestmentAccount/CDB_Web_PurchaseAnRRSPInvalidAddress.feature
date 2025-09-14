@Web-Regression-PurchaseAnRRSPInvalidAdd @BDBN-7095

Feature: Check Purchase an RRSP Post Sign In With Invalid Address

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  #Happy Flow Start

  Scenario: Launch and Verify Purchase an RRSP Link With Invalid Address
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    Then User Click on Purchase an RRSP Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PRRSPIA0001
  Scenario: Check Purchase an RRSP Flow With BMO Cashable Rate Riser GIC Investment Option Selected With Invalid Address
    Given Purchase an RRSP Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase an RRSP Link on Account Summary Page
    And Verify Purchase an RRSP Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase an RRSP Form
    And User Click on Purchase an RRSP Takeover Primary Button on Step "0"
    Then Verify Problem With Your Address Screen Appears on Purchase an RRSP Takeover

  #Happy Flow End