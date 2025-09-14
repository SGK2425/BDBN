@Web-Regression-AccountDetails-LendingAccounts @BDBN-1405 @BDBN-1276 @BDBN-1377 @BDBN-1273
Feature: Web - Regression - Lending Accounts Details page

  @LADP002
  Scenario: Login - Lending Account Balance Block
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load
      And User select Lending account with transactions
      And User validate lending card on screen
      And Verify all of the Labels under Balance Block Section of Lending Account
      And Verify Amount format under Balance Block Section of Lending Account
      And Verify Minimum Payment value under Balance Block Section of Lending Account

  @LADP003
  Scenario:  Verify Last Statement Accordion on Lending Account Details page
    Given Verify if Last Statement Accordion is Expanded by Default
    Then Verify the Heading Title of Last Statement Accordion
      And Verify all of the Labels under Last Statement Accordion of Lending Account
      And Verify Date format under Last Statement Accordion of Lending Account
      And Verify Amount format under Last Statement Accordion of Lending Account

#Download CTA removed as per --> https://jira.bmogc.net/browse/PCI-280

#  @LADP004
#  Scenario: Verify Content and Required field validations on Download Your Statement page of Lending Account
#    Given Click on Download Statement button on Overview page of Lending Account
#    Then Verify user is on Download Statement Screen
#      And Verify AccountName and Number format on Download Statement Screen of Lending Account
#      And Verify the content on Download Statement Screen of Lending Account
#      And Verify Required field validation on Download Statement Screen of Lending Account

  @LADP006
  Scenario: Verify Transaction Tables and filters on Lending Account Overview Screen
  Given Verify Transaction Table on Lending Account Overview Screen
    Then Verify Filter button options Overview Page

  @LADP007
  Scenario: Download Transactions on Statement page of Lending Account
    Given User Click on Statements Tab on Account Details
    And User is on Bank Account Statements Hub Page
    And Verify Error Messages on Statement Hub Page
    And Verify eStatements are available
    Then Verify Year is displayed in eStatement Table
    Then Download eStatement And Verify

#  @LADP005
#  Scenario: Verify Content and Required field validations on Download Your Statement page of Lending Account from Transactions Section
#    Given Click on Download Statement link on Overview page of Lending Account
#    Then Verify user is on Download Statement Screen
#      And Verify AccountName and Number format on Download Statement Screen of Lending Account
#      And Verify the content on Download Statement Screen of Lending Account
#      And Verify Required field validation on Download Statement Screen of Lending Account
#
#  @LADP005
#  Scenario: Download Transactions in CSV format on Download Your Statement page of Lending Account from Transactions Section
#    Given Download Transactions in CSV Format on Download Statement Screen of Lending Accounts
#    Then Click and Verify Download Statement Model page is Closed of Lending Account

  @LADP001
  Scenario:  Verify Lending Account Details page with Balance Only - No Details
    Given Navigate to Account Summary page
    Then Click on Personal Loan Plan Account
    Then Wait For Account Details Screen to Load
    And Verify Balance Block Section of Lending Account when No Details
    And Verify Amount format under Balance Block Section of Lending Account
    And Verify Overpaid Indicator under Balance Block Section of Lending Account

#=================Notes======================
# 5007660011004721 Debit card needs to use to Verify Lending Account Details page

