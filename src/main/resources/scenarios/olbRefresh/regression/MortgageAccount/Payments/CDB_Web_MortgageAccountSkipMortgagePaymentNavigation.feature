@Web-Regression-MortAccSkipMortPayNav @BDBN-2716 @BDBN-4489 @BDBN-2717 @BDBN-2718
Feature: Check Mortgage Account Payments Hub Page Post Sign In

  #@MASMP stands for Mortgage Account Skip Mortgage Payment
  Scenario: Launch and Verify Mortgage Account Payments Hub Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Linked Mortgage Account to Select on Account Summary Page
    And Wait For Account Details Screen to Load
    When User Click on Payments Tab on Mortgage Details page
    Then User is on Mortgage Account Payments Hub Page

  #Alternate Flow Navigate to "Learn More About Skipping Payments" Link Start

  @MASMP0009
  Scenario: Check User Navigate to Learn More About Skipping Payments Link from Skip Mortgage Payment Takeover
    Given Skip Mortgage Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Skip Mortgage Payment Card Link
    And Verify Skip Mortgage Payment Takeover Opened
    Then Verify Learn More About Skipping Payments Link Navigation Works on Skip Mortgage Payment
    Then User Click on Skip Mortgage Payment Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  #Alternate Flow Navigate to "Learn More About Skipping Payments" Link Start

  #Alternate Flow Navigate to "Learn More About Skipping Payments" Link Start

  @MASMP0009
  Scenario: Check User Navigate to Terms and Conditions Link from Skip Mortgage Payment Takeover
    Given Skip Mortgage Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Skip Mortgage Payment Card Link
    And Verify Skip Mortgage Payment Takeover Opened
    Then Verify Terms and Conditions Link Navigation Works on Skip Mortgage Payment
    Then User Click on Skip Mortgage Payment Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  #Alternate Flow Navigate to "Learn More About Skipping Payments" Link Start

  #Alternate Flow Verify Payment Amount Tool Tip Start

  @MASMP0010
  Scenario: Check Date of Next Payment Tool Tip on Skip Mortgage Payment Takeover
    Given Skip Mortgage Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Skip Mortgage Payment Card Link
    And Verify Skip Mortgage Payment Takeover Opened
    Then Verify Date of Next Payment Tool Tip on Skip Mortgage Payment
    Then User Click on Skip Mortgage Payment Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  #Alternate Flow Verify Payment Amount Tool Tip End