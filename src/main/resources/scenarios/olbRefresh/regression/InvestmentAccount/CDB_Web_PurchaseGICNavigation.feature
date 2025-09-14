@Web-Regression-PurchaseGICNav

Feature: Check Purchase GIC Post Sign In for Links Navigation Flow

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - AddressInfo

  Scenario: Launch and Verify Purchase GIC Link for Links Navigation Flow
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    Then User Click on Purchase GIC Takeover Exit Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PGICN0001
  Scenario: Check Purchase GIC Step 0 Navigation Links When User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    Then Verify the Navigation Links on Purchase GIC Takeover Initial Step
    And User Click on Purchase GIC Takeover Exit Button on Step "0"
    And User Click on Purchase GIC Confirm Cancellation Leave Button on Step "0"
    And Wait For Account Summary Screen to Load

  @PGICN0002
  Scenario: Check Purchase GIC Form Tooltips
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Form Tooltips
    And User Click on Purchase GIC Takeover Exit Button on Step "1"
    And Wait For Account Summary Screen to Load

  @PGICN0003
  Scenario: Check User Exit Purchase GIC Takeover on Step 1 to Update Contact Details
    Given Purchase GIC Takeover Is Not Opened
    And Wait For Account Summary Screen to Load
    When User Click on Purchase GIC Link on Account Summary Page
    And Verify Purchase GIC Takeover Opened
    And User Confirms that He Will be the Only One Using this Account as "True" on Purchase GIC Form
    And User Click on Purchase GIC Takeover Primary Button on Step "0"
    And User is on Purchase GIC Takeover on Step "1"
    And Verify Purchase GIC Takeover on Step "1"
    Then Verify Update Contact Details Navigation from Purchase GIC Takeover