@Web-Regression-AccountDetails-DebitCard @BDBN-807 @BDBN-433 @BDBN-430 @BDBN-1959 @BDBN-699
Feature: Verify Account Details page for Master, VISA and Dinners Club Card when login with DebitCard

  Scenario:  Login and verify Debit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @ACCD026 @ACCD004
  Scenario: Navigate and Verify Account Details Page is opened for VISA card
    Given Navigate to VISA Card Account Details page
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page

  @ACCD028
  Scenario: Verify Labels, Amount, Dates and Button of Balance Block on Account Details page
    Given Verify Balance Block on Account Details page
    Then Verify Amount format on Balance Block on Overview page
    And Verify Amount format for Minimum Payment on Overview page

  @ACCD023 @ACCD024 @ACCD025 @ACCD030
  Scenario:  Verify Last Statement Accordion on Account Details page
    Given Verify if Last Statement Accordion is Expanded by Default
    Then Verify the Heading Title of Last Statement Accordion
    And Verify all of the Labels under Last Statement Accordion
    And Verify Date format under Last Statement Accordion
    And Verify Amount format under Last Statement Accordion on Overview page

  @ACCD017 @ACCD020 @ACCD029
  Scenario:  Verify Interest Rate Accordion on Account Details page
    Given Verify if Interest Rate Accordion is Collapsed by Default
    Then Verify if Interest Rate Accordion is Expanded
    And Verify all of the Labels under Interest Rate Accordion
    And Verify the Interest Rate format under Interest Rate Accordion

  @ACCD026
  Scenario: Navigate and Verify Account Details Page is opened for Master card
    Given Navigate to Account Summary page
    Then Navigate to Master Card Account Details page
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page

  @ACCD008 @ACCD028
  Scenario: Verify Labels, Amount, Dates and Button of Balance Block on Account Details page
    Given Verify Balance Block on Account Details page
    Then Verify Amount format on Balance Block on Overview page
    And Verify Amount format for Minimum Payment on Overview page

  @ACCD022 @ACCD024 @ACCD025 @ACCD030
  Scenario:  Verify Last Statement Accordion on Account Details page
    Given Verify if Last Statement Accordion is Expanded by Default
    Then Verify the Heading Title of Last Statement Accordion
    And Verify all of the Labels under Last Statement Accordion
    And Verify Date format under Last Statement Accordion
    And Verify Amount format under Last Statement Accordion on Overview page

  @ACCD017 @ACCD019 @ACCD029
  Scenario:  Verify Interest Rate Accordion on Account Details page
    Given Verify if Interest Rate Accordion is Collapsed by Default
    Then Verify if Interest Rate Accordion is Expanded
    And Verify all of the Labels under Interest Rate Accordion
    And Verify the Interest Rate format under Interest Rate Accordion

  @ACCD026
  Scenario: Navigate and Verify Account Details Page is opened for Dinners Club card
    Given Navigate to Account Summary page
    Then Navigate to Dinners Club Card Account Details page
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page

  @ACCD028
  Scenario: Verify Labels, Amount, Dates and Button of Balance Block on Account Details page
    Given Verify Balance Block on Account Details page
    Then Verify Amount format on Balance Block on Overview page
    And Verify Amount format for Minimum Payment on Overview page

  @ACCD021 @ACCD024 @ACCD025 @ACCD030
  Scenario:  Verify Last Statement Accordion on Account Details page
    Given Verify if Last Statement Accordion is Expanded by Default
    Then Verify the Heading Title of Last Statement Accordion
    And Verify all of the Labels under Last Statement Accordion
    And Verify Date format under Last Statement Accordion
    And Verify Amount format under Last Statement Accordion on Overview page

  @ACCD017 @ACCD018 @ACCD029
  Scenario:  Verify Interest Rate Accordion on Account Details page
    Given Verify if Interest Rate Accordion is Collapsed by Default
    Then Verify if Interest Rate Accordion is Expanded
    And Verify all of the Labels under Interest Rate Accordion
    And Verify the Interest Rate format under Interest Rate Accordion
    Then Navigate to Account Summary page

#=================Notes======================
# 5007660011004747 Debit card needs to use to Verify Account Detail page for MasterCard, VISA and Dinners Club
