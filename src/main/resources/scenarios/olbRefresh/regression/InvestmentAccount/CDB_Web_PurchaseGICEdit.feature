@Web-Regression-PurchaseGICEdit

Feature: Check Purchase GIC Post Sign In for Edit Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Purchase GIC Link for Edit Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    Then User Click on Purchase GIC Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  #Alternate Flow With Editing Data Start

  @PGICE0001
  Scenario: Check Purchase GIC Edit Flow With BMO Air Miles GIC Option Selected And Then Switched To BMO Cashable Rate Riser GIC
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Air Miles GIC" Investment Option Selected and Has an Existing GIC "True"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And User Click on Purchase GIC Takeover Edit Button
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Data Still Persists
    Then User Initiate Purchase GIC With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  @PGICE0002
  Scenario: Check Purchase GIC Edit Flow With BMO Cashable Rate Riser GIC Option Selected And Then Switched To BMO Guaranteed Investment Certificate GIC
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "BMO Cashable Rate Riser GIC" Investment Option Selected and Has an Existing GIC "True"
    And Verify Purchase GIC Form Components
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And User Click on Purchase GIC Takeover Edit Button
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Data Still Persists
    Then User Initiate Purchase GIC With "BMO Guaranteed Investment Certificate GIC" Investment Option Selected and Has an Existing GIC "True"
    And User Enters Valid Data to Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "1"
    And User is on Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Takeover on Step "2"
    And Verify Purchase GIC Details Based on Data Provided by User
    And User Click on Purchase GIC Takeover Primary Button on Step "2"
    And User is on Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Takeover on Step "3"
    And Verify Purchase GIC Confirmation Details
    And User Click on Purchase GIC Takeover Primary Button on Step "3"
    And Wait For Account Summary Screen to Load

  #Alternate Flow With Editing Data End