@Web-Regression-MortAccIncMortPayNav @BDBN-2716 @BDBN-4489 @BDBN-2717 @BDBN-2718
Feature: Check Mortgage Account Payments Hub Page Post Sign In

  #@MAIMP stands for Mortgage Account Increase Mortgage Payments

  Scenario: Launch and Verify Mortgage Account Payments Hub Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Linked Mortgage Account to Select on Account Summary Page
    And Wait For Account Details Screen to Load
    When User Click on Payments Tab on Mortgage Details page
    Then User is on Mortgage Account Payments Hub Page

  #Alternate Flow Navigate to "Learn more about your prepayment options" Link Start

  @MAIMP0013
  Scenario: Check User Navigate to Learn More About Your Prepayment Options Link from Increase Mortgage Payments Takeover
    Given Increase Mortgage Payments Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Increase Mortgage Payment Card Link
    And Verify Increase Mortgage Payments Takeover Opened
    Then Verify Prepayment Options Link Navigation Works on Increase Mortgage Payments
    Then User Click on Increase Mortgage Payments Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  #Alternate Flow Navigate to "Learn more about your prepayment options" Link End

  #Alternate Flow Verify Payment Amount Tool Tip Start

  @MAIMP0014
  Scenario: Check New Payment Amount Tool Tip on Increase Mortgage Payments Takeover
    Given Increase Mortgage Payments Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Increase Mortgage Payment Card Link
    And Verify Increase Mortgage Payments Takeover Opened
    Then Verify New Payment Amount Tool Tip on Increase Mortgage Payments
    Then User Click on Increase Mortgage Payments Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  #Alternate Flow Verify Payment Amount Tool Tip End