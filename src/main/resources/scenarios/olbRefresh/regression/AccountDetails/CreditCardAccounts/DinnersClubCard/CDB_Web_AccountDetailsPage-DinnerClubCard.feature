@Web-Regression-AccountDetails-DinnersClubCreditCard @BDBN-807 @BDBN-433 @BDBN-430 @BDBN-1959 @BDBN-699 @BDBN-2026
Feature: Verify Account Details page for Dinners Club Card when login with Dinners Club CreditCard

  Scenario: Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @ACCD026
  Scenario: Navigate and Verify Account Details Page is opened for Dinners Club card
    Given Navigate to Dinners Club Card Account Details page
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page

  @ACCD007
  Scenario: Verify Labels, Amount, Dates and Button of Balance Block on Account Details page
    Given Verify Balance Block on Account Details page
    Then Verify Amount format on Balance Block on Overview page
      And Verify Amount format for Minimum Payment on Overview page

  @ACCD021 @ACCD024 @ACCD025
  Scenario:  Verify Last Statement Accordion on Account Details page
    Given Verify if Last Statement Accordion is Expanded by Default
    Then Verify the Heading Title of Last Statement Accordion
      And Verify all of the Labels under Last Statement Accordion
      And Verify Date format under Last Statement Accordion
      And Verify Amount format under Last Statement Accordion on Overview page

  @ACCD017 @ACCD018
  Scenario:  Verify Interest Rate Accordion on Account Details page
    Given Verify if Interest Rate Accordion is Collapsed by Default
    Then Verify if Interest Rate Accordion is Expanded
      And Verify all of the Labels under Interest Rate Accordion
      And Verify the Interest Rate format under Interest Rate Accordion
    Then Navigate to Account Summary page

#=================Notes======================
# 5528260001106691 Dinners Club card needs to use to Verify Account Detail page for Dinners Club
