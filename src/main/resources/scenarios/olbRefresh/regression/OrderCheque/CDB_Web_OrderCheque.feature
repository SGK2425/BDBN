@Web-Regression-OrderCheque @BDBN-5721 @BDBN-5722 @BDBN-5611
Feature: BDBN - Web - Regression - Order Cheque

  Scenario: Login - Pre Condition  - Order Cheque User Data Setup - Address from API profile Info
    Given BOS - Sign In : Verify Credential and Authenticate
    Then Setup Data for OrderCheque Execution

    @ASOC0001 @OCBN0001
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

  @ASOC0001
  Scenario: Order Cheque - Overlay Banner not present when CANCEL process and no data present on screen
    Given User Click on Order Cheque Cancel button
    When Verify Banner is not present
      Then User is on Bank Account Services Hub Page

  @ASOC0002
  Scenario: Order Cheque - Verify Inline Errors
    Given User Click on Order Cheque card
      And Verify Order Cheque Page Header
    Then Verify Inline Errors Order Cheque

  @ASOC0001
  Scenario: Order Cheque - Overlay Banner is present when CANCEL process with data present on screen
    Given User Click on Order Cheque Cancel button
    Then Verify Banner is present and validate buttons and functionality
      And User is on Bank Account Services Hub Page

  @ASOC0001
  Scenario: Order Cheque - Enter Data on first page and validate same date is present when Edit Button is clicked
    Given User Click on Order Cheque card
      And Verify Order Cheque Page Header
      And User Enter Data on Order Cheque Page
      And User Click on Order Cheque Continue button
    Then Verify Order Cheque Verify Page Header
      And User Click On Edit Button Verify Page
      And Verify Order Cheque Page Header
      And Verify Order Cheque Page Body when click Edit button on Verify Page
      And Verify Data Entered before

  @ASOC0001
  Scenario: Order Cheque - Validate Verify page
    Given User Click on Order Cheque Continue button
    Then Verify Order Cheque Verify Page Header
      And Verify Order Cheque Verify Page Body

  @ASOC0001
  Scenario: Order Cheque - Validate user is in Henderson page when click Continue on Verify page
    Given Verify Henderson page

  @ASOC0001
  Scenario: Order Cheque - Your Information Page
    Given User Click on Order Cheque card
      And Verify Order Cheque Page Header
      And Click on Your Information Link
    Then Validate Your Information Page