@Web-Regression-YourInfo-RSAChallenge-Deny  @BDBN-5339
Feature: Edit Your Information page - Profile with RSA Challenge Deny

  @RSAD-001
  Scenario: Login MyProfile - Update Your Info with RSA Challenge Deny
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
    And Select valid value in "ALL" Dropdown field on Your Information page
    And Enter valid value in "ALL" Input field on Your Information page
    And User Click on Your Info Takeover Primary Button on Step "1"
    And User is on Your Info Takeover on Step "2"
    And Verify Your Info Takeover on Step "2"
    Then User Click on Your Info Takeover Primary Button on Step "2"
    And Verify RSA Deny page
    And Wait For Account Summary Screen to Load

  @RSAD-002
  Scenario: Verify RSA Locked Card Error Code
    Given Launch app and Verify Home Screen
    When Login customer with card number without verification
    Then Verify RSA Locked Card Error

# card used 5510290013002927
