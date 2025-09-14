@Web-Regression-OnGuard-NA @BDBN-10479
Feature: BDBN - Web - Regression - On Guard Not available

  @OGMV0002
  Scenario: Login - OnGuard Not Available Validation
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Chequing Account by Last 4 Digit
      And Wait For Account Details Screen to Load
      And User Click on Account Services Tab From Bank Account Details Screen
    Then Verify OnGuard card is greyed out