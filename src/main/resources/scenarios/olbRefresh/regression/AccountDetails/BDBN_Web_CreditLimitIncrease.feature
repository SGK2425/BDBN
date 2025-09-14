@Web-Regression-CreditLimitIncrease @BDBN-558 @BDBN-559 @BDBN-560 @BDBN-4843
Feature: Check Credit Limit Increase Post Sign In

  #Happy Flow Start

  Scenario: Launch and Verify Manage Account Hub Page Account Options
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    Then User Click on Manage From Bank Account Details Screen
    And Account Details - Wait For Manage your Credit card page to load

  @CLI0001
  Scenario: Check Credit Limit Increase Flow
    Given Credit Limit Increase Takeover Is Not Opened
    When User Click on Raise Credit Limit Link
    And Verify Credit Limit Increase Takeover Opened
    And User is on Credit Limit Increase Takeover on Step "1"
    And Verify Credit Limit Increase Takeover on Step "1"
    And Verify Credit Limit Increase Form Components
    Then User Enters Valid Data to Credit Limit Increase Form
    And User Click on Credit Limit Increase Takeover Primary Button
    And User is on Credit Limit Increase Takeover on Step "2"
    And Verify Credit Limit Increase Takeover on Step "2"
    And Verify Credit Limit Increase Verify Details Based on Data Provided by User
    And User Click on Credit Limit Increase Takeover Primary Button
    And User is on Credit Limit Increase Takeover on Step "3"
    And Verify Credit Limit Increase Takeover on Step "3"
    And Verify Credit Limit Increase Confirmation Details
    And User Click on Credit Limit Increase Takeover Primary Button
    And Account Details - Wait For Manage your Credit card page to load

  #Happy Flow End

  #Alternate Paths With Editing Data Start

  @CLI0002
  Scenario: Check Credit Limit Increase Form When User Edits Data Again
    Given Credit Limit Increase Takeover Is Not Opened
    When User Click on Raise Credit Limit Link
    And User is on Credit Limit Increase Takeover on Step "1"
    And User Enters Data to Credit Limit Increase Form Which Will Be Edited Again
    Then User Click on Credit Limit Increase Takeover Primary Button
    And User is on Credit Limit Increase Takeover on Step "2"
    And Verify Credit Limit Increase Details Based on Data Provided by User Which Will Be Edited Again
    And User Click on Credit Limit Increase Takeover Edit Button
    And User is on Credit Limit Increase Takeover on Step "1"
    And User Enters Valid Data to Credit Limit Increase Form
    And User Click on Credit Limit Increase Takeover Primary Button
    And User is on Credit Limit Increase Takeover on Step "2"
    And Verify Credit Limit Increase Verify Details Based on Data Provided by User
    And User Click on Credit Limit Increase Takeover Primary Button
    And User is on Credit Limit Increase Takeover on Step "3"
    And Verify Credit Limit Increase Confirmation Details
    And User Click on Credit Limit Increase Takeover Primary Button
    And Account Details - Wait For Manage your Credit card page to load

  #Alternate Paths With Editing Data End

  #Alternate Paths Starts

  @CLI0003
  Scenario: Check Credit Limit Increase Form For Minimum Credit Increase Banner
    Given Credit Limit Increase Takeover Is Not Opened
    When User Click on Raise Credit Limit Link
    And Verify Credit Limit Increase Takeover Opened
    And User is on Credit Limit Increase Takeover on Step "1"
    Then User Enters Valid Data to Credit Limit Increase Form
    And User Changed the Credit Limit New Amount Less Then Current Limit on Credit Limit Increase Form
    And User Click on Credit Limit Increase Takeover Primary Button
    And Verify Minimum Credit Limit Error Banner Appear on Credit Limit Increase Form
    And User Click on Credit Limit Increase Takeover Exit Button
    And User Click on Credit Limit Increase Confirm Cancellation Leave Button
    And Account Details - Wait For Manage your Credit card page to load

  @CLI0004
  Scenario: Check User Exit Credit Limit Increase Form Without Entering Data on Step 1
    Given Credit Limit Increase Takeover Is Not Opened
    When User Click on Raise Credit Limit Link
    And Verify Credit Limit Increase Takeover Opened
    And User is on Credit Limit Increase Takeover on Step "1"
    Then User Click on Credit Limit Increase Takeover Exit Button
    And Account Details - Wait For Manage your Credit card page to load

  @CLI0005
  Scenario: Check Credit Limit Increase Confirm Cancellation Components
    Given Credit Limit Increase Takeover Is Not Opened
    When User Click on Raise Credit Limit Link
    And Verify Credit Limit Increase Takeover Opened
    And User is on Credit Limit Increase Takeover on Step "1"
    Then User Enters Valid Data to Credit Limit Increase Form
    And User Click on Credit Limit Increase Takeover Exit Button
    And Verify Credit Limit Increase Confirm Cancellation Components
    And User Click on Credit Limit Increase Confirm Cancellation Leave Button
    And Account Details - Wait For Manage your Credit card page to load

  @CLI0006
  Scenario: Check Credit Limit Increase Form Required Fields Validations
    Given Credit Limit Increase Takeover Is Not Opened
    When User Click on Raise Credit Limit Link
    And Verify Credit Limit Increase Takeover Opened
    And User is on Credit Limit Increase Takeover on Step "1"
    And User Click on Credit Limit Increase Takeover Primary Button
    Then Verify Raise Credit Limit Increase Required Field Validations
    And User Click on Credit Limit Increase Takeover Exit Button
    And Account Details - Wait For Manage your Credit card page to load

  @CLI0007
  Scenario: Check Credit Limit Increase Form Formatting Fields Validations
    Given Credit Limit Increase Takeover Is Not Opened
    When User Click on Raise Credit Limit Link
    And Verify Credit Limit Increase Takeover Opened
    And User is on Credit Limit Increase Takeover on Step "1"
    And User Click on Credit Limit Increase Takeover Primary Button
    Then Verify Raise Credit Limit Increase Format Field Validation
    And User Click on Credit Limit Increase Takeover Exit Button
    And User Click on Credit Limit Increase Confirm Cancellation Leave Button
    And Account Details - Wait For Manage your Credit card page to load

  @CLI0008
  Scenario: Check Credit Limit Increase Form Optional Required Fields Validations For Other Household Income
    Given Credit Limit Increase Takeover Is Not Opened
    When User Click on Raise Credit Limit Link
    And Verify Credit Limit Increase Takeover Opened
    And User is on Credit Limit Increase Takeover on Step "1"
    And User Click on Credit Limit Increase Takeover Primary Button
    Then Verify Raise Credit Limit Increase Other Household Income Required Field Validation
    And User Click on Credit Limit Increase Takeover Exit Button
    And User Click on Credit Limit Increase Confirm Cancellation Leave Button
    And Account Details - Wait For Manage your Credit card page to load

  @CLI0009
  Scenario: Check Credit Limit Increase Form Optional Required Fields Validations For Other Household Income Source
    Given Credit Limit Increase Takeover Is Not Opened
    When User Click on Raise Credit Limit Link
    And Verify Credit Limit Increase Takeover Opened
    And User is on Credit Limit Increase Takeover on Step "1"
    And User Click on Credit Limit Increase Takeover Primary Button
    Then Verify Raise Credit Limit Increase Other Household Income Source Required Field Validation
    And User Click on Credit Limit Increase Takeover Exit Button
    And User Click on Credit Limit Increase Confirm Cancellation Leave Button
    And Account Details - Wait For Manage your Credit card page to load

  #Alternate Paths End