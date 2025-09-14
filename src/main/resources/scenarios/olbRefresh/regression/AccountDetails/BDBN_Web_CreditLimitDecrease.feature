@Web-Regression-CreditLimitDecrease @BDBN-561 @BDBN-563 @BDBN-4849
Feature: Check Credit Limit Decrease Post Sign In

  #Happy Flow Start

  Scenario: Launch and Verify Manage Account Hub Page Account Options
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then User Click on Account Type Credit Card
      And Wait For Account Details Screen to Load
    Then Account Details - User Click on Manage button for Credit Card
      And Account Details - Wait For Manage your Credit card page to load

  @CLD0001
  Scenario: Check Credit Limit Decrease Flow
    When User Click Decrease Credit Limit Link
      And User Enters Valid Data to Credit Limit Decrease Form
    Then User Click Credit Limit Decrease Primary Button
      And Account Details - Wait For Manage your Credit card page to load
      And Verify Decrease Credit Limit Success Banner Displayed on Manage Account Hub Page
      And User Click on Close Button for Decrease Credit Limit Success Banner on Manage Account Hub Page
      And Verify Credit Limit Success Banner Disappear on Manage Account Hub Page
      And Account Details - Wait For Manage your Credit card page to load

  #Happy Flow End

  #Alternate Flow Start

  @CLD0002
  Scenario: Check Credit Limit Decrease Form And Close Through Close Icon
    When User Click Decrease Credit Limit Link
      And Verify Credit Limit Decrease Modal Opened
    Then User Click Credit Limit Decrease Close Icon
      And Account Details - Wait For Manage your Credit card page to load

  @CLD0003
  Scenario: Check Credit Limit Decrease Modal Components
    When User Click Decrease Credit Limit Link
      And Verify Credit Limit Decrease Modal Components
    Then User Click Credit Limit Decrease Exit Button
      And Account Details - Wait For Manage your Credit card page to load

  @CLD0004
  Scenario: Check Credit Limit Decrease Form Field Validations
    When User Click Decrease Credit Limit Link
      And Verify Credit Limit Decrease Form Field Validations
    Then User Click Credit Limit Decrease Exit Button
      And Account Details - Wait For Manage your Credit card page to load

  #Alternate Flow End