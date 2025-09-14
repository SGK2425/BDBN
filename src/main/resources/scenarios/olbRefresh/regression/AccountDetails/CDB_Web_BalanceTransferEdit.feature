@Web-Regression-BalanceTransferEdit @BDBN-564 @BDBN-565 @BDBN-566 @BDBN-4851
Feature: Check Balance Transfer from Other FI or CC Post Sign In

  Scenario: Launch and Verify Balance Transfer Quick Link on Overview Tab for Edit Flow
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And Account Details - User Click on Manage button for Credit Card
    Then Account Details - Wait For Manage your Credit card page to load

  #Alternate Flow With Editing Data Start

  @BTF0003
  Scenario: Check Balance Transfer Flow With Data Editing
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
    And User Click on Balance Transfer Takeover Edit Button
    And User is on Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Takeover on Step "1"
    And Verify Balance Transfer Form Data Still Persists
    And User Delete "1" Balance Transfer(s)
    And User Add "2" Balance Transfer(s)
    And User Edit Number "1" Balance Transfer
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

  #Alternate Flow With Editing Data End