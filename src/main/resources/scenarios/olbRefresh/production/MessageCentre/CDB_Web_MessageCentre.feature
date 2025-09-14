@Web-Prod-MessageCentre

Feature: Check Message Centre Post Sign In

  #Pre Condition Start

  Scenario: Pre-Condition - Message Centre - Get All Message
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Message Center : Get Count
    And BOS - Message Center : Get All Messages
    Then Initialize Message Centre HUB Data

  #Pre Condition End

  #Happy Flow Start

  Scenario: Launch and Verify Message Centre Navigation
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Navigate to Message Centre from Header
    And Message Centre HUB is Opened
    And Verify Components on Message Centre HUB

  Scenario: Check Inbox Tab Components and Details on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Inbox Tab on Message Centre HUB
    Then Verify Inbox Tab Components on Message Centre HUB
      And Verify First Message Details Under Inbox Tab on Message Centre HUB

  Scenario: Check Notices Tab Components and Details on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Notices Tab on Message Centre HUB
    Then Verify Notices Tab Components on Message Centre HUB
      And Verify First Message Details Under Notices Tab on Message Centre HUB

  Scenario: Check Submitted Items Tab Components and Details on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Submitted Items Tab on Message Centre HUB
    Then Verify Submitted Items Tab Components on Message Centre HUB
      And Verify First Message Details Under Submitted Items Tab on Message Centre HUB