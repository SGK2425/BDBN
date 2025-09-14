@Web-Regression-CC-Profile @BDBN-4465 @BDBN-4825 @BDBN-7265
Feature: BDBN - Web - Regression - Manage Profile - Credit Card

  Scenario: Pre-requisite - Call Customer profile
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Get Profile Info - Success message
    And BOS - Get Profile : Info Response and Store data

  @CCMP001
  Scenario: Login with Credit Card - MyProfile - View Contact Information (Happy path with all Information)
    Given BOS - Sign In : Verify Credential and Authenticate
      And BOS - Get Profile Info - Success message
      And Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
    Then Verify Title of My Profile page
      And Verify Profile Sub-section on My Profile landing page
      And Navigate to Profile page
      And Verify Contact Info section of My Profile page

  @CCMP001
  Scenario: Verify employment details on My Profile page
    Given Verify Employment Details on My Profile page

  @NPPA001
  Scenario: Verify Non-Physical warning banner and Tooltip
    Given Verify Non-Physical address Banner and Tooltip on My Profile page

# Card 4139 0900 0000 8992
