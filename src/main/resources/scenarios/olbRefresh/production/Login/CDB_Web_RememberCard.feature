@Web-Prod-RememberCard
Feature: Remember my card

  Scenario: Remember my card validations
    Given Launch app and Verify Home Screen
    When Fill out blank card number and password
    Then Verify Error Text on card number field
      And Verify Error Text on password field
      And Check Remember card and Verify Nickname field
      And Verify PopOver on Remember card
      And Enter invalid Nickname
      And Verify Error Text for invalid Nickname
      And Enter Nickname greater than 6 chars
      And Verify Max Nickname field length
      And UnCheck Remember card and Verify Nickname field is hidden

  Scenario: Remember card without Nickname
    Given Launch app and Verify Home Screen
    When Login with Remember card without Nickname
    And Launch app and Verify Home Screen
    Then Verify Card is Remembered without Nickname
      And Forget the card No and Verify Card is not removed
      And Select Sign in with different card
      And Login with Remember card without Nickname
      And Sign out from Application
      And Verify Card is remembered once
      And Verify Success Banner and Dismiss
      And Forget the card

  Scenario: Remember card with Nickname
    Given Launch app and Verify Home Screen
    When Login with Remember card with Nickname
      And Launch app and Verify Home Screen
    Then Verify Card is Remembered with Nickname
      And Select Sign in with different card
      And Login with Remember card with same Nickname
      And Launch app and Verify Home Screen
      And Verify Card is remembered once
      And Forget the card

  Scenario: Verify Non Sign In components
    Given Launch app and Verify Home Screen
    When Click on Debit card registration Link
    Then Verify Debit card registration page appears
      And Click on Credit card registration Link
      And Verify Credit card registration page appears
      And Click on Forgot Password Link
      And Verify Forgot password page appears
