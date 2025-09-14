@Web-Regression-Profile-EmailBanner @BDBN-1946 @BDBN-1984
Feature: BDBN - Web - Regression - Manage Profile - Email banner

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties - EmailInfo

  @MPCI-0002 @MPLP-0001
  Scenario: Login MyProfile - View Contact Information (Banner message for missing email)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    And Verify banner error when there is no email

# Card 5510 2900 1300 9930