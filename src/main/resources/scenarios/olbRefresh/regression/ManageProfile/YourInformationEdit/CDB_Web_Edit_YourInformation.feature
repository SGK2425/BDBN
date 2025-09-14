@Web-Regression-EditYourInformation  @BDBN-2154 @BDBN-8196 @BDBN-7659 @BDBN-1950 @BDBN-5316
Feature: Edit Your Information page - Profile

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - EmailInfo

  Scenario: BOS API - Init Profile View (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Get Profile Info - Success message
    And BOS - Get Profile : Info Response and Store data

  @EYI001
  Scenario: Login MyProfile - Verify all the labels and copyText on Your Information page - Step 1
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
      And Verify All the labels and content on Your Info Step "1"
    #Then verify DropDown of Occupation and Position with Data Modifications
    And User Selects Valid Employment Status Not Unemployed
    And User Selects Valid Occupation from API Response
    And User Selects Valid Position from API Response
    And User Enter Occupation Details as "TESTTEST"
    And Enter valid value in "Email" Input field on Your Information page
    Then User Click on Your Info Takeover Primary Button on Step "1"
    And User is on Your Info Takeover on Step "2"
    And Verify Your Info Takeover on Step "2"
    And Verify email subscription and link navigation
    Then User Click on Your Info Takeover Exit Button on Step "2"
      And Verify Your Info Confirm Cancellation Components on Step "2"
      And User Click on Your Info Confirm Cancellation Leave Button on Step "2"
    Then Your Info Takeover Is Not Opened

  @EYI003 @BDBN-5316
  Scenario: Login MyProfile - Fill valid data Your Information page - Step 1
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
    And User Enters Valid Data to My profile take over form Step "2"
    Then User Click on Your Info Takeover Primary Button on Step "2"
    And User is on Your Info Takeover on Step "3"
    And Verify Your Info Takeover on Step "3"
    And User Enters Valid Data to My profile take over form Step "3"
    Then User Click on Your Info Takeover Primary Button on Step "3"
    Then Your Info Takeover Is Not Opened
