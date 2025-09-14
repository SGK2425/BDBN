@Web-Regression-EnhanceTransactionDetails
Feature: CDB - Web - Regression - Manage Cards - ClickToPay(C2P)

  @ETD 0001
  Scenario: Verify Content of Set Up C2P tile and Description
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on linked card to select on Account Summary Page
    And Wait For Account Details Screen to Load
    When Scroll down to Filter icon
    And Click on the first transaction
    And Verify content in ETD page
    Then CLick on Back Arrow from ETD page


