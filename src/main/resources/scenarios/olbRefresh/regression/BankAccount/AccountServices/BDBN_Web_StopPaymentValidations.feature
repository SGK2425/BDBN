@Web-Regression-StopPaymentVal @BDBN-4855
Feature: Check Stop Payment Post Sign In

  Scenario: Launch and Verify Account Services Hub Post Sign In
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Bank Account
    And Wait For Bank Account Details Screen to Load
    And User Click on Account Services Tab From Bank Account Details Screen
    And User is on Bank Account Services Hub Page

  #Required Field Validations Start

  @BASP004
  Scenario: Check Required Field Validations For Payment Flow With Single Cheque Option Selected
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    When User Click on Stop Payment Card From Account Services Hub Page
    And Verify Stop Payment Takeover Opened
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Single Cheque" Option Selected
    And User Click on Stop Payment Takeover Primary Button
    And Verify Stop Payment Required Field Validation
    And User Click on Stop Payment Takeover Exit Button
    And User is on Bank Account Services Hub Page

  @BASP005
  Scenario: Check Required Field Validations For Payment Flow With Series Of Cheques Option Selected
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    When User Click on Stop Payment Card From Account Services Hub Page
    And Verify Stop Payment Takeover Opened
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Series Of Cheques" Option Selected
    And User Click on Stop Payment Takeover Primary Button
    And Verify Stop Payment Required Field Validation
    And User Click on Stop Payment Takeover Exit Button
    And User is on Bank Account Services Hub Page

  @BASP006
  Scenario: Check Required Field Validations For Payment Flow With Pre-Authorized Debit Option Selected
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    When User Click on Stop Payment Card From Account Services Hub Page
    And Verify Stop Payment Takeover Opened
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Pre-Authorized Debit" Option Selected
    And User Click on Stop Payment Takeover Primary Button
    And Verify Stop Payment Required Field Validation
    And User Click on Stop Payment Takeover Exit Button
    And User is on Bank Account Services Hub Page

  #Required Field Validations End

  #Format Field Validations Start

  @BASP007
  Scenario: Check Format Field Validations For Payment Flow With Single Cheque Option Selected
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    When User Click on Stop Payment Card From Account Services Hub Page
    And Verify Stop Payment Takeover Opened
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Single Cheque" Option Selected
    And User Click on Stop Payment Takeover Primary Button
    And Verify Stop Payment Format Field Validation
    And User Click on Stop Payment Takeover Exit Button
    And User Click on Stop Payment Confirm Cancellation Leave Button
    And User is on Bank Account Services Hub Page

  @BASP008
  Scenario: Check Format Field Validations For Payment Flow With Series Of Cheques Option Selected
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    When User Click on Stop Payment Card From Account Services Hub Page
    And Verify Stop Payment Takeover Opened
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Series Of Cheques" Option Selected
    And User Click on Stop Payment Takeover Primary Button
    And Verify Stop Payment Format Field Validation
    And User Click on Stop Payment Takeover Exit Button
    And User Click on Stop Payment Confirm Cancellation Leave Button
    And User is on Bank Account Services Hub Page

  @BASP009
  Scenario: Check Format Field Validations For Payment Flow With Pre-Authorized Debit Option Selected
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    When User Click on Stop Payment Card From Account Services Hub Page
    And Verify Stop Payment Takeover Opened
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Pre-Authorized Debit" Option Selected
    And User Click on Stop Payment Takeover Primary Button
    And Verify Stop Payment Format Field Validation
    And User Click on Stop Payment Takeover Exit Button
    And User Click on Stop Payment Confirm Cancellation Leave Button
    And User is on Bank Account Services Hub Page

  #Format Field Validations End

  #Banner Field Validations End

  @BASP010
  Scenario: Check Banner Error Check Number From And To Range For Series Of Cheques
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    When User Click on Stop Payment Card From Account Services Hub Page
    And Verify Stop Payment Takeover Opened
    And User is on Stop Payment Takeover on Step "1"
    And Verify Stop Payment Takeover on Step "1"
    And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Series Of Cheques" Option Selected
    And User Click on Stop Payment Takeover Primary Button
    And Verify Stop Payment Check Number From And To Range For Series Of Cheques
    And User Click on Stop Payment Takeover Exit Button
    And User Click on Stop Payment Confirm Cancellation Leave Button
    And User is on Bank Account Services Hub Page

  #Format Field Validations End