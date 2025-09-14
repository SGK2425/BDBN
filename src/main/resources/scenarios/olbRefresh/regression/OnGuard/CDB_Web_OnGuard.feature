@Web-Regression-OnGuard @BDBN-963 @BDBN-5604
Feature: BDBN - Web - Regression - On Guard

  @OGMV0001 @OGMV0003
  Scenario: Login - OnGuard - Modal Validation
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Chequing Account by Last 4 Digit
      And Wait For Account Details Screen to Load
      And User Click on Account Services Tab From Bank Account Details Screen
      And User Click on OnGuard card
    Then Verify OnGuard Modal