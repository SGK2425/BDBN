@Web-Regression-BalanceTransferAlt @BDBN-564 @BDBN-565 @BDBN-566 @BDBN-4851
Feature: Check Balance Transfer from Other FI or CC Post Sign In

  Scenario: Launch and Verify Balance Transfer Quick Link on Overview Tab for Alternate Flow
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    And Wait for Manage Card Tab to load

  #Alternate Flow With Different Number of Balance Transfer Start

  @BTF0004
  Scenario: Check Balance Transfer Flow With 2 Balance Transfers
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "2" Balance Transfer(s)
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

  @BTF0005
  Scenario: Check Balance Transfer Flow With 1 Balance Transfer
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "1" Balance Transfer(s)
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

  #Alternate Flow With Different Number of Balance Transfer Start

  #Alternate Flow With Exit Start

  @BTF0007
  Scenario: Check User Exit Balance Transfer Takeover Without Entering Data on Step 1
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Click on Balance Transfer Takeover Exit Button
    And Wait for Manage Card Tab to load

  @BTF0008
  Scenario: Check User Exit Balance Transfer Takeover After Entering Data on Step 1
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "3" Balance Transfer(s)
    And User Enters Valid Data to Balance Transfer Form
    And User Click on Balance Transfer Takeover Exit Button
    And Verify Balance Transfer Confirm Cancellation Components
    And User Click on Balance Transfer Confirm Cancellation Leave Button
    And Wait for Manage Card Tab to load

  @BTF0009
  Scenario: Check User Exit Balance Transfer Takeover After Entering Data on Step 2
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
    And User Click on Balance Transfer Takeover Exit Button
    And Verify Balance Transfer Confirm Cancellation Components
    And User Click on Balance Transfer Confirm Cancellation Leave Button
    And Wait for Manage Card Tab to load

  @BTF0010
  Scenario: Check User Stay on Balance Transfer Takeover
    Given Balance Transfer Takeover Is Not Opened
    When User Click on Balance Transfer Card on Manage Page
    And Verify Balance Transfer Takeover Opened
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    Then User Initiate "3" Balance Transfer(s)
    And User Enters Valid Data to Balance Transfer Form
    And User Click on Balance Transfer Takeover Exit Button
    And Verify Balance Transfer Confirm Cancellation Components
    And User Click on Balance Transfer Confirm Cancellation Stay Button
    And User Click on Balance Transfer Takeover Primary Button
    And User is on Balance Transfer Takeover on Step "2"
    And Verify Balance Transfer Takeover on Step "2"
    And Verify Balance Transfer Details Based on Data Provided by User
    And User Click on Balance Transfer Takeover Exit Button
    And Verify Balance Transfer Confirm Cancellation Components
    And User Click on Balance Transfer Confirm Cancellation Stay Button
    And User Click on Balance Transfer Takeover Primary Button
    And User is on Balance Transfer Takeover on Step "3"
    And Verify Balance Transfer Takeover on Step "3"
    And Verify Balance Transfer Confirmation Details
    And User Click on Balance Transfer Takeover Primary Button
    And Wait for Manage Card Tab to load

  #Alternate Flow With Exit Start