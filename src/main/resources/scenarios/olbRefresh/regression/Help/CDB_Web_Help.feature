@Web-Regression-HelpPage @BDBN-13328
Feature: BDBN - Web Regression - Help Page

  Scenario: Login - Web Regression - Help Page - When Click Help validate new accordions - Search and Support,  Help Articles,  Digitals demos
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Help centre link
    Then Verify Help centre title
    And Verify new Accordions Search and Support Help Articles and Digitals demos

