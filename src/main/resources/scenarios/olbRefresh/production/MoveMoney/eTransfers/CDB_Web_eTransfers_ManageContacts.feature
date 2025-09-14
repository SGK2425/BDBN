@Web-Prod-eTransfer-ManageContacts
Feature: CDB - Web - Prod - eTransfers - Manage Contacts

    Scenario: Pre-Condition - Login with E-Transfer Card - Manage Contacts
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : Get EMT Recipient List V02
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed
        And Click on Manage Contacts Tab on ETransfer

    Scenario: Verify Contacts on Manage Contacts Table
      Then Verify Contacts on Manage Contacts Table