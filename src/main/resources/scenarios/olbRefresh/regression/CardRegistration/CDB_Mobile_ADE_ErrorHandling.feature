@Mob-Regression-ADE-ErrorHandling
Feature: CDB - Mobile - Regression - Debit Card Registration

  Scenario: DB Test - Remove card from database
    Given Remove card from database - Debit Card Registration

  @ADEError001
  Scenario: ADE Enter details step error handling - Only card number is empty or invalid
    Given Launch app and Verify Home Screen
    When Click on Debit card registration Link
    Then Navigate to Debit card registration step one
    And Click on Continue button - Debit Card Registration
    And Navigate to Debit card registration step two
    And User enters valid Phone Number - Debit Card Registration
    And Click on Continue button - Debit Card Registration
    And Verify inline error for enter debit card number field
    And User enters invalid debit card number
    And Click on Continue button - Debit Card Registration
    And Verify inline error for enter debit card number field
    And User click Cancel and Leave button and back to sign in page

  @ADEError002
  Scenario: ADE Enter details step error handling - Only phone number is empty or invalid
    Given Click on Debit card registration Link
    When Navigate to Debit card registration step one
    Then Click on Continue button - Debit Card Registration
    And Navigate to Debit card registration step two
    And User enters a valid debit card number
    And Click on Continue button - Debit Card Registration
    And Verify inline error for phone number field
    And User enters invalid phone number - Debit Card Registration
    And Click on Continue button - Debit Card Registration
    And Verify inline error for phone number field
    And User click Cancel and Leave button and back to sign in page

  @ADEError003
  Scenario: ADE Enter details step error handling - both card and phone numbers empty
    Given Click on Debit card registration Link
    When Navigate to Debit card registration step one
    Then Click on Continue button - Debit Card Registration
    And Navigate to Debit card registration step two
    And Click on Continue button - Debit Card Registration
    And Verify banner and inline error for debit card and phone number fields

  @ADEError004
  Scenario: ADE Enter details step error handling - card invalid and phone numbers empty
    Given User enters invalid debit card number
    When Click on Continue button - Debit Card Registration
    Then Verify banner and inline error for debit card and phone number fields

  @ADEError005
  Scenario: ADE Enter details step error handling - both card and phone numbers invalid
    Given User enters invalid phone number - Debit Card Registration
    When Click on Continue button - Debit Card Registration
    Then Verify banner and inline error for debit card and phone number fields
    And User click Cancel and Leave button and back to sign in page

  @ADEError006
  Scenario: ADE Enter details step error handling - card empty and phone number invalid
    Given Click on Debit card registration Link
    When Navigate to Debit card registration step one
    Then Click on Continue button - Debit Card Registration
    And Navigate to Debit card registration step two
    And User enters invalid phone number - Debit Card Registration
    And Click on Continue button - Debit Card Registration
    And Verify banner and inline error for debit card and phone number fields
    And User click Cancel and Leave button and back to sign in page

  @ADEError007
  Scenario: ADE Enter details step error handling - information does not match records
    Given Click on Debit card registration Link
    When Navigate to Debit card registration step one
    Then Click on Continue button - Debit Card Registration
    And Navigate to Debit card registration step two
    And User enters a valid debit card and a phone number does not match
    And Click on Continue button - Debit Card Registration
    And Verify banner error for the information does not match records
    And User click Cancel and Leave button and back to sign in page

  @ADEError008
  Scenario: ADE - OTP Integration
    Given Click on Debit card registration Link
    When Navigate to Debit card registration step one
    Then Click on Register Without Added Features button
    And Navigate to Debit card registration step two
    And User enters Card Number and Phone Number
    And Click on Continue button - Debit Card Registration
    And Navigate to Debit card registration step three
    And User enters valid password in create password field
    And Click on SAVE PASSWORD button - Debit Card Registration
    Then User will be taken to the Registration success screen

  @ADEError009
  Scenario: ADE Enter details step error handling - card already registered
    Given Launch app and Verify Home Screen
    When Click on Debit card registration Link
    Then Navigate to Debit card registration step one
    And Click on Register Without Added Features button
    And Navigate to Debit card registration step two
    And User enters Card Number and Phone Number
    And Click on Continue button - Debit Card Registration
    And Verify banner error for debit card already registered
    And User click back to sign in link on the banner error
    And User go back to the sign in page

  Scenario: DB Test - Remove card from database at test end
    Then Remove card from database - Debit Card Registration
