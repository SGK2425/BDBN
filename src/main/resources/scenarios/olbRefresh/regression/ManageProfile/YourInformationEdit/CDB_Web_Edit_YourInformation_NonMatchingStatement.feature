@Web-Regression-EditYourInformation-NonMatchingStatement  @BDBN-4944 @BDBN-7593
Feature: Edit Your Information page - Non Matching Statement Verification

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties

  Scenario: Pre-Condition - BOS API - Init Profile View (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Get Profile Info - Success message
    And BOS - Get Profile : Info Response and Store data

  @EYINM001
  Scenario: Login MyProfile - Edit Primary Address - Non Matching Statement Verification
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    And Navigate to Edit Your Information takeOver page
    Then Verify Your Info Takeover Opened
    And User is on Your Info Takeover on Step "1"
    And Verify Your Info Takeover on Step "1"
    And User Enters Valid Data to My profile take over form Step "1"
    Then User Click on Your Info Takeover Primary Button on Step "1"
    And User is on Your Info Takeover on Step "2"
    And Verify Your Info Takeover on Step "2"
    Then User Click on Your Info Takeover Primary Button on Step "2"
    And Verify Non Matching Statement page

#Card 5007660011004739