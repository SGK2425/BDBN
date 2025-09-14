@Web-Regression-MessageCentreSendE2E @BDBN-9717 @BDBN-8633 @BDBN-7666 @BDBN-9622 @BDBN-10070

#MCSM stands for MessageCentreSendMessage
Feature: Check Send Message E2E in Message Centre Post Sign In

  #Happy Flow Start

  @MCSM0021
  Scenario: Launch and Verify Message Centre Navigation to Send Message for E2E
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Navigate to Message Centre from Header
    And Message Centre HUB is Opened
    And User Click on Send Message Button on Message Centre HUB
    And Send Message Form has Opened in Message Centre
    And User Enters Valid Data to Send Message Form
    Then User Click on Send Message Form Primary Button
    And Message Centre HUB is Opened
    And Verify Sent Message Reference Number on Message Centre HUB

  @MCSM0022
  Scenario: Launch and Verify Reference Number Exists in Submitted Items List on Message Centre HUB
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Navigate to Message Centre from Header
    And Message Centre HUB is Opened
    Then User Click on Submitted Items Tab on Message Centre HUB
    And Verify Message With Reference Number Exists in List on Message Centre HUB

  #Happy Flow End