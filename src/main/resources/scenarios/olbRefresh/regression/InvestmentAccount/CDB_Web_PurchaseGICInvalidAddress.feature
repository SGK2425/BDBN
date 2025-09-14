@Web-Regression-PurchaseGICInvalidAdd @BDBN-7095

Feature: Check Purchase GIC Post Sign In With Invalid Address

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  #Happy Flow Start

  Scenario: Launch and Verify Purchase GIC Link With Invalid Address
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    Then User Click on Purchase GIC Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PGICIA0001
  Scenario: Check Purchase GIC Flow With BMO Air Miles GIC Investment Option Selected With Invalid Address
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    Then Verify Problem With Your Address Screen Appears on Purchase GIC Takeover

  #Happy Flow End