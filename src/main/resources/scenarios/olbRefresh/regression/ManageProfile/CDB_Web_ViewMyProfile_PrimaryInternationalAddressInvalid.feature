@Web-Regression-Profile-InvalidPrimaryInternationalAddress @BDBN-6908 @BDBN-7700
Feature: BDBN - Web - Regression - Manage Profile - Primary International Address Invalid

  @VPIA-001
  Scenario: Login MyProfile - View Contact Information (Banner message for Primary International Address Invalid)
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    And Verify banner error when Primary International Address is Invalid Address

# card used 5191330000082452