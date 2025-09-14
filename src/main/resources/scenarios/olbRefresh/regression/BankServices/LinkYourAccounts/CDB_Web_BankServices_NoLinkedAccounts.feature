@Web-Regression-BankServices-NoLinkedAccounts  @BDBN-7908 @BDBN-2804
Feature: BDBN - Web - Regression - Bank Services - No Linked Accounts Retail and Wealth

  Scenario: Pre-Condition - BOS - Retrieve Linked Accounts Info
    Given BOS - Sign In : Verify Credential and Authenticate
    When BOS - Get Linked Accounts - Success message
    Then BOS - Get Linked Wealth Accounts - Success message

  @LUAR001
  Scenario: Link Your Account - Content and Copy Text when no account is Linked (Retail)
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load
    And User click on Bank Services Sub-header
    And Verify Banking Services Page
    And Verify Link Account Card Tile on Bank Services page
    And Navigate to Link Your Account page
    And Verify Content, Table and Card tiles on Link Your Account page

  @LUAW002
  Scenario: Link Your Account - Content and Copy Text when no account is Linked (Wealth)
    Given Navigate to Investment accounts tab on Link Your Account page
    When Verify Content, Table and Card tiles on Link Investment Account page

# Card Used 5510290013015051