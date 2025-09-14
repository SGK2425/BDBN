@Mob-Regression-DebitCardRegistration @CDB2-5162
Feature: CDB - Mobile - Regression - Debit Card Registration

  Scenario: DB Test - Remove card from database
    Given Remove card from database - Debit Card Registration

  @ADE001 @CDB2-184
  Scenario: ADE Entry point from sign in
    Given Launch app and Verify Home Screen
    When Click on Debit card registration Link
    And Navigate to Debit card registration step one
    Then Verify Debit card registration step one page context

  @ADE003
  Scenario: Verify AFE terms and conditions page
    Given Click on Quick Setup Terms link - Debit Card Registration
    When Navigate to quick setup terms page content
    Then Click on close button on quick setup terms page
    Then Navigate to Debit card registration step one

  @ADE004
  Scenario: Navigate to Electronic Banking Service Agreement page
    Given Click on Electronic Banking Service Agreement - Debit Card Registration
    When Navigate to Electronic Banking Service Agreement page
    And Switch to Native Context
    Then Click on close button on Electronic Banking Service Agreement page
    And Debit Card Register - Verify leave or stay notification popup content
    And Click on No Stay button on notification popup
    And Switch to Web Context
    And Navigate to Electronic Banking Service Agreement page
    And Switch to Native Context
    And Click on close button on Electronic Banking Service Agreement page
    And Click on Yes leave button on notification popup
    And Switch to Web Context
    Then Navigate to Debit card registration step one

  @ADE002 @CDB2-194
  Scenario: ADE Enter details step cancel flow
    Given Click on Continue button - Debit Card Registration
    When Navigate to Debit card registration step two
    And Verify Debit card registration step two page context
    And Click on Cancel Button - Debit Card Registration
    And User go back to the sign in page
    And Click on Debit card registration Link
    And Navigate to Debit card registration step one
    And Click on Continue button - Debit Card Registration
    And Navigate to Debit card registration step two
    And User enters Card Number and Phone Number
    And Click on Cancel Button - Debit Card Registration
    Then Dismissal banner displays for confirmation
    And User go back to the sign in page

  @ADE005 @CDB2-4844
  Scenario: ADE - Entry Point from Sign-in Step 1 AFE Optout
    Given Click on Debit card registration Link
    And Navigate to Debit card registration step one
    And Click on Register Without Added Features button
    And Navigate to Debit card registration step two

  @ADE006
  Scenario: ADE - Create Password Step 3 User Opted out AFE
    Given User enters Card Number and Phone Number
    And Click on Continue button - Debit Card Registration
    And Navigate to Debit card registration step three
    And Verify Debit card registration step three page context
    And Click on info icon beside the special characters criteria
    And Verify special characters description popup content
    And User enters valid password in create password field
    And Click on SAVE PASSWORD button - Debit Card Registration
    Then User will be taken to the Registration success screen

  Scenario: DB Test - Remove card from database for Opted in AFE
    Then Remove card from database - Debit Card Registration

  @ADE007
  Scenario: ADE - Create Password Step 3 User Opted in AFE
    Given Launch app and Verify Home Screen
    When Click on Debit card registration Link
    And Navigate to Debit card registration step one
    And Click on Continue button - Debit Card Registration
    And User enters Card Number and Phone Number
    And Click on Continue button - Debit Card Registration
    And Navigate to Debit card registration step three
    And Verify Debit card registration step three page context
    And Click on info icon beside the special characters criteria
    And Verify special characters description popup content
    And Click on Cancel Button - Debit Card Registration
    Then Dismissal banner displays for confirmation
    And User go back to the sign in page

  Scenario: DB Test - Remove card from database for Opted in AFE
    Then Remove card from database - Debit Card Registration

  @ADE008
  Scenario: ADE - Create Password Step 3 Error handling
    Given Launch app and Verify Home Screen
    When Click on Debit card registration Link
    And Navigate to Debit card registration step one
    And Click on Register Without Added Features button
    And Navigate to Debit card registration step two
    And User enters Card Number and Phone Number
    And Click on Continue button - Debit Card Registration
    And Navigate to Debit card registration step three
    And Click on SAVE PASSWORD button - Debit Card Registration
    Then Verify system highlight the input field and criteria in red

  Scenario: DB Test - Remove card from database at test end
    Then Remove card from database - Debit Card Registration
