@Web-Regression-YourInfo-RSAChallenge  @BDBN-2155
Feature: Edit Your Information page - Profile with RSA Challenge

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - EmailInfo

  Scenario: BOS API - Init Profile View (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    When BOS - Get Profile Info - Success message
    Then BOS - Get Profile : Info Response and Store data

  @EYIRSA001
  Scenario: Login MyProfile - Update Your Info with RSA Challenge
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on Profile header link
    And Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    And Navigate to Edit Your Information takeOver page
    Then Verify Your Info Takeover Opened
    And User is on Your Info Takeover on Step "1"
    And Verify Your Info Takeover on Step "1"
    And Verify RSA Challenge Edit Your Info Takeover on Step "1"
    And User Click on Your Info Takeover Primary Button on Step "1"
    And User is on Your Info Takeover on Step "2"
    And Verify Your Info Takeover on Step "2"
    And Verify RSA Challenge Edit Your Info Takeover on Step "2"
    Then User Click on Your Info Takeover Primary Button on Step "2"
    And Verify and Submit RSA Challenge prompt on Your Info Takeover Page
    And User is on Your Info Takeover on Step "3"
    And Verify Your Info Takeover on Step "3"
    And Verify RSA Challenge Edit Your Info Takeover on Step "3"
    And User Click on Your Info Takeover Primary Button on Step "3"

# card used 5510 2900 1301 5051
