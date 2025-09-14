@Web-Sanity-StopPayment
Feature: Check Stop Payment Post Sign In

  #Happy Flow Start

    @CDB_SAN_StopPayment_0001
  Scenario: Launch and Verify Account Services Hub Post Sign In
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Bank Account
    And Wait For Bank Account Details Screen to Load
    And Account Details - User Click on Manage button for Credit Card
    And Wait For Manage Details Screen to Load

    @CDB_SAN_StopPayment_0002
  Scenario: Check Stop Payment Flow With Single Cheque Option Selected
    Given Stop Payment Takeover Is Not Opened
    When User Click on Stop Payment Card From Manage Page
    And Verify Stop Payment Takeover Opened
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Single Cheque" Option Selected
    And Verify Stop Payment Form Components
    And User Enters Valid Data to Stop Payment Form
    And User Click on Stop Payment Takeover Primary Button
    And User is on Stop Payment Takeover on Step "2"
    And Verify Stop Payment Takeover on Step "2"
    And Verify Stop Payment Details Based on Data Provided by User
    And User Click on Stop Payment Takeover Primary Button
    And User is on Stop Payment Takeover on Step "3"
    And Verify Stop Payment Takeover on Step "3"
    And Verify Stop Payment Confirmation Details
    And User Click on Stop Payment Takeover Primary Button
    And Wait For Manage Details Screen to Load

    @CDB_SAN_StopPayment_0003
  Scenario: Check Stop Payment Flow With Series Of Cheques Option Selected
    Given Stop Payment Takeover Is Not Opened
    When User Click on Stop Payment Card From Manage Page
    And Verify Stop Payment Takeover Opened
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Series Of Cheques" Option Selected
    And Verify Stop Payment Form Components
    And User Enters Valid Data to Stop Payment Form
    And User Click on Stop Payment Takeover Primary Button
    And User is on Stop Payment Takeover on Step "2"
    And Verify Stop Payment Takeover on Step "2"
    And Verify Stop Payment Details Based on Data Provided by User
    And User Click on Stop Payment Takeover Primary Button
    And User is on Stop Payment Takeover on Step "3"
    And Verify Stop Payment Takeover on Step "3"
    And Verify Stop Payment Confirmation Details
    And User Click on Stop Payment Takeover Primary Button
    And Wait For Manage Details Screen to Load

    @CDB_SAN_StopPayment_0004
  Scenario: Check Stop Payment Flow With Pre-Authorized Debit Option Selected
    Given Stop Payment Takeover Is Not Opened
    When User Click on Stop Payment Card From Manage Page
    And Verify Stop Payment Takeover Opened
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Pre-Authorized Debit" Option Selected
    And Verify Stop Payment Form Components
    And User Enters Valid Data to Stop Payment Form
    And User Click on Stop Payment Takeover Primary Button
    And User is on Stop Payment Takeover on Step "2"
    And Verify Stop Payment Takeover on Step "2"
    And Verify Stop Payment Details Based on Data Provided by User
    And User Click on Stop Payment Takeover Primary Button
    And User is on Stop Payment Takeover on Step "3"
    And Verify Stop Payment Takeover on Step "3"
    And Verify Stop Payment Confirmation Details
    And User Click on Stop Payment Takeover Primary Button
    And Wait For Manage Details Screen to Load

  #Happy Flow End