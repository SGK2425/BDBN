@Web-Regression-ManageAccountHub @BDBN-577
Feature: Check Manage Account Hub Page Post Sign In

  @MAO0003 @MAO0004
  Scenario: Launch and Verify Manage Account Hub Page Account Options
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then User Click on Account Type Credit Card
      And User Click on Account Options Tab
      And Verify Account Options Tab Title

  @MAO0001 @MAO0002
  Scenario: Verify Change Your Credit Limit Component
    Given User is on Manage Account Hub Account Options Page
    Then Verify Change Credit Limit Title
    And Verify Change Credit Limit Description
    And Verify Raise Credit Limit Link Text
    And Verify Lower Credit Limit Link Text
    And User Click on Raise Credit Limit Link
    And Exit Takeover on Account Hub Page
    And User Click Decrease Credit Limit Link
    And Exit Modal on Account Hub Page

  @MAO0006
  Scenario: Verify Auto Pay Credit Card Bill Component
    Given User is on Manage Account Hub Account Options Page
    Then Verify Auto Pay Credit Card Bill Title
    And Verify Auto Pay Credit Card Bill Description
    And Verify Auto Pay Credit Card Bill Link
    And Exit Takeover on Account Hub Page

  @MAO0007
  Scenario: Verify Balance Transfer from Other FI or CC Component
    Given User is on Manage Account Hub Account Options Page
    Then Verify Balance Transfer from Other FI or CC Title
    And Verify Balance Transfer from Other FI or CC Description
    And Verify Balance Transfer from Other FI or CC Link
    And Exit Takeover on Account Hub Page

  @MAO0005
  Scenario: Verify Add Authorized User Component
    Given User is on Manage Account Hub Account Options Page
    Then Verify Add Authorized User Title
    And Verify Add Authorized User Description
    And Verify Add Authorized User Link
    #And Exit Add Authorized User Takeover on Account Hub Page