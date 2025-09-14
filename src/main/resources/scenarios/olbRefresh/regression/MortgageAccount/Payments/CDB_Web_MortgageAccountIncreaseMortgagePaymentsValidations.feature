@Web-Regression-MortAccIncMortPayVal @BDBN-2716 @BDBN-4489 @BDBN-2717 @BDBN-2718
Feature: Check Mortgage Account Payments Hub Page Post Sign In

  #@MAIMP stands for Mortgage Account Increase Mortgage Payments
  Scenario: Launch and Verify Mortgage Account Payments Hub Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Linked Mortgage Account to Select on Account Summary Page
    And Wait For Account Details Screen to Load
    When User Click on Payments Tab on Mortgage Details page
    Then User is on Mortgage Account Payments Hub Page

  #Required Field Validations Start

  @MAIMP0003
  Scenario: Check Required Field Validations For Increase Mortgage Payments With New Payment Amount Option Selected
    Given Increase Mortgage Payments Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Increase Mortgage Payment Card Link
    And Verify Increase Mortgage Payments Takeover Opened
    And User is on Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Form Initial View
    Then User Initiate Increase Mortgage Payments Option as "NewAmount" With Co-Borrower Option as "False" and Guarantor Option as "False"
    And User Click on Increase Mortgage Payments Takeover Primary Button
    And Verify Increase Mortgage Payments Required Field Validation
    And User Click on Increase Mortgage Payments Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  @MAIMP0004
  Scenario: Check Required Field Validations For Increase Mortgage Payments With Percentage Increase Option Selected
    Given Increase Mortgage Payments Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Increase Mortgage Payment Card Link
    And Verify Increase Mortgage Payments Takeover Opened
    And User is on Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Form Initial View
    Then User Initiate Increase Mortgage Payments Option as "PercentageIncrease" With Co-Borrower Option as "False" and Guarantor Option as "False"
    And User Click on Increase Mortgage Payments Takeover Primary Button
    And Verify Increase Mortgage Payments Required Field Validation
    And User Click on Increase Mortgage Payments Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  #Required Field Validations End

  #Format Field Validations Start

  @MAIMP0005
  Scenario: Check Format Field Validations For Increase Mortgage Payments With New Payment Amount Option Selected
    Given Increase Mortgage Payments Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Increase Mortgage Payment Card Link
    And Verify Increase Mortgage Payments Takeover Opened
    And User is on Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Form Initial View
    Then User Initiate Increase Mortgage Payments Option as "NewAmount" With Co-Borrower Option as "False" and Guarantor Option as "False"
    And User Click on Increase Mortgage Payments Takeover Primary Button
    And Verify Increase Mortgage Payments Format Field Validation
    And User Click on Increase Mortgage Payments Takeover Exit Button
    And User Click on Increase Mortgage Payments Confirm Cancellation Leave Button
    And User is on Mortgage Account Payments Hub Page

  @MAIMP0006
  Scenario: Check Format Field Validations For Increase Mortgage Payments With Percentage Increase Option Selected
    Given Increase Mortgage Payments Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Increase Mortgage Payment Card Link
    And Verify Increase Mortgage Payments Takeover Opened
    And User is on Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Form Initial View
    Then User Initiate Increase Mortgage Payments Option as "PercentageIncrease" With Co-Borrower Option as "False" and Guarantor Option as "False"
    And User Click on Increase Mortgage Payments Takeover Primary Button
    And Verify Increase Mortgage Payments Format Field Validation
    And User Click on Increase Mortgage Payments Takeover Exit Button
    And User Click on Increase Mortgage Payments Confirm Cancellation Leave Button
    And User is on Mortgage Account Payments Hub Page

  #Format Field Validations Start