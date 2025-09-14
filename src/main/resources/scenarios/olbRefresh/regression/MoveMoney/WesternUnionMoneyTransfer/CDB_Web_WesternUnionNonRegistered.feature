@Web-Regression-WU-NonRegistered @BDBN-14632 @BDBN-2851 @BDBN-14762

Feature: Western Union Money Transfer Non Registered functionality for Retail
 #This script will check the Western Union functionality

  Scenario: Pre-Condition - DeRegister for Western Union if already registered
    Given CHS - EMT: De-Register a retail Debit card for EMT if already registered

  @WUNREG001
  Scenario: Verify user is navigated to Western Union Non Registered Landing Page
    Given BOS - Sign In : Verify Credential and Authenticate
      And BOS - Western Union Money Transfer : Init IntRemit Landing
      And BOS - Western Union Money Transfer : Non-Registered
    When Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Western Union Money Transfer Link
    Then Verify user is on Western Union Money Transfer
      And Verify content of Western Union Non Registered Landing page

    @WUNREG002
    Scenario: Verify Western union Registration Page
      Given Verify user is on Western Union Money Transfer
      When Click on Register CTA on Western Union Non-Registered Landing Page
      Then Verify user is on Western Union Registration Page

    @WUNREG003
    Scenario: Verify Cancel CTA behavior on Western Union Registration Page
      Given Verify user is on Western Union Registration Page
       And User clicks Cancel on Western Union Registration Page
       And Verify content of Western Union Non Registered Landing page
      When Click on Register CTA on Western Union Non-Registered Landing Page
       And Verify user is on Western Union Registration Page
       And User enters Email address on Western Union Registration Page
       And User clicks Cancel on Western Union Registration Page
      Then User clicks on Stay on Western Union Registration Page
       And User clicks Cancel on Western Union Registration Page
       And User clicks on Leave on Western Union Registration Page
       And Verify content of Western Union Non Registered Landing page

    @WUNREG004
    Scenario: Verify Page Refresh behavior on Western Union Registration Page
      Given Verify content of Western Union Non Registered Landing page
        And Click on Register CTA on Western Union Non-Registered Landing Page
        And User enters Email address on Western Union Registration Page
       When User refresh browser
        And Verify user is on Western Union Registration Page
       Then User clicks Cancel on Western Union Registration Page
        And Verify content of Western Union Non Registered Landing page

    @WUNREG005
    Scenario: Verify Browser back behavior on Western Union Registration Page
      Given Verify content of Western Union Non Registered Landing page
        And Click on Register CTA on Western Union Non-Registered Landing Page
        And Select Back Button
       When Verify content of Western Union Non Registered Landing page
        And Click on Register CTA on Western Union Non-Registered Landing Page
        And User enters Email address on Western Union Registration Page
       Then Select Back Button
        And Verify content of Western Union Non Registered Landing page

      @WUNREG007
      Scenario: Verify Inline Errors on Western Union Registration Page
        Given Verify content of Western Union Non Registered Landing page
        When Click on Register CTA on Western Union Non-Registered Landing Page
        Then Verify the inline errors on WU- Registration page
        Then Select Back Button
        And Verify content of Western Union Non Registered Landing page

    @WUNREG006
    Scenario: Western Union Registration Happy Path
      Given Verify content of Western Union Non Registered Landing page
        And Click on Register CTA on Western Union Non-Registered Landing Page
        And User enters Email address on Western Union Registration Page
       When User clicks Continue on Western Union Registration Page
       Then Verify user is on Western Union Money Transfer
        And Verify the Send Money Transfer Tile on Western Union Landing Page

  Scenario: Clean-up - Delete the registered Email ID
    Given CHS - EMT: De-Register a retail Debit card for EMT if already registered