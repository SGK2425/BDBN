@Web-Sanity-RememberCard @BDBN-139 @BDBN-288
Feature: Remember my card

  Background: Launch Application
    Given Launch app and Verify Home Screen
#    And OLB Admin Api - UnSuspend card

    @CDB_SAN_RememberCard_0001
  Scenario: Remember my card validations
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

    @CDB_SAN_RememberCard_0002
  Scenario: Remember card without Nickname
    When Login with Remember card without Nickname
      And Sign out from Application
    Then Verify Card is Remembered without Nickname
      And Forget the card No and Verify Card is not removed
      And Select Sign in with different card
      And Login with Remember card without Nickname
      And Wait For Account Summary Screen to Load
      And Sign out from Application
      And Verify Card is remembered once
      And Verify Success Banner and Dismiss
      And Forget the card

    @CDB_SAN_RememberCard_0003
    Scenario: Remember card with Nickname
      When Login with Remember card with Nickname
        And Sign out from Application
      Then Verify Card is Remembered with Nickname
        And Select Sign in with different card
        And Login with Remember card with same Nickname
        And Sign out from Application
        And Verify Card is remembered once
        And Forget the card