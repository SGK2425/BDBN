@Web-Prod-PurchaseGIC

Feature: Check Purchase GIC Post Sign In for Existing GIC Customer

  #Happy Flow Start

  Scenario: Launch and Verify Purchase GIC Link for Existing GIC Customer
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
      And Verify Purchase GIC Takeover Opened


  Scenario: Check Purchase GIC Flow With Dynamic Investment Option Selected for Existing GIC Customer
    Given User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
      And User Click on Purchase GIC Takeover Primary Button on Step "0"
      And User is on Purchase GIC Takeover on Step "1"
      And Verify Purchase GIC Takeover on Step "1"
      And Verify Purchase GIC Form Initial View
    Then User Initiate Purchase GIC With "Dynamic" Investment Option Selected and Has an Existing GIC "True"
      And Verify Purchase GIC Form Components
      And User Enters Valid Data to Purchase GIC Form
      And Verify Purchase GIC Percentage Details on Step "1"
      And User Click on Purchase GIC Takeover Primary Button on Step "1"
      And User is on Purchase GIC Takeover on Step "2"
      And Verify Purchase GIC Takeover on Step "2"
      And Verify Purchase GIC Details Based on Data Provided by User
      And Verify Purchase GIC Percentage Details on Step "2"
      And User Click on Purchase GIC Takeover Exit Button on Step "2"
      And Verify Purchase GIC Confirm Cancellation Components on Step "2"
      And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "2"
      And Wait For Account Summary Screen to Load

  #Happy Flow End