@Web-Regression-Profile-MissingInfoBanners  @BDBN-7707 @BDBN-7706 @BDBN-7705 @BDBN-6414 @BDBN-8229
Feature: View Your Information page - Profile Landing

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties
    When CHS - Update Parties - EmailInfo

  @VYI001
  Scenario: Login MyProfile - View YourInformation (International Phone Number, Missing Email, Missing Occupation and Invalid Primary Address)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then User Click on Profile header link
      And Verify Title of My Profile page
      And Verify Profile Sub-section on My Profile landing page
    Then Navigate to Profile page
      And Verify banner errors on Profile landing page
    Then Navigate to Edit Your Information takeOver page
      And Verify Your Info Takeover Opened
      And User is on Your Info Takeover on Step "1"
      And Verify Your Info Takeover on Step "1"
    And Verify international phone number field is clear on My profile take over form Step "1"

    #Card used: 5510290013000012