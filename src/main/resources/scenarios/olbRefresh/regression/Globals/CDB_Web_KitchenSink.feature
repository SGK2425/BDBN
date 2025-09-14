@Regression-Errors-Web
Feature: Regression - Example to Launch OLB Refresh Web

  Scenario:  Launch and Verify Kitchen Sink/ Globals In Page Error
    Given Launch app and Verify Home Screen
    When  In Page Error is shown
    Then  Inspect In Page Illustration, Title, Text And Error Code

  Scenario:  Verify Loading Spinner Icon When User Clicks Button
    Given Launch app and Verify Home Screen
    When User Selects a Button that Requires a Page Load or Refresh
    Then  Indicate to the User that the Page is Loading


  Scenario:  Verify Loaded Page is Displayed After User's Notified it's Loading
    Given Indicate to the User that the Page is Loading
    When Page is Loaded and Ready to be Displayed
    Then Display the Loaded Page


  Scenario:  Verify Loading Spinner Icon When User Submits Form
    Given Launch app and Verify Home Screen
    When  User Submits a Form
    When  Page is Loaded and Ready to be Displayed
    Then  Indicate Load Completion To The User

  Scenario:  Verify Loaded Page is Displayed After User's Notified it's Been Loaded
    Given Indicate Load Completion To The User
    Then Display the Loaded Page


  Scenario: Launch and Verify Kitchen Sink and validate Warning Message components
    Given Launch app and Verify Home Screen
    When  Verify Warning Message Components are loading
    Then  Verify Warning Message Close button works to hide warning message


  Scenario: Launch and Verify Kitchen Sink and validate Warning Message components
    Given Verify Warning Message Components are loading
    Then Verify Link jumping Page to is Correct from CTA
  @Sanity
    Scenario: Launch BDBN and Verify Header Components Load and Verify Toggle Language Header
      Given Launch app and Verify Home Screen
      When  Home Page logo loads
      Then  Verify Components Load on Header: Find Us, Contact Us and Language
      And  Verify Toggle language from Header