@Web-Regression-AccountServicesHub @BDBN-2180
Feature: Check Account Services Hub Post Sign In

  #Happy Flow Start

  @BASH001
  Scenario: Launch and Verify Account Services Hub Post Sign In
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Bank Account
    And Wait For Bank Account Details Screen to Load
    Then User Click on Account Services Tab From Bank Account Details Screen
    And User is on Bank Account Services Hub Page

  @BASH002
  Scenario: Verify Stop Payment Card Component
    Given Stop Payment Takeover Is Not Opened
    And User is on Bank Account Services Hub Page
    Then Verify Stop Payment Card Title
    And Verify Stop Payment Card Description
    And User Click on Stop Payment Card From Account Services Hub Page
    And Verify Stop Payment Takeover Opened
    And User Click on Stop Payment Takeover Exit Button
    And Wait For Bank Account Details Screen to Load

  #Happy Flow End