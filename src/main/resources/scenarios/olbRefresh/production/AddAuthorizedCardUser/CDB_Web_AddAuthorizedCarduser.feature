@Web-Prod-AddAuthorizedCardUser
Feature: BDBN - Web Regression - Add Authorized Card User

  Scenario: Login - Pre Condition  - Add Authorized Card User Data Setup - Address from API profile Info and Automation Data Random Address
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - GetProfileInfo : Get Customer Address from Profile

  Scenario: Login - Web Regression - Add Authorized Card User (Initial view)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Select Credit Card Account
      And Wait For Account Details Screen to Load
      And User Click on Account Options Tab
      And User Click on Add Authorized Card User
    Then Click on Cancel Button Add Authorized user page
      And Wait For Account Details Screen to Load
      And User Click on Add Authorized Card User
      And User is in AddAuthorizedCardUser Page
      And Verify Add Authorized Card User Initial View


  Scenario: Login - Web Regression - Add Authorized Card User (InLine errors validation)
    Given User Click on Different Address Radio Button
      And Click on Cancel Button Add Authorized user page
      And User Click on Leave Button
      And Wait For Account Details Screen to Load
      And User Click on Add Authorized Card User
      And User is in AddAuthorizedCardUser Page
      And User Click on Different Address Radio Button
      And Click on Cancel Button Add Authorized user page
    Then Validate Banner and click Stay button
    When User Click on Continue Button AddAuthorizedUser Page
      And Validate Inline Errors for UI fields

  Scenario: Login - Web - Regression - Add Authorized Card User (Enter Personal Details)
    Given Click on Cancel Button Add Authorized user page
      And User Click on Leave Button
      And Wait For Account Details Screen to Load
      And User Click on Account Options Tab
      And User Click on Add Authorized Card User
      And User is in AddAuthorizedCardUser Page
      And Enter User Personal Data
    When Enter User Address Information
    Then Click Same Address and verify Different address is wiped out
      And Enter User Address Information
      And Enter User Occupation Details
