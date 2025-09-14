@Web-Bankingservicecards
Feature: Display all the cards on the Banking services page

@BDBN-11536
  Scenario: Login and Verify all the tiles from bank services page post sign in
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And User click on Bank Services Sub-header
    And Verify User navigate to All sections in Banking services


