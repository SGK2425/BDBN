@Web-Regression-MortAccSkipMortPayAlt @BDBN-2716 @BDBN-4489 @BDBN-2717 @BDBN-2718
Feature: Check Mortgage Account Payments Hub Page Post Sign In

  #@MASMP stands for Mortgage Account Skip Mortgage Payment
  Scenario: Launch and Verify Mortgage Account Payments Hub Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Linked Mortgage Account to Select on Account Summary Page
    And Wait For Account Details Screen to Load
    When User Click on Payments Tab on Mortgage Details page
    Then User is on Mortgage Account Payments Hub Page

  #Alternate Flow With Exit Stay/Leave Start

  @MASMP0005
  Scenario: Check User Exit Skip Mortgage Payment Takeover Without Entering Data on Step 1
    Given Skip Mortgage Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Skip Mortgage Payment Card Link
    And Verify Skip Mortgage Payment Takeover Opened
    And User is on Skip Mortgage Payment Takeover on Step "1"
    And Verify Skip Mortgage Payment Takeover on Step "1"
    Then User Click on Skip Mortgage Payment Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  @MASMP0006
  Scenario: Check User Exit Skip Mortgage Payment Takeover After Entering Data on Step 1
    Given Skip Mortgage Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Skip Mortgage Payment Card Link
    And Verify Skip Mortgage Payment Takeover Opened
    And User is on Skip Mortgage Payment Takeover on Step "1"
    And Verify Skip Mortgage Payment Takeover on Step "1"
    And Verify Skip Mortgage Payment Form Initial View
    Then User Initiate Skip Mortgage Payment With Co-Borrower Option as "False" and Guarantor Option as "False"
    And User Enters Valid Data to Skip Mortgage Payment Form
    And User Click on Skip Mortgage Payment Takeover Exit Button
    And Verify Skip Mortgage Payment Confirm Cancellation Components
    And User Click on Skip Mortgage Payment Confirm Cancellation Leave Button
    And User is on Mortgage Account Payments Hub Page

  @MASMP0007
  Scenario: Check User Exit Skip Mortgage Payment Takeover After Entering Data on Step 2
    Given Skip Mortgage Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Skip Mortgage Payment Card Link
    And Verify Skip Mortgage Payment Takeover Opened
    And User is on Skip Mortgage Payment Takeover on Step "1"
    And Verify Skip Mortgage Payment Takeover on Step "1"
    And Verify Skip Mortgage Payment Form Initial View
    Then User Initiate Skip Mortgage Payment With Co-Borrower Option as "False" and Guarantor Option as "False"
    And User Enters Valid Data to Skip Mortgage Payment Form
    And User Click on Skip Mortgage Payment Takeover Primary Button
    And User is on Skip Mortgage Payment Takeover on Step "2"
    And Verify Skip Mortgage Payment Takeover on Step "2"
    And Verify Skip Mortgage Payment Details Based on Data Provided by User
    And User Click on Skip Mortgage Payment Takeover Exit Button
    And Verify Skip Mortgage Payment Confirm Cancellation Components
    And User Click on Skip Mortgage Payment Confirm Cancellation Leave Button
    And User is on Mortgage Account Payments Hub Page

  @MASMP0008
  Scenario: Check User Stay on Skip Mortgage Payment Takeover
    Given Skip Mortgage Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Skip Mortgage Payment Card Link
    And Verify Skip Mortgage Payment Takeover Opened
    And User is on Skip Mortgage Payment Takeover on Step "1"
    And Verify Skip Mortgage Payment Takeover on Step "1"
    And Verify Skip Mortgage Payment Form Initial View
    Then User Initiate Skip Mortgage Payment With Co-Borrower Option as "False" and Guarantor Option as "False"
    And User Enters Valid Data to Skip Mortgage Payment Form
    And User Click on Skip Mortgage Payment Takeover Exit Button
    And Verify Skip Mortgage Payment Confirm Cancellation Components
    And User Click on Skip Mortgage Payment Confirm Cancellation Stay Button
    And User Click on Skip Mortgage Payment Takeover Primary Button
    And User is on Skip Mortgage Payment Takeover on Step "2"
    And Verify Skip Mortgage Payment Takeover on Step "2"
    And Verify Skip Mortgage Payment Details Based on Data Provided by User
    And User Click on Skip Mortgage Payment Takeover Exit Button
    And Verify Skip Mortgage Payment Confirm Cancellation Components
    And User Click on Skip Mortgage Payment Confirm Cancellation Stay Button
    And User Click on Skip Mortgage Payment Takeover Primary Button
    And User is on Skip Mortgage Payment Takeover on Step "3"
    And Verify Skip Mortgage Payment Takeover on Step "3"
    And Verify Skip Mortgage Payment Confirmation Details
    And User Click on Skip Mortgage Payment Takeover Primary Button
    And User is on Mortgage Account Payments Hub Page

  #Alternate Flow With Exit Stay/Leave End