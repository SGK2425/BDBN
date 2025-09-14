@Web-Regression-NavigationMessageUs @BDBN-5945
Feature: BDBN - Navigation to Message Center from Manage Profile - When user has International Home Phone Number

  Scenario: Pre-Condition - CHS - Retrieve and Update Party
    Given CHS - Update Parties

  @MCN-001
  Scenario: Login MyProfile - Navigate to Message Center when user has International Home Phone Number
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
    Then Verify Title of My Profile page
      And Verify Profile Sub-section on My Profile landing page
      And Navigate to Profile page
    And Verify banner errors on Profile landing page
    And Click on Write to us navigation link on My Profile page
    And Send Message Form has Opened in Message Centre

# Card 5510 2900 1300 0012
