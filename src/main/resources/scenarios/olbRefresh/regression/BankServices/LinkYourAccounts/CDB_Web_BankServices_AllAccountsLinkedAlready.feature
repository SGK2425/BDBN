@Web-Regression-BankServices-AllAccountsLinked  @BDBN-8214
Feature: BDBN - Web - Regression - Bank Services - All accounts are linked - Retail

  @AAL001
  Scenario: Link Your Account - Content and Copy Text when no account is Linked (Retail)
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load
    And User click on Bank Services Sub-header
    And Verify Banking Services Page
    And Verify Link Account Card Tile on Bank Services page
    And Navigate to Link Your Account page
    And Verify Link Your Accounts tile when All accounts are linked

# Card Used 5007 6600 1100 4721