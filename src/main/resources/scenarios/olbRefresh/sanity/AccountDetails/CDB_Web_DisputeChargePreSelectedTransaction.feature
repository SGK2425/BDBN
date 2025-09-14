@Web-Sanity-DisputeChargePreSelectedTransaction
Feature: Check Dispute a Charge With Pre Selected Transaction Post Sign In

  @CDB_SAN_DisputeCharge_0001
  Scenario: Launch and Verify Transaction Details Page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And User Filter Disputable Transactions on Credit Card Transaction Details Page
    Then User Click on Transaction Link to Initiate Dispute a Charge
    And User is on Credit Card Transaction Details Page
    And User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And Verify Dispute Credit Card Transaction Modal Components
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User Click on Dispute a Charge Takeover Exit Button
    And User is on Credit Card Transaction Details Page

  #Happy Flow Start

  @CDB_SAN_DisputeCharge_0002
  Scenario: Check Dispute a Charge Flow With Cancelled Charge Option Selected
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Cancelled Charge" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @CDB_SAN_DisputeCharge_0003
  Scenario: Check Dispute a Charge Flow With Service Never Received Option Selected
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Service Never Received" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @CDB_SAN_DisputeCharge_0004
  Scenario: Check Dispute a Charge Flow With Double Charged Option Selected
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Double Charged" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @CDB_SAN_DisputeCharge_0005
  Scenario: Check Dispute a Charge Flow With Charged Wrong Amount Option Selected
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Charged Wrong Amount" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @CDB_SAN_DisputeCharge_0006
  Scenario: Check Dispute a Charge Flow With Never Received Refund Option Selected
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Never Received Refund" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @CDB_SAN_DisputeCharge_0007
  Scenario: Check Dispute a Charge Flow With Did Not Authorize Transaction Option Selected
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Did Not Authorize Transaction" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @CDB_SAN_DisputeCharge_0008
  Scenario: Check Dispute a Charge Flow With Other Reason Option Selected
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Other Reason" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  #Happy Flow End