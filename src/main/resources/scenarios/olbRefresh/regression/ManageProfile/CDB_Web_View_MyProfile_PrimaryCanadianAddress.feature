@BDBN-1944
Feature: BDBN - Web - Regression - Manage Profile - Primary Physical Canadian Address

  @Web-Regression-Profile-PrimaryPhysicalCanadianAddress @PPCA1944
  Scenario: Login MyProfile - Verify Primary Physical Canadian Address on My Profile page
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    When BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Get Profile Info - Success message
    And Verify Primary Physical Canadian address on My Profile page

  @Web-Regression-Profile-PrimaryPoBoxCanadianAddress  @PPCA19441
  Scenario: Login MyProfile - Verify Primary PO BOX Canadian Address on My Profile page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    When BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Get Profile Info - Success message
    And Verify Primary PO BOX Canadian address on My Profile page
