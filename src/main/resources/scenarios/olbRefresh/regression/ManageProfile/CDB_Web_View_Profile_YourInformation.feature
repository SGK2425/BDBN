@Web-Regression-Profile-ContactInfo @BDBN-2154
Feature: BDBN - Web - Regression - Manage Profile - Contact Info

  Scenario: Pre-Condition - BOS API - Init Profile View
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Get Profile Info - Success message

  @EYI001
  Scenario: Login MyProfile - View Contact Information (Happy path with all Information)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    And Verify Contact Info section of My Profile page

  @EYI001
  Scenario: Verify employment details on My Profile page
    Given Verify Employment Details on My Profile page