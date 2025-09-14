@Web-Sanity-eTransfer-ManageContacts

Feature: CDB - Web - Sanity - eTransfers - Manage Contacts

    @CDB_SAN_eTransfer_ManageContacts_0001
    Scenario: Pre-Condition - Login with E-Transfer Card - Manage Contacts
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : Get EMT Recipient List V02
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
      Then Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed
        And Click on Manage Contacts Tab on ETransfer

    @CDB_SAN_eTransfer_ManageContacts_0002
    Scenario: Verify Sorting for Manage Contacts Table
      Given Verify Columns in Manage Contacts Table
      Then Verify Default sorting for Manage Contacts table
        And Verify descending sorting for Contact on Manage Contacts table
        And Verify ascending sorting for Email Address on Manage Contacts table
        And Verify descending sorting for Email Address on Manage Contacts table
        And Verify ascending sorting for Preferred Language on Manage Contacts table
        And Verify descending sorting for Preferred Language on Manage Contacts table

    @CDB_SAN_eTransfer_ManageContacts_0003
    Scenario: Verify Contacts on Manage Contacts Table
      Then Verify Contacts on Manage Contacts Table