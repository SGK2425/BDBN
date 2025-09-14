@Web-Sanity-BalanceTransfer
Feature: CDB - Web - Sanity - Balance Transfer

  #Happy Flow Start
  @CDB_SAN_BalanceTransfer_0001
  Scenario: Launch to Balance Transfer
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And Navigate to Manage Card Tab
    And Wait for Manage Card Tab to load
    And Balance Transfer Takeover Is Not Opened
    And User Click on Balance Transfer Card on Manage Page

  @CDB_SAN_BalanceTransfer_0003
  Scenario: Check Balance Transfer Takeover Form Components
    Given Verify Balance Transfer Takeover Opened
    When User is on Balance Transfer Takeover on Step "1"
    Then Verify Balance Transfer Takeover on Step "1"
    And User Initiate "3" Balance Transfer(s)
    And Verify Balance Transfer Form Components
    And User Click on Balance Transfer Takeover Exit Button
    And Wait for Manage Card Tab to load

  @CDB_SAN_BalanceTransfer_0004
  Scenario: Check Balance Transfer Flow With 3 Balance Transfers
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "3" Balance Transfer(s)
    And User Enters Valid Data to Balance Transfer Form
    And User Click on Balance Transfer Takeover Primary Button
    And User is on Balance Transfer Takeover on Step "2"
    And Verify Balance Transfer Takeover on Step "2"
    And Verify Balance Transfer Details Based on Data Provided by User
    And User Click on Balance Transfer Takeover Primary Button
    And User is on Balance Transfer Takeover on Step "3"
    And Verify Balance Transfer Takeover on Step "3"
    And Verify Balance Transfer Confirmation Details
    And User Click on Balance Transfer Takeover Primary Button
    And Wait for Manage Card Tab to load

  #Happy Flow End
