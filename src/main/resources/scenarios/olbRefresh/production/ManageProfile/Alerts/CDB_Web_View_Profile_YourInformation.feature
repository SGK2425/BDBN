@Web-Prod-Profile
Feature: Verify My Profile page - YourInfo

  Scenario: Pre-Condition - BOS API - Init Profile View
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Get Profile Info - Success message

  Scenario: Verify Your Info page Name, Employment Details, Contact Info, Address (Happy path with all Information)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    And Verify Contact Info section of My Profile page

  Scenario: Verify employment details on My Profile page
    Given Verify Employment Details on My Profile page