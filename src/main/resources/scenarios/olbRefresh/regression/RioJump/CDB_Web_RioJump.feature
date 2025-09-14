@Web-Regression-RIOJump @BDBN-1557 @BDBN-1559 @BDBN-7245

Feature: BDBN - Web - Regression - SSO Rio Jump

  @RIOA-0001
  Scenario: Login - SSO Rio Jump
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Rio Account
    Then Verify User is in Rio Page
      And Click to go back to CDB Page
      And Wait For Account Summary Screen to Load
      And Click on Rio Account
      And Verify User is in Rio Page
      And Click on SignOut in RIO App
      And Login customer with card number
      And Wait For Account Summary Screen to Load