@Web-Regression-LinkBAToDebitCard @BDBN-2869 @BDBN-6162 @BDBN-6163
Feature: BDBN - Web Regression - Link Bank Accounts to Debit Card

  Scenario: Login - Pre Condition  - Linked accounts to Debit Card
    Given BOS - Sign In : Verify Credential and Authenticate
    When BOS - Get Linked Accounts - Success message
    Then Setup Data for Link Accounts to Debit Card

  @LBDC0001
  Scenario: Login - Link Bank Accounts to Debit Card - When Click Cancel navigate back to Link account main page - Initial view
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Bank Services Sub-header
      And User Click on Link Your Account Card
      And User Click on Link Accounts To Debit Card
      And User Click On Cancel Button On Link Your Accounts To Debit Card Initial Page
    Then Verify User is in Link account main page
      And User Click on Link Accounts To Debit Card
      And Verify Link Bank Accounts To Debit Card Page Header
      And Verify Link Bank Accounts To Debit Card Page Body
      And Verify Link Bank Accounts To Debit Card Extended Page Body

  @LBDC0001
  Scenario: Login - Link Your Accounts to Debit Card - When Click Cancel and entered data into the form check Overlay Banner
    Given User Click On Cancel Button On Link Your Accounts To Debit Card Initial Page
    Then Verify Overlay Banner is present Link Your Accounts to Debit Card and validate functionality
    And Verify User is in Link account main page

  @LBDC0001
  Scenario: Login - Link Your Accounts to Debit Card - Verify InLine Errors
    Given User Click on Link Accounts To Debit Card
      And Verify Link Bank Accounts To Debit Card Page Header
    When User Click On Continue Button On Link Your Accounts To Debit Card Initial Page
    Then Verify Bottom Page Inline Error
      And Verify InLine Errors

  @LBDC0002
  Scenario: Login - Link Your Accounts to Debit Card - Enter Data and Validate Second Page
    Given User Enter Valid Data Link Your Accounts To Debit Card
    When User Click On Continue Button On Link Your Accounts To Debit Card Initial Page
    Then Verify Link Accounts To Debit Card Second Page Header
      And User Click On Edit Button On Link Your Accounts To Debit Card Second Page
      And Validate Data Entered before in Debit Card page is still present
      And User Click On Continue Button On Link Your Accounts To Debit Card Initial Page
      And Verify Link Accounts To Debit Card Second Page Header
      And Verify Link Accounts To Your Debit Card Second Page Body
      And User Click On Cancel Button On Link Your Accounts To Debit Card Second Page
      And User validate Overlay Banner and stay On Link Your Accounts To Debit Card Second Page

  @LBDC0003
  Scenario: Login - Link Your Accounts To Debit Card - Validate Confirmation Page
    Given User Click On Update Button On Link Your Accounts To Debit Card Second Page
    Then Verify Link Accounts To Debit Card Confirmation Page Header
      And Verify Link Accounts To Debit Card Confirmation Page Body
      And User Click On Okay Button On Link Your Accounts To Debit Card Confirmation Page
      And Verify User is in Link account main page