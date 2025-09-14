@Web-Regression-StopPaymentEdit @BDBN-1359 @BDBN-1360 @BDBN-1361 @BDBN-1362 @BDBN-1363 @BDBN-1364 @BDBN-1365 @BDBN-1366 @BDBN-1367
Feature: Check Stop Payment Post Sign In

  Scenario: Launch and Verify Account Services Hub Post Sign In
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Bank Account
    And Wait For Bank Account Details Screen to Load
    And User Click on Account Services Tab From Bank Account Details Screen
    And User is on Bank Account Services Hub Page

  #Alternate Flow With Editing Data Start

  @BASP011
  Scenario: Check Stop Payment Edit Flow With Single Cheque Option Selected And Then Switched To Series Of Cheques Option
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    When User Click on Stop Payment Card From Account Services Hub Page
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
    And User Click on Stop Payment Takeover Edit Button
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Data Still Persists
    And User Initiate Stop Payment With "Series Of Cheques" Option Selected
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
    And User Click on Account Services Tab From Bank Account Details Screen
    And User is on Bank Account Services Hub Page

  @BASP012
  Scenario: Check Stop Payment Edit Flow With Series Of Cheques Option Selected And Then Switched To Pre-Authorized Debit Option
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    When User Click on Stop Payment Card From Account Services Hub Page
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
    And User Click on Stop Payment Takeover Edit Button
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Data Still Persists
    And User Initiate Stop Payment With "Pre-Authorized Debit" Option Selected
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
    And User Click on Account Services Tab From Bank Account Details Screen
    And User is on Bank Account Services Hub Page

  @BASP013
  Scenario: Check Stop Payment Edit Flow With Pre-Authorized Debit Option Selected And Then Switched To Single Cheque Option
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    When User Click on Stop Payment Card From Account Services Hub Page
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
    And User Click on Stop Payment Takeover Edit Button
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Data Still Persists
    And User Initiate Stop Payment With "Single Cheque" Option Selected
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
    And User Click on Account Services Tab From Bank Account Details Screen
    And User is on Bank Account Services Hub Page

  #Alternate Flow With Editing Data End