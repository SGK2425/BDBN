@Regression-Example-Web
Feature: Regression - Example to Launch OLB Refresh Web

  Scenario: Launch and Verify OLB refresh web home screen
    Given Launch app and Verify Home Screen
    When Login with a "DebitCard" card


  Scenario: Launch and Verify OLB refresh web home screen
    Given Launch app and Verify Home Screen
    When Select Radio Button on Page with Name "optradio"


  Scenario: Launch and Verify OLB refresh web home screen
    Given Launch app and Verify Home Screen
    When Select Checkbox on Page with ID "<string>"

  @data
  Scenario: Run Data setup
    Given Data setup runs