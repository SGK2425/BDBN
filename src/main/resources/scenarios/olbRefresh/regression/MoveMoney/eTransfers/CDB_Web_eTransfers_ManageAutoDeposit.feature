@Web-Regression-eTransfer-ManageAutoDeposit @BDBN-1678 @BDBN-6857 @BDBN-1798 @BDBN-9207

Feature: CDB - Web - Regression - eTransfers - Manage Auto Deposit EMT

    Scenario: Pre-Condition - Login with E-Transfer Card - Landing Page
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And CHS - EMT: Get and Save EMT Profile ID
        And CHS - EMT: Setup: Delete all non-registered AutoDeposit Registrations
        And BOS - EMT : Add Deposit Registrations if none available
        And BOS - EMT : Get EMT Auto Deposit Registration List
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed
        And Click on Manage AutoDeposit Tab on ETransfer

    @MNGAUTODEPOSIT001
    Scenario: Verify Sorting for Manage Auto Deposit Table
      Given Verify Columns in Manage Auto Deposit Table
      Then Verify Default sorting for Manage Auto Deposit Table
        And Verify AutoDeposit Details on Manage Auto Deposit Table

    @ADError001
    Scenario: Duplicate Auto Deposit Email inline error
      Given Verify Columns in Manage Auto Deposit Table
        And Click on Add Email Button on Manage Auto Deposit Tab
        And Wait For AutoDeposit Form to Load
        And Verify Autodeposit Registration form
        And Clear email on Autodeposit Registration Form
      When Enter a duplicate Email ID on AD Registration form
      Then Verify duplicate auto deposit email error on AD Registration form
        And Click Cancel to Close Autodeposit Registration Form
        And Click Leave Button on Banner Close AD Form

    @MNGAUTODEPOSIT002
    Scenario: Verify Auto Deposit Registration with Max Auto Deposits
      Given Add Max number of Auto Deposit Registration
      When Navigate to Account Summary page
        And Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed
        And Click on Manage AutoDeposit Tab on ETransfer
        And Verify Columns in Manage Auto Deposit Table
      Then Verify ascending sorting for Email Address on Manage Auto Deposit Table
        And Verify descending sorting for Email Address on Manage Auto Deposit Table
        And Verify ascending sorting for Account on Manage Auto Deposit Table
        And Verify descending sorting for Account on Manage Auto Deposit Table
        And Verify ascending sorting for Status on Manage Auto Deposit Table
        And Verify descending sorting for Status on Manage Auto Deposit Table

    Scenario: Clean-up AutoDeposit Added
      Given BOS - EMT : Get EMT Auto Deposit Registration List
        And BOS - Search and Open 'Details' of auto Deposit to be deleted from the API
        Then BOS - EMT : Delete added Auto Deposit Registration

    @ADError002
    Scenario: Attempt Delete for an Deleted AutoDeposit ID
      When Delete AutoDeposit from Details Page
      Then Verify 'AutoDeposit already removed' Error Banner on AutoDeposit Details