@Web-Regression-AccountDetails-VisaCreditCard @BDBN-807 @BDBN-433 @BDBN-430 @BDBN-1959 @BDBN-699 @BDBN-2126
Feature: Verify Account Details page for VISA when login with Visa CreditCard

  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @ACCD041
  Scenario: Verify Account Details page Tab options - Overview / Statements / Rewards
    Given User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page
    And User Click on Credit Card Statements Tab on Account Details
    And Verify Credit Card Statements Tab Title on Account Details
    Then Navigate to Rewards Tab
    And Verify the Main Title Text on Reward tab for  BMO Rewards

  @ACCD026
  Scenario: Navigate and Verify Account Details Page is opened for VISA card
    Given Click on Accounts Link
    When Navigate to VISA Card Account Details page
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page
    And Verify Rewards Points on Account Details Page

  @ACCD034
  Scenario: Verify Labels, Amount, Dates and Button of Balance Block on Account Details page
    Given Verify Balance Block on Account Details page
    Then Verify Amount format on Balance Block on Overview page
      And Verify Amount format for Minimum Payment on Overview page

  @ACCD023 @ACCD024 @ACCD025
  Scenario:  Verify Last Statement Accordion on Account Details page
    Given Verify if Last Statement Accordion is Expanded by Default
    Then Verify the Heading Title of Last Statement Accordion
      And Verify all of the Labels under Last Statement Accordion
      And Verify Date format under Last Statement Accordion
      And Verify Amount format under Last Statement Accordion on Overview page

  @ACCD017 @ACCD020
  Scenario:  Verify Interest Rate Accordion on Account Details page
    Given Verify if Interest Rate Accordion is Collapsed by Default
    Then Verify if Interest Rate Accordion is Expanded
      And Verify all of the Labels under Interest Rate Accordion
      And Verify the Interest Rate format under Interest Rate Accordion

  @ACCD008
  Scenario: Verify Download Your Statement page
    Given Click and Verify user is on Download Statement Screen
    Then Click on Download Transaction Button on Download Statement Screen
    And Verify Required field validation on Download Statement Screen of CreditCard

  @ACCD008
  Scenario: Verify Download Your Statement page is Closed
    Given Click and Verify Download Statement Model page is Closed

#=================Notes======================
# 4139090000020260 Visa card needs to use to Verify Account Detail page for VISA
