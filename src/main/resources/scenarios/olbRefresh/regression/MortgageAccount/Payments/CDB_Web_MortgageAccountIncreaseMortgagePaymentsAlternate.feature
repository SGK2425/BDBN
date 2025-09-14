@Web-Regression-MortAccIncMortPayAlt @BDBN-2716 @BDBN-4489 @BDBN-2717 @BDBN-2718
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

  #Alternate Flow With Exit Stay/Leave Start

  @MAIMP0009
  Scenario: Check User Exit Increase Mortgage Payments Takeover Without Entering Data on Step 1
    Given Increase Mortgage Payments Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Increase Mortgage Payment Card Link
    And Verify Increase Mortgage Payments Takeover Opened
    And User is on Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Takeover on Step "1"
    Then User Click on Increase Mortgage Payments Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  @MAIMP0010
  Scenario: Check User Exit Increase Mortgage Payments Takeover After Entering Data on Step 1 With New Payment Amount Option Selected
    Given Increase Mortgage Payments Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Increase Mortgage Payment Card Link
    And Verify Increase Mortgage Payments Takeover Opened
    And User is on Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Form Initial View
    Then User Initiate Increase Mortgage Payments Option as "NewAmount" With Co-Borrower Option as "False" and Guarantor Option as "False"
    And User Enters Valid Data to Increase Mortgage Payments Form
    And User Click on Increase Mortgage Payments Takeover Exit Button
    And Verify Increase Mortgage Payments Confirm Cancellation Components
    And User Click on Increase Mortgage Payments Confirm Cancellation Leave Button
    And User is on Mortgage Account Payments Hub Page

  @MAIMP0011
  Scenario: Check User Exit Increase Mortgage Payments Takeover After Entering Data on Step 2 With Percentage Increase Option Selected
    Given Increase Mortgage Payments Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Increase Mortgage Payment Card Link
    And Verify Increase Mortgage Payments Takeover Opened
    And User is on Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Form Initial View
    Then User Initiate Increase Mortgage Payments Option as "PercentageIncrease" With Co-Borrower Option as "False" and Guarantor Option as "False"
    And User Enters Valid Data to Increase Mortgage Payments Form
    And User Click on Increase Mortgage Payments Takeover Primary Button
    And User is on Increase Mortgage Payments Takeover on Step "2"
    And Verify Increase Mortgage Payments Takeover on Step "2"
    And Verify Increase Mortgage Payments Details Based on Data Provided by User
    And User Click on Increase Mortgage Payments Takeover Exit Button
    And Verify Increase Mortgage Payments Confirm Cancellation Components
    And User Click on Increase Mortgage Payments Confirm Cancellation Leave Button
    And User is on Mortgage Account Payments Hub Page

  @MAIMP0012
  Scenario: Check User Stay on Increase Mortgage Payments Takeover With New Payment Amount Option Selected
    Given Increase Mortgage Payments Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Increase Mortgage Payment Card Link
    And Verify Increase Mortgage Payments Takeover Opened
    And User is on Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Takeover on Step "1"
    And Verify Increase Mortgage Payments Form Initial View
    Then User Initiate Increase Mortgage Payments Option as "NewAmount" With Co-Borrower Option as "False" and Guarantor Option as "False"
    And User Enters Valid Data to Increase Mortgage Payments Form
    And User Click on Increase Mortgage Payments Takeover Exit Button
    And Verify Increase Mortgage Payments Confirm Cancellation Components
    And User Click on Increase Mortgage Payments Confirm Cancellation Stay Button
    And User Click on Increase Mortgage Payments Takeover Primary Button
    And User is on Increase Mortgage Payments Takeover on Step "2"
    And Verify Increase Mortgage Payments Takeover on Step "2"
    And Verify Increase Mortgage Payments Details Based on Data Provided by User
    And User Click on Increase Mortgage Payments Takeover Exit Button
    And Verify Increase Mortgage Payments Confirm Cancellation Components
    And User Click on Increase Mortgage Payments Confirm Cancellation Stay Button
    And User Click on Increase Mortgage Payments Takeover Primary Button
    And User is on Increase Mortgage Payments Takeover on Step "3"
    And Verify Increase Mortgage Payments Takeover on Step "3"
    And Verify Increase Mortgage Payments Confirmation Details
    And User Click on Increase Mortgage Payments Takeover Primary Button
    And User is on Mortgage Account Payments Hub Page

  #Alternate Flow With Exit Stay/Leave End