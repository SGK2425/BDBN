@Web-Regression-AccountDetails-BankAccounts @BDBN-958 @BDBN-2068 @BDBN-2069 @BDBN-165 @BDBN-2998 @BDBN-2801 @BDBN-1123 @BDBN-3764 @BDBN-4658 @BDBN-4144 @BDBN-2927
Feature: Verify Account Details page for Bank Accounts when login with DebitCard

  Scenario:  Login and verify Debit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load

#  @ACCS0004
#  Scenario:  Navigate to Account Detail page and Verify Overview tab is selected for Chequing Account
#    Given Click on Chequing Account by Last 4 Digit
#    And Wait For Account Details Screen to Load
#    And Verify Overview tab is Selected on Account Details page
#    And Click on all Links from footer and verify links pages navigation
#
#  @ACCD009
#  Scenario: Verify the Header section, Card Image and Labels under Balance Block on Overview tab
#    Given Verify Overview tab is Selected on Account Details page
#    Then Verify the Account Name and Number Format on Overview Page of Bank Accounts
#    Then Verify PopOver ToolTip behavior for Money Available on Overview page of Bank Accounts
#    Then Verify all of the Labels under Balance Block of Bank Accounts
#    Then Verify Amount format of Balance Block on Overview page of Bank Accounts
#
#  @ACCD035
#  Scenario: Verify the Account Info Accordion functionality on Overview tab
#    Given Verify if Account Info Accordion is Collapsed by default of Bank Accounts
#    Then Click on Account Info Accordion on Overview page of Bank Accounts
#    And Verify if Account Info Accordion is Expanded of Bank Accounts
#    And Verify PopOver ToolTip behavior for Plan Lead Account on Overview page of Bank Accounts
#    And Verify all the Label and Values of Account Info Accordion on Overview page of Bank Accounts
#    And Verify Quick Links exists on Account Details page
#
##    Not applicable to the current build
#
###  @ACCD010
###  Scenario: Verify the Alternative Card Image and Alternative Header when Bank Account not linked to DebitCard on Overview tab
###    Given Navigate to Account Summary page
###    Then Click on Primary Chequing Account by Last 4 Digit
###    And Wait For Account Details Screen to Load
###    And Verify Overview tab is Selected on Account Details page
###    And Verify Alternative Header on Overview page of Bank Accounts
###    And Verify Alternative Card Image on Overview page of Bank Accounts
#
#  @ACCD039 @ACCS0005
#  Scenario: Verify the Account Details page for USD Account on Overview tab
#    Given Navigate to Account Summary page
#      Then Click on USD Chequing Account by Last 4 Digit
#      And Wait For Account Details Screen to Load
#      And Verify Overview tab is Selected on Account Details page
#      And Verify Amount format of Balance Block on Overview page of Bank Accounts
#      And Verify Amount contains USD as Currency for Bank Accounts
#      Then Verify if Account Info Accordion is Collapsed by default of Bank Accounts
#      And Click on Account Info Accordion on Overview page of Bank Accounts
#      And Verify if Account Info Accordion is Expanded of Bank Accounts
#      And Verify PopOver ToolTip behavior for Plan Lead Account on Overview page of Bank Accounts
#      And Verify all the Label and Values of Account Info Accordion on Overview page of Bank Accounts
#      Then User select transaction hyperlink validate transaction Details for Bank Account
#
#  @ACCD033
#  Scenario: Verify Bank Account Transaction History for USD account
#    Given Navigate to Account Summary page
#    Then Click on USD Chequing Account by Last 4 Digit
#    And Wait For Account Details Screen to Load
#    And Verify Overview tab is Selected on Account Details page
#    And Verify All Transactions In US is Displayed for US Bank Account
#
#  @ACCD032
#  Scenario: Verify Bank Account Transaction History (Empty Table)
#    Given Navigate to Account Summary page
#    Then Go to BA empty account
#    And Wait For Account Details Screen to Load
#    And Verify Overview tab is Selected on Account Details page
#    And User validate Empty table is present for Bank Account
#
#  @ACCD036
#  Scenario: Verify Download Transactions Modal for Bank Accounts (Initial view, All labels, Accounts list and Content)
#    Given Navigate to Account Summary page
#    Then Click on Chequing Account by Last 4 Digit
#    Then Wait For Account Details Screen to Load
#      And Verify Overview tab is Selected on Account Details page
#    Then Click and Verify user is on Download Transaction Screen from Bank Accounts
#      And Verify all the labels and content on Download Transaction Modal from Bank Accounts
#      And Verify list of accounts on Download Transaction Modal from Bank Accounts
#
#  @ACCD037
#  Scenario: Verify Download Transactions Modal for Bank Accounts (Required field validations, Date Picker validation)
#    Given Verify Required field validation on Download Transaction Modal from Bank Accounts
#    Then Click on TO Calendar Button on Download Transaction Modal from Bank Accounts
#      And Verify future Date on Calendar is disabled
#    Then Click on TO Calendar Button on Download Transaction Modal from Bank Accounts
#      And Verify last selectable Date on Calendar is in 90 Days range
#    Then Click on FROM Calendar Button on Download Transaction Modal from Bank Accounts
#      And Verify future Date on Calendar is disabled
#    Then Click on FROM Calendar Button on Download Transaction Modal from Bank Accounts
#      And Verify last selectable Date on Calendar is in 90 Days range
#      And Verify Date field validation on Download Transaction Modal from Bank Accounts
#
#  @ACCD038
#  Scenario: Verify Download Transactions Modal for Bank Accounts (Download Transactions CSV and Close Modal window)
#    Given Click on TO Calendar Button on Download Transaction Modal from Bank Accounts
#    Then User select today's date
#    Then Click on FROM Calendar Button on Download Transaction Modal from Bank Accounts
#      And User select today's date
#    And Click and Verify Download Transaction in CSV Format for Bank Accounts
#    And Click and Verify Download Transaction Modal page is Closed from Bank Accounts
#    And Verify downloaded file header
#    And Click and Verify Download Transaction Modal page is Closed from Bank Accounts
#
#  @ACCD042
#  Scenario: Verify Bank Account Transaction History Filter Button
#    Given Navigate to Account Summary page
#    When Click on Chequing Account by Last 4 Digit
#    And Wait For Account Details Screen to Load
#    And Verify Overview tab is Selected on Account Details page

  @ACCD031 @ACCD039
  Scenario: Verify Bank Account Transaction History (Initial view and transaction table validation Default/Initial/Sorting columns)
    Given Click and Verify Download Transaction Modal page is Closed from Bank Accounts
    When Navigate to Account Summary page
    Then Click on Chequing Account by Last 4 Digit
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page
    Then User validate Transaction Table for Bank Account

#=================Notes======================
# 5007660011004747 Debit card needs to use to Verify Account Detail page for MasterCard, VISA and Dinners Club
