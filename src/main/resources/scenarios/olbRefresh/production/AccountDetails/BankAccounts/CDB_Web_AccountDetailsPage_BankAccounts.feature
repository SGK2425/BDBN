@Web-Prod-BankAccountDetails
Feature: Verify Account Details page for Bank Accounts when login with DebitCard

  Scenario:  Login and verify Debit Card Account Summary page
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load

  Scenario:  Navigate to Account Detail page and Verify Overview tab is selected for Chequing Account
    Given Click on Chequing Account by Last 4 Digit
    When Wait For Account Details Screen to Load
    Then Verify Overview tab is Selected on Account Details page

  Scenario: Verify the Header section, Card Image and Labels under Balance Block on Overview tab
    Given Verify Overview tab is Selected on Account Details page
    When Verify the Account Name and Number Format on Overview Page of Bank Accounts
    Then Verify the Card Number Format on Card Image on Overview Page of Bank Accounts
    Then Verify PopOver ToolTip behavior for Money Available on Overview page of Bank Accounts
    Then Verify all of the Labels under Balance Block of Bank Accounts
    Then Verify Amount format of Balance Block on Overview page of Bank Accounts

  Scenario: Verify the Account Info Accordion functionality on Overview tab
    Given Verify if Account Info Accordion is Collapsed by default of Bank Accounts
    When Click on Account Info Accordion on Overview page of Bank Accounts
    Then Verify if Account Info Accordion is Expanded of Bank Accounts
    And Verify PopOver ToolTip behavior for Plan Lead Account on Overview page of Bank Accounts
    And Verify all the Label and Values of Account Info Accordion on Overview page of Bank Accounts

  Scenario: Verify Download Transactions Modal for Bank Accounts (Initial view, All labels, Accounts list and Content)
    Given Click and Verify user is on Download Transaction Screen from Bank Accounts
    When Verify all the labels and content on Download Transaction Modal from Bank Accounts
    Then Verify list of accounts on Download Transaction Modal from Bank Accounts
    And Verify Required field validation on Download Transaction Modal from Bank Accounts

  Scenario: Verify Download Transactions Modal for Bank Accounts (Download Transactions CSV and Close Modal window)
    Given Click on TO Calendar Button on Download Transaction Modal from Bank Accounts
    Then User select today's date
    Then Click on FROM Calendar Button on Download Transaction Modal from Bank Accounts
    And User select today's date
    And Click and Verify Download Transaction in CSV Format for Bank Accounts
    And Click and Verify Download Transaction Modal page is Closed from Bank Accounts
    And Verify downloaded file header
    And Click and Verify Download Transaction Modal page is Closed from Bank Accounts

  Scenario: Verify Bank Account Transaction History Table (Initial and Columns)
    Given Click and Verify Download Transaction Modal page is Closed from Bank Accounts
    Then User verify Transaction Table for Bank Account