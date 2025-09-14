@Web-Regression-MortgageAccountPaymentsHub @BDBN-3437
Feature: Check Mortgage Account Payments Hub Page Post Sign In

  #@MAPHP stands for Mortgage Account Payments Hub Page
  #Happy Flow Start

  @MAPHP0001
  Scenario: Launch and Verify Mortgage Account Payments Hub Page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Linked Mortgage Account to Select on Account Summary Page
    And Wait For Account Details Screen to Load
    When User Click on Payments Tab on Mortgage Details page
    Then User is on Mortgage Account Payments Hub Page

  @MAPHP0002
  Scenario: Verify Lump Sum Payment Card Component
    Given User is on Mortgage Account Payments Hub Page
    And Verify Lump Sum Payment Card Title
    And Verify Lump Sum Payment Card Description
    And User Click on Lump Sum Payment Card Link
    When Exit Takeover on Mortgage Account Payments Hub Page
    Then User is on Mortgage Account Payments Hub Page

  @MAPHP0003
  Scenario: Verify Increase Mortgage Payment Card Component
    Given User is on Mortgage Account Payments Hub Page
    And Verify Increase Mortgage Payment Card Title
    And Verify Increase Mortgage Payment Card Description
    And User Click on Increase Mortgage Payment Card Link
    When Exit Takeover on Mortgage Account Payments Hub Page
    Then User is on Mortgage Account Payments Hub Page

  @MAPHP0004
  Scenario: Verify Skip Mortgage Payment Card Component
    Given User is on Mortgage Account Payments Hub Page
    And Verify Skip Mortgage Payment Card Title
    And Verify Skip Mortgage Payment Card Description
    And User Click on Skip Mortgage Payment Card Link
    When Exit Takeover on Mortgage Account Payments Hub Page
    Then User is on Mortgage Account Payments Hub Page

  #Happy Flow End