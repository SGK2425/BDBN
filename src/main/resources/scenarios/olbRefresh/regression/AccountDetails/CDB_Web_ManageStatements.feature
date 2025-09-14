@Web-Regression-ManageStatements
Feature: Change Statements Option

  @BDBN-3087 @CS0003 @CS0004
  Scenario: Initial View
    Given OLB Admin Api - UnSuspend card
      And Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Account Type Bank Account
      And User Click on Statements Tab From Bank Account Details Screen
    When User click on Change Statements Option
    Then Verify User is on Make changes page
      And Verify Primary Button is disabled

  @BDBN-3087 @CS0001
  Scenario: Cancel changes without data change
    When User click Cancel on Takeover
    Then Verify Change Statements option

  @BDBN-3087 @CS0002
  Scenario: Cancel changes with data change
    When User click on Change Statements Option
      And Verify User is on Make changes page
      And Change Account Statement type to eStatement
      And User click Cancel on Takeover
    Then User Stay on the Change statements flow

  @BDBN-3087 @CS0005
  Scenario: Change All to eStatements
    When User click Change all to eStatements
    Then Verify User is on Verify changes page

  @BDBN-3088 @CS0006
  Scenario: Cancel changes and stay back
    When User click Cancel on Takeover
      And User Stay on the Change statements flow
    Then Verify User is on Verify changes page

  @BDBN-3088 @CS0006
  Scenario: Cancel changes and leave the flow
    When User click Cancel on Takeover
      And User Leave the Change statements flow
    Then Verify Change Statements option

  @BDBN-3088 @CS0007
  Scenario: Verify Warning when change from eStatement to Paper
    When User click on Change Statements Option
      And Verify User is on Make changes page
      And Change Account Statement type to Paper
      And User click on Primary button
      And Verify Changes Header
    Then Verify Warning Banner for change eStatement to Paper
      And Verify Statement Type "Paper" changes for Account

  @BDBN-3088 @CS0009
  Scenario: Edit Changes and Verify
    When User click Edit on Takeover
    Then Verify User is on Make changes page

  @BDBN-3089 @CS0008
  Scenario: Change Account Statement Type to Paper (Happy path)
    When User click on Primary button
      And Verify Changes Header
      And Verify Statement Type "Paper" changes for Account
      And User click on Confirm changes
    Then Verify Confirmation Page Header and Content
      And Verify Reference Number
      And Verify Statement Type "Paper" changes for Account
      And Verify Print button is displayed
      And User click on Primary button
      And Verify Change Statements option

  @BDBN-8738 @CS0009
  Scenario: Change Statements from Banking services (Happy path)
    Given OLB Admin Api - UnSuspend card
      And Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Bank Services
      And Verify Banking Services Page
    When User click on Change Statements Option from Banking Services
    Then Verify User is on Make changes page
      And Verify Primary Button is disabled
      And Change Account Statement type to eStatement
      And User click on Primary button
      And Verify Changes Header
      And Verify Statement Type "eStatement" changes for Account
      And User click on Confirm changes
      And Verify Confirmation Page Header and Content
      And Verify Reference Number
      And Verify Statement Type "eStatement" changes for Account
      And Verify Print button is displayed
      And User click on Primary button
      And Verify Banking Services Page

  @BDBN-7753 @CS0010
  Scenario: Change Statement Options - Terms and conditions
    Given User click on Change Statements Option from Banking Services
      And Verify User is on Make changes page
      And Verify Primary Button is disabled
      And Change Account Statement type to eStatement
      And User click on Primary button
      And Verify Changes Header
    Then Click Terms and Conditions on Change Statement Options
      And Verify Print on Terms and Conditions modal
