@Web-Regression-Profile-PrimaryInternationalAddress @BDBN-4571
Feature: BDBN - Web - Regression - Manage Profile - Primary International Address

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties

  @VPIA-0001
  Scenario: Login MyProfile - Verify Primary International Address on My Profile page
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    When BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Get Profile Info - Success message
    And Verify Primary international address on My Profile page

# Card 5191 3300 0008 2452
