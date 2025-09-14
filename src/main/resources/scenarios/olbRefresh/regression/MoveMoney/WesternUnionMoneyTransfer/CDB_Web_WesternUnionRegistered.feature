@Web-Regression-WU-LandingPage @BDBN-14680 @BDBN-177 @BDBN-12922 @BDBN-14750 @BDBN-178 @BDBN-171- @BDBN-2748 @BDBN-14767 @BDBN-14768 @BDBN-16318 @BDBN-2988 @BDBN-14774

Feature: Western Union Money Transfer functionality for Retail
 #This script will check the Western Union functionality

  Scenario: Pre Condition  - Western Union Money Transfer Data Setup
    Given BOS - Sign In : Verify Credential and Authenticate
      And BOS - Western Union Money Transfer : Init IntRemit Landing
      And BOS - Western Union Money Transfer : Registered

  @WUREG001
  Scenario: Verify user is navigated to Western Union Landing Page
    Given  Launch app and Verify Home Screen
      When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Western Union Money Transfer Link
    Then Verify user is on Western Union Money Transfer
      And Verify Email Tile on Western Union Money Transfer Landing page

  @WUREG002
    Scenario: Verify Western Union Landing Page Refresh and Browser back
      Given Verify user is on Western Union Money Transfer
      When Select Back Button
      Then Wait For Account Summary Screen to Load
        And Click on Western Union Money Transfer Link
        And Verify user is on Western Union Money Transfer
        And User refresh browser
        And Verify user is on Western Union Money Transfer

  @WUREG003
  Scenario: Verify the Send Money Transfer Tile on Western Union Landing Page
    Given Verify user is on Western Union Money Transfer
    When Verify the Send Money Transfer Tile on Western Union Landing Page

  @WUREG009
  Scenario: Verify the Western Union Edit Email Address Modal Content and Update Email address
    Given User Clicks on Send Money tab on Western Union Landing Page
    When User clicks on Edit button on WU Landing page
      And Verify Edit WU Email Address modal is displayed
    Then Verify content and update Edit WU Email address on Edit Modal

  @WUREG010
  Scenario: Verify the Western Union Edit Email Address Modal Cancel Functionality
    Given Verify user is on Western Union Money Transfer
    When User clicks on Edit button on WU Landing page
      And Verify Edit WU Email Address modal is displayed
      And Click on Cancel button on WU Edit Email Address modal
    Then Verify user is on Western Union Money Transfer
      And User clicks on Edit button on WU Landing page
    # Verifying the close button
      And Click on Close button on WU Edit Email Address modal
      And Verify user is on Western Union Money Transfer

  @WUREG011
  Scenario: Verify the Western Union Edit Email Address Modal Error Scenarios
    Given Verify user is on Western Union Money Transfer
    When User clicks on Edit button on WU Landing page
      And Verify Edit WU Email Address modal is displayed
      And Verify Inline Errors on Edit Western Union Email Modal

  @WUREG012
  Scenario: Verify the Western Union Edit Email Address Modal Browser functionality
    Given Verify Edit WU Email Address modal is displayed
    When User refresh browser
#    Then Verify Edit WU Email Address modal is displayed
      And Select Back Button
      And Verify user is on Western Union Money Transfer

  @WUREG005
  Scenario: Click on Send Money Button and go to WU-Fraud Modal Takeover and Check the Browser back and Page Refresh behavior
    #1 User checks for Fraud Modal takeover and selects back button on browser
    Given Verify user is on Western Union Money Transfer
    And Click on Send Money button on Western Union Landing Page
    And Check for Fraud Modal on Western Union Money Transfer
    When Select Back Button
    And Verify user is on Western Union Money Transfer
    #2 User again clicks on Send Money button and clicks on Fraud Modal checkbox and selects back button of browser accepting the alert
    And Click on Send Money button on Western Union Landing Page
    And Check for Fraud Modal on Western Union Money Transfer
    And User Clicks on the Fraud Modal checkbox
    And Select Back Button
    And Verify user is on Western Union Money Transfer
    #3 User performs browser refresh after clicking the Fraud Modal checkbox
    And Click on Send Money button on Western Union Landing Page
    And Check for Fraud Modal on Western Union Money Transfer
    And User Clicks on the Fraud Modal checkbox
    And User refresh browser
    And Check for Fraud Modal on Western Union Money Transfer

  @WUREG006
  Scenario: Verify Cancel CTA behavior for the WU-Fraud Modal Takeover
      #1 User clicks Cancel button on Fraud Modal without clicking the checkbox
    Given Check for Fraud Modal on Western Union Money Transfer
      And Click Cancel on Fraud Modal takeover for Western Union Money Transfer
      And Verify user is on Western Union Money Transfer
      #2 User clicks Cancel button on Fraud Modal after clicking the checkbox
     When Click on Send Money button on Western Union Landing Page
      And User Clicks on the Fraud Modal checkbox
      And Click Cancel on Fraud Modal takeover for Western Union Money Transfer
     Then User clicks on Stay CTA on Fraud Modal dismiss banner
      And Click Cancel on Fraud Modal takeover for Western Union Money Transfer
      And User clicks on Leave CTA on Fraud Modal dismiss banner
      And Verify user is on Western Union Money Transfer