@Web-Regression-MortAccLumpSumPayNav @BDBN-2710 @BDBN-2711 @BDBN-2712
Feature: Check Mortgage Account Payments Hub Page Post Sign In

  #@MALSP stands for Mortgage Account Lump Sum Payment
  Scenario: Launch and Verify Mortgage Account Payments Hub Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Linked Mortgage Account to Select on Account Summary Page
    And Wait For Account Details Screen to Load
    When User Click on Payments Tab on Mortgage Details page
    Then User is on Mortgage Account Payments Hub Page

  #Alternate Flow Navigate to "Learn more about your prepayment options" Link Start

  @MALSP0009
  Scenario: Check User Navigate to Learn More About Your Prepayment Options Link from Lump Sum Payment Takeover
    Given Lump Sum Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Lump Sum Payment Card Link
    And Verify Lump Sum Payment Takeover Opened
    Then Verify Prepayment Options Link Navigation Works on Lump Sum Payment
    Then User Click on Lump Sum Payment Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  #Alternate Flow Navigate to "Learn more about your prepayment options" Link End

  #Alternate Flow Verify Payment Amount Tool Tip Start

  @MALSP0010
  Scenario: Check Payment Amount Tool Tip on Lump Sum Payment Takeover
    Given Lump Sum Payment Takeover Is Not Opened
    And User is on Mortgage Account Payments Hub Page
    When User Click on Lump Sum Payment Card Link
    And Verify Lump Sum Payment Takeover Opened
    Then Verify Payment Amount Tool Tip on Lump Sum Payment
    Then User Click on Lump Sum Payment Takeover Exit Button
    And User is on Mortgage Account Payments Hub Page

  #Alternate Flow Verify Payment Amount Tool Tip End