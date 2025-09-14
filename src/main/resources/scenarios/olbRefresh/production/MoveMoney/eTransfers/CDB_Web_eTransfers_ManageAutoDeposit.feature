@Web-Prod-eTransfer-ManageAutoDeposit

Feature: CDB - Web - Prod - eTransfers - Manage Auto Deposit EMT

    Scenario: Pre-Condition - Login with E-Transfer Card - Landing Page
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : Get EMT Auto Deposit Registration List
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed
        And Click on Manage AutoDeposit Tab on ETransfer

    Scenario: Verify AutoDeposit Default Registration Form - Navigation from Manage AutoDeposit
      Given Click on Add Email Button on Manage Auto Deposit Tab
        And Wait For AutoDeposit Form to Load
        And Verify Autodeposit Registration form
        And Verify Legal name for Retail customer
      Then Clear email on Autodeposit Registration Form

    #ADD AutoDeposit
    Scenario: Verify AutoDeposit Registration Submission
      Given Enter email to "addautodepositui@gmail.com" on Autodeposit registration form
        And Select "1" index Account on AD form
      When Select 'Register' button to Submit AD Registration form
      Then Verify AutoDeposit confirmation Banner
        And Wait for the AutoDeposit list to load
        And Verify Newly added AutoDeposit on Manage Auto Deposit Table

    #Delete AutoDeposit
    Scenario: Delete the Pending Auto Deposit Registrations
      Given Delete AutoDeposit from Details Page
      When Verify snack bar alert is seen
      Then Verify Deleted AutoDeposit not seen on Manage Auto Deposit Table