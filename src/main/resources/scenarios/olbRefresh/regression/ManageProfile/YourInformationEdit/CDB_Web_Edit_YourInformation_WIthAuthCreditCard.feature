@Web-Regression-EditYourInformation-AuthUser  @BDBN-6546 @BDBN-4918
Feature: Edit Your Information page with Authorized Credit Card User

  @EYIA001
  Scenario: Login MyProfile - Edit Your Information with Authorized Credit Card user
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
    And Verify AuthUser Banner on My profile take over form Step "1"
    Then User Click on Your Info Takeover Exit Button on Step "1"
    Then Your Info Takeover Is Not Opened

# card used 5191 2300 0025 3097