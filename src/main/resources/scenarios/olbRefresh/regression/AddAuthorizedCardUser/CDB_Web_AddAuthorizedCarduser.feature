@Web-Regression-AddAuthorizedCardUser @BDBN-570 @BDBN-4030 @BDBN-4031 @BDBN-4032 @BDBN-571 @BDBN-572 @BDBN-5017 @BDBN-1510 @BDBN-5789 @BDBN-7953
Feature: BDBN - Web Regression - Add Authorized Card User

  Scenario: Login - Pre Condition  - Add Authorized Card User Data Setup - Address from API profile Info and Automation Data Random Address
    Given CHS - Update Parties - AddressInfo
    When BOS - Sign In : Verify Credential and Authenticate
    Then BOS - GetProfileInfo : Get Customer Address from Profile

  @AUCC0001 @AUCC0002 @AUCC0006
  Scenario: Login - Web Regression - Add Authorized Card User (Initial view)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Account Type Credit Card
      And Wait For Account Details Screen to Load
      And Navigate to Manage Card Tab
    And User Click on Add Authorized Card User
    Then Click on Cancel Button Add Authorized user page
      And User Click on Add Authorized Card User
      And User is in AddAuthorizedCardUser Page
      And Verify Add Authorized Card User Initial View


  @AUCC0004 @AUCC0012 @AUCC0014 @AUCC0015 @AUCC0025
  Scenario: Login - Web Regression - Add Authorized Card User (InLine errors validation)
    Given User Click on Different Address Radio Button
      And Click on Cancel Button Add Authorized user page
      And User Click on Leave Button
      And User Click on Add Authorized Card User
      And User is in AddAuthorizedCardUser Page
      And User Click on Different Address Radio Button
      And Click on Cancel Button Add Authorized user page
    Then Validate Banner and click Stay button
    When User Click on Continue Button AddAuthorizedUser Page
      And Validate Inline Errors for UI fields

  @AUCC0003 @AUCC0028 @AUCC0029 @AUCC0030 @AUCC0031 @AUCC0032 @AUCC0007 @AUCC0008 @AUCC0010 @AUCC0011 @AUCC0013 @AUCC0016 @AUCC0017
  Scenario: Login - Web - Regression - Add Authorized Card User (Enter Personal Details)
    Given Click on Cancel Button Add Authorized user page
      And User Click on Leave Button
      And User Click on Add Authorized Card User
      And User is in AddAuthorizedCardUser Page
      And Enter User Personal Data
    When Enter User Address Information
    Then Click Same Address and verify Different address is wiped out
      And Enter User Address Information
      And Enter User Occupation Details
      And Click and Verify Terms and Conditions

  @AUCC0005 @AUCC0009 @AUCC0023 @AUCC0024
  Scenario: Login - Web Regression - Add Authorized Card User (Verify Request Page - step2)
    Given User is in AddAuthorizedCardUser Page
    When Click on Add Authorized User Continue Button
      And User Click on Edit Button AddAuthorizedUser Request Page
    Then Validate same values in initial page are present
      And Validate Job Title for eligible categories
      And Click on Add Authorized User Continue Button
      And Validate AddAuthorizeUser Request Page for Different Address
      And Click on AddAuthorize User Confirm Button

  @AUCC0018 @AUCC0019 @AUCC0020 @AUCC0021
  Scenario: Login - Web Regression - Add Authorized Card User (Verify Confirmation Page - step3)
    Given Validate AddAuthorizeUser Confirmation Page for Different Address
    When User Click On Got It Button in Authorized User Confirmation Page
    Then Wait For Account Details Screen to Load
      And Navigate to Overview Tab

  @AUCC0018 @AUCC0019 @AUCC0020 @AUCC0021 @AUCC0022 @AUCC0026 @AUCC0027
  Scenario: Login - Web Regression - Add Authorized Card User (Verify And Click on Add Authorized User Link and add user with same Address)
    Given Wait For Account Details Screen to Load
    When User Verify and Click On Add Authorized User Link
      And User is in AddAuthorizedCardUser Page
      And Enter User Personal Data
      And Enter User Occupation Details
      And Click on Add Authorized User Continue Button
    Then Validate Add Authorized User Request Page for Same Address
      And Click on AddAuthorize User Confirm Button
      And Validate Add Authorized User Confirmation Page for Same Address
      And User Click On Got It Button in Authorized User Confirmation Page
      And Wait For Account Details Screen to Load