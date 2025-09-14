@Web-Prod-StopPayment
Feature: Check Stop Payment Post Sign In

  #Happy Flow Start

  Scenario: Launch and Verify Account Services Hub Post Sign In
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then Click on Chequing Account by Last 4 Digit
      And Wait For Bank Account Details Screen to Load
      And User Click on Account Services Tab From Bank Account Details Screen

  Scenario: Check Stop Payment Flow With Dynamic Option Selected
    Given User Click on Stop Payment Card From Account Services Hub Page
      And Verify Stop Payment Takeover Opened
      And User is on Stop Payment Takeover on Step "1"
      And Verify Stop Payment Takeover on Step "1"
      And Verify Stop Payment Form Initial View
    Then User Initiate Stop Payment With "Dynamic" Option Selected
      And Verify Stop Payment Form Components
      And User Enters Valid Data to Stop Payment Form
      And User Click on Stop Payment Takeover Primary Button
      And User is on Stop Payment Takeover on Step "2"
      And Verify Stop Payment Takeover on Step "2"
      And Verify Stop Payment Details Based on Data Provided by User
      And User Click on Stop Payment Takeover Exit Button
      And Verify Stop Payment Confirm Cancellation Components
      And User Click on Stop Payment Confirm Cancellation Leave Button

  #Happy Flow End