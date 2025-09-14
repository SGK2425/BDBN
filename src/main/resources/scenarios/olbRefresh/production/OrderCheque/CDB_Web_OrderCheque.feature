@Web-Prod-OrderCheque
Feature: BDBN - Web - Regression - Order Cheque

  Scenario: Login - Pre Condition  - Order Cheque User Data Setup - Address from API profile Info
    Given BOS - Sign In : Verify Credential and Authenticate
    Then Setup Data for OrderCheque Execution

  Scenario: Login - Order Cheque - Initial view
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Checking Account
      And Wait For Account Details Screen to Load
      And User Click on Account Services Tab From Bank Account Details Screen
      And User Click on Order Cheque card
    Then Verify Order Cheque Page Header
      And Verify Order Cheque Page Body

  Scenario: Order Cheque - Overlay Banner not present when CANCEL process and no data present on screen
    Given User Click on Order Cheque Cancel button
    Then Verify Banner is not present
      And Click on Checking Account
      And Wait For Account Details Screen to Load

  Scenario: Order Cheque - Verify Inline Errors
    Given User Click on Account Services Tab From Bank Account Details Screen
      And User Click on Order Cheque card
      And Verify Order Cheque Page Header
    Then Verify Inline Errors Order Cheque

  Scenario: Order Cheque - Overlay Banner is present when CANCEL process with data present on screen
    Given User Click on Order Cheque Cancel button
    Then Verify Banner is present and validate buttons and functionality
      And Click on Checking Account
      And Wait For Account Details Screen to Load

  Scenario: Order Cheque - Enter Data on first page and validate same date is present when Edit Button is clicked
    Given User Click on Account Services Tab From Bank Account Details Screen
      And User Click on Order Cheque card
      And Verify Order Cheque Page Header
      And User Enter Data on Order Cheque Page
      And User Click on Order Cheque Continue button
    Then Verify Order Cheque Verify Page Header
      And User Click On Edit Button Verify Page
      And Verify Order Cheque Page Header
      And Verify Order Cheque Page Body when click Edit button on Verify Page
      And Verify Data Entered before

  Scenario: Order Cheque - Validate Verify page
    Given User Click on Order Cheque Continue button
    Then Verify Order Cheque Verify Page Header
      And Verify Order Cheque Verify Page Body