@Web-Regression-EditYourInformation-OtherScenarios @BDBN-5281 @BDBN-7247 @BDBN-7195 @BDBN-11440
Feature: Edit Your Information page to verify Suggestive Address, Canada post error and GD Delivery mode- Profile

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties

  Scenario: BOS API - Init Profile View (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Get Profile Info - Success message
    And BOS - Get Profile : Info Response and Store data

  @EYI007
  Scenario: Login MyProfile - Fill valid data on Your Information page to verify Suggestive City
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
    And User Enters valid data And Verify Suggestive Address for City on Your Info Takeover on Step "1"
    Then User Click on Your Info Takeover Primary Button on Step "1"
    And User is on Your Info Takeover on Step "2"
    And Verify Your Info Takeover on Step "2"
    And User Enters valid data And Verify Suggestive Address for City on Your Info Takeover on Step "2"
    Then User Click on Your Info Takeover Exit Button on Step "2"
    And Verify Your Info Confirm Cancellation Components on Step "2"
    And User Click on Your Info Confirm Cancellation Leave Button on Step "2"
    Then Your Info Takeover Is Not Opened

  @EYI006 @EYI007
  Scenario: Login MyProfile - Fill valid data on Your Information page to verify Suggestive Postal Code and GD Delivery Mode input details
    Given Navigate to Edit Your Information takeOver page
    Then Verify Your Info Takeover Opened
    And User is on Your Info Takeover on Step "1"
    And Verify Your Info Takeover on Step "1"
    And User Enters valid data And Verify Suggestive Address for Postal Code on Your Info Takeover on Step "1"
    Then User Click on Your Info Takeover Primary Button on Step "1"
    And User is on Your Info Takeover on Step "2"
    And Verify Your Info Takeover on Step "2"
    And User Enters valid data And Verify Suggestive Address for Postal Code on Your Info Takeover on Step "2"
    Then User Click on Your Info Takeover Exit Button on Step "2"
    And Verify Your Info Confirm Cancellation Components on Step "2"
    And User Click on Your Info Confirm Cancellation Leave Button on Step "2"
    Then Your Info Takeover Is Not Opened

  @EYI007 @BDBN-11440
  Scenario: Login MyProfile - Fill invalid data on Your Information page to verify error page (Canada Post validation failed)
    Given Navigate to Edit Your Information takeOver page
    Then Verify Your Info Takeover Opened
    And User is on Your Info Takeover on Step "1"
    And Verify Your Info Takeover on Step "1"
    And User Enters invalid data And Verify Error page on Your Info Takeover on Step "1"
    Then User Click on Your Info Takeover Primary Button on Step "1"
    And User Enters invalid data And Verify Error page on Your Info Takeover on Step "2"
