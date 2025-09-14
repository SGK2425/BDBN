@Web-Regression-MessageCentre @BDBN-7665 @BDBN-8830 @BDBN-7669 @BDBN-9193 @BDBN-8028 @BDBN-9578 @BDBN-7670 @BDBN-9148 @BDBN-10981

Feature: Check Message Centre Post Sign In

  #Pre Condition Start

  Scenario: Pre-Condition - Message Centre - Get All Message
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Message Center : Get Count
    And BOS - Message Center : Get All Messages
    Then Initialize Message Centre HUB Data

  #Pre Condition End

  #Happy Flow Start

  @MC0001
  Scenario: Launch and Verify Message Centre Navigation
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Navigate to Message Centre from Header
    And Message Centre HUB is Opened
    And Verify Components on Message Centre HUB

  @MC0002
  Scenario: Check Inbox Tab Components on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Inbox Tab on Message Centre HUB
    Then Verify Inbox Tab Components on Message Centre HUB

  @MC0003
  Scenario: Check Notices Tab Components on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Notices Tab on Message Centre HUB
    Then Verify Notices Tab Components on Message Centre HUB

  @MC0004
  Scenario: Check Submitted Items Tab Components on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Submitted Items Tab on Message Centre HUB
    Then Verify Submitted Items Tab Components on Message Centre HUB

  #Happy Flow End

  #Delete Message Flow Start

  @MC0005
  Scenario: Check Delete First Message Under Inbox Tab on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Inbox Tab on Message Centre HUB
    Then Verify User Delete First Message Under Inbox Tab on Message Centre HUB

  @MC0006
  Scenario: Check Delete First Message By Navigating to Message Details on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Inbox Tab on Message Centre HUB
    Then Verify User Delete First Message By Navigating to Message Details on Message Centre HUB

  #Delete Message Flow End

  #Message Details Flow Start

  @MC0007
  Scenario: Check First Message Details Under Inbox Tab on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Inbox Tab on Message Centre HUB
    Then Verify First Message Details Under Inbox Tab on Message Centre HUB

  @MC0008
  Scenario: Check First Message Details Under Notices Tab on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Notices Tab on Message Centre HUB
    Then Verify First Message Details Under Notices Tab on Message Centre HUB

  @MC0009
  Scenario: Check First Message Details Under Submitted Items Tab on Message Centre HUB
    Given Message Centre HUB is Opened
    When User Click on Submitted Items Tab on Message Centre HUB
    Then Verify First Message Details Under Submitted Items Tab on Message Centre HUB

  #Message Details Flow End