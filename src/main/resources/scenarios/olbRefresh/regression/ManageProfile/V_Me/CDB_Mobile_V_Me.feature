@Mob-Regression-Vme-SignUp
Feature: Privacy and Security Settings page

  @Web-Regression-Vme-SignUp @Vme0001
  Scenario: Navigate Privacy & Security Settings page and verify "VMe" Card
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And User Click on Profile header link
      And Click on Profile and Settings
    Then Navigate to Privacy and Security
      And Verify VMe card

  @Vme0002
  Scenario: Verify VMe Static Content
    Given Click on VMe card
    When Verify VMe Static Screen content
    Then Verify Continue Button for VMe

  @Vme0003
  Scenario: Verify Leave VMe screen Flow
    Given Click on Cancel Button
    When Verify static text for Leave and Stay banner
    Then Click on Leave Button on Leave and Stay Banner
      And Verify Privacy and Security screen

  @Vme0004
  Scenario: Verify Stay on VMe screen Flow
    Given Click on VMe card
      And Verify VMe Static Screen content
    When Click on Cancel Button
    Then Click on Stay Button on Leave and Stay Banner
