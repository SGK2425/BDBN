@Web-Regression-BalanceTransfer @BDBN-564 @BDBN-565 @BDBN-566 @BDBN-4851
Feature: Check Balance Transfer from Other FI or CC Post Sign In

  #Happy Flow Start
  @BTF0011
  Scenario: Launch and Verify Balance Transfer Quick Link on Overview Tab
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load

  Scenario: Check User navigate to Manage my Credit card page
    Given Balance Transfer Takeover Is Not Opened
    Then Account Details - User Click on Manage button for Credit Card
    And Account Details - Wait For Manage your Credit card page to load

  @BTF0001
  Scenario: Check Balance Transfer Takeover Form Components
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "3" Balance Transfer(s)
    And Verify Balance Transfer Form Components
    And User Click on Balance Transfer Takeover Exit Button
    And Account Details - Wait For Manage your Credit card page to load

  @BTF0002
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
    And Account Details - Wait For Manage your Credit card page to load

  #Happy Flow End