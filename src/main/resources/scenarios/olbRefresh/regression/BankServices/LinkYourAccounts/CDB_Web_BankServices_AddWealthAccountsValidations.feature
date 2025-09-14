@Web-Regression-BankServices-AddWealthAccountsValidations @BDBN-2805
Feature: BDBN - Web - Regression - Bank Services - Add Wealth Accounts Validations

  @AWAV001
  Scenario: Link Your Account - Link Wealth Accounts Content, Hyper link, Tooltip, Inline Errors Validations and Password Masking/Unmasking
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User click on Bank Services Sub-header
    And Verify Banking Services Page
    And Verify Link Account Card Tile on Bank Services page
    Then Navigate to Link Your Account page
    And Navigate to Investment accounts tab on Link Your Account page
    And User Click on Link Investment Account tile
    And Verify Link Investment account modal is opened
    And Verify Link Investment Account Modal page
    And User clicked Close button on Link Investment account modal page

# Card Used 5510290013000301