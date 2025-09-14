@Web-Regression-Profile-SuppressPhysicalAddress @BDBN-6554
Feature: BDBN - Web - Regression - Manage Profile - Suppress Physical Address

  @SPAS-001
  Scenario: Login MyProfile - Verify Physical Address is suppress on My Profile page
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    When BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Get Profile Info - Success message
    And Verify Physical address is suppressed on My Profile page

# Card 5191230000273186
