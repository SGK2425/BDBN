@Web-Regression-AccountDetails-MasterCreditCard-PREPAID @BDBN-2001 @BDBN-3003
Feature: Verify Account Details page for PrePaid Master when login with Master CreditCard

  Scenario:  Login and verify Credit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

  @ACCD005 @ACCD006
  Scenario:  Navigate and Verify Account Details Page for PRE-PAID Master card
    Given Navigate to Master Card Account Details page
      And Wait For Account Details Screen to Load
      And Verify Overview tab is Selected on Account Details page
    Then Verify if Interest Rate Accordion available for Pre-Paid Master Credit Card
    Then Verify if Last Statement Accordion is Expanded by Default
      And Verify the Heading Title of Last Statement Accordion
      And Verify all of the Labels under Last Statement Accordion
      And Verify Date format under Last Statement Accordion
    And Navigate to Account Summary page

#=================Notes======================
# 5280610000004263 Prepaid Credit card needs to use
