@Web-Regression-RequestStatementCopyAlt @BDBN-567 @BDBN-568 @BDBN-569 @BDBN-1198 @BDBN-1199 @BDBN-1200 @BDBN-9869
Feature: Check Request Statement Copy Post Sign In

  Scenario: Launch and Verify User Navigate to Credit Card Statements Tab
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And User Click on Credit Card Statements Tab on Account Details
    And Verify Credit Card Statements Tab Title on Account Details

  #Alternate Flow With Exit Stay/Leave Start

  @RSC0008
  Scenario: Check User Exit Credit Card Statement Takeover Without Entering Data on Step 1
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    Then User Click on Credit Card Statement Takeover Exit Button
    And User is on Credit Card Statements Hub Page

  @RSC0009
  Scenario: Check User Exit Credit Card Statement Takeover After Entering Data on Step 1
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Initial View
    Then User Select Home Address Option as "True" and Individual Statement Option as "True" with "3" Number of Individual Statement(s)
    And User Enters Valid Data to Credit Card Statement Form
    And User Click on Credit Card Statement Takeover Exit Button
    And Verify Credit Card Statement Confirm Cancellation Components
    And User Click on Credit Card Statement Confirm Cancellation Leave Button
    And User is on Credit Card Statements Hub Page

  @RSC0010
  Scenario: Check User Exit Credit Card Statement Takeover After Entering Data on Step 2
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Initial View
    Then User Select Home Address Option as "False" and Individual Statement Option as "True" with "2" Number of Individual Statement(s)
    And User Enters Valid Data to Credit Card Statement Form
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Details Based on Data Provided by User
    And User Click on Credit Card Statement Takeover Exit Button
    And Verify Credit Card Statement Confirm Cancellation Components
    And User Click on Credit Card Statement Confirm Cancellation Leave Button
    And User is on Credit Card Statements Hub Page

  @RSC0011
  Scenario: Check User Stay on Credit Card Statement Takeover
    Given Credit Card Statement Takeover Is Not Opened
    And User is on Credit Card Statements Hub Page
    When User Click on Request Paper Statement Card on Credit Card Statements Hub Page
    And Verify Credit Card Statement Takeover Opened
    And User is on Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Takeover on Step "1"
    And Verify Credit Card Statement Form Initial View
    Then User Select Home Address Option as "True" and Individual Statement Option as "False" with "0" Number of Individual Statement(s)
    And User Enters Valid Data to Credit Card Statement Form
    And User Click on Credit Card Statement Takeover Exit Button
    And Verify Credit Card Statement Confirm Cancellation Components
    And User Click on Credit Card Statement Confirm Cancellation Stay Button
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Takeover on Step "2"
    And Verify Credit Card Statement Details Based on Data Provided by User
    And User Click on Credit Card Statement Takeover Exit Button
    And Verify Credit Card Statement Confirm Cancellation Components
    And User Click on Credit Card Statement Confirm Cancellation Stay Button
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statement Takeover on Step "3"
    And Verify Credit Card Statement Takeover on Step "3"
    And Verify Credit Card Statement Confirmation Details
    And User Click on Credit Card Statement Takeover Primary Button
    And User is on Credit Card Statements Hub Page

  #Alternate Flow With Exit Stay/Leave End