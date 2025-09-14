@Web-Regression-AccountDetails-MasterCreditCard @BDBN-807 @BDBN-433 @BDBN-430 @BDBN-1959 @BDBN-699 @BDBN-2548 @BDBN-445
Feature: Verify Account Details page for Master when login with Master CreditCard

  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @ACCD026 @ACCD003
  Scenario: Navigate and Verify Account Details Page is opened for Master card
    Given Navigate to Master Card Account Details page
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page

  @ACCD015
  Scenario: Verify CardName and CardNumber on page Header and on Card Image
    Given Verify CardName on Card Image for Master Card on Account Details page
    Then Verify Card Number format on Card Image for Master Card on Account Details page
      And Verify CardName on Card Image for Master Card on Account Details page
      And Verify Card Number format on page header for Master Card on Account Details page

  @ACCD027
  Scenario: Verify Quick Links Heading
    Given Verify Quick Links Heading exists on Account Details page

  @ACCD008
  Scenario: Verify Labels, Amount, Dates and Button of Balance Block on Account Details page
    Given Verify Balance Block on Account Details page
    Then Verify Amount format on Balance Block on Overview page
      And Verify Amount format for Minimum Payment on Overview page

  @ACCD022 @ACCD024 @ACCD025
  Scenario:  Verify Last Statement Accordion on Account Details page
    Given Verify if Last Statement Accordion is Expanded by Default
    Then Verify the Heading Title of Last Statement Accordion
      And Verify all of the Labels under Last Statement Accordion
      And Verify Date format under Last Statement Accordion
      And Verify Amount format under Last Statement Accordion on Overview page

  @ACCD017 @ACCD019
  Scenario:  Verify Interest Rate Accordion on Account Details page
    Given Verify if Interest Rate Accordion is Collapsed by Default
    Then Verify if Interest Rate Accordion is Expanded after Clicking on it
      And Verify all of the Labels under Interest Rate Accordion
      And Verify the Interest Rate format under Interest Rate Accordion

#  @ACCD013
#  Scenario: Verify Content and Required field validations on Download Your Statement page
#    Given Click and Verify user is on Download Statement Screen from Transactions
#    Then Verify the content on Download Statement Screen
#    And Verify Required field validation on Download Statement Screen of CreditCard

#  @ACCD012
#  Scenario: Download Transactions in CSV format and Verify Last Download Date on Download Your Statement page
#    Given Download Transactions in CSV Format on Download Statement Screen
#    Then Click and Verify Download Statement Model page is Closed
#    And Validate downloaded transactions file header
#    And Navigate to Account Summary page
#    And Navigate to Master Card Account Details page
#    And Wait For Account Details Screen to Load
#    And Verify Overview tab is Selected on Account Details page
#    And Click and Verify user is on Download Statement Screen from Transactions
#    And Verify Last Statement Download Date Format
#    And Click and Verify Download Statement Model page is Closed


#=================Notes======================
# 5007660011004721 Credit card needs to use to Verify Account Detail page for MasterCard
