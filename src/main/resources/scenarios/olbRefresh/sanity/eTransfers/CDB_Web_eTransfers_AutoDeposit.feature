@Web-Sanity-eTransfers-AutoDeposit
Feature: Sanity - Auto Deposit Forms / Registration / Delete Registration

    @CDB_SAN_AutoDeposit_0001
  Scenario: Pre-Condition - Delete all Non Registered Auto Deposit Registrations
    Given BOS - Sign In : Verify Credential and Authenticate
      And CHS - EMT: Get and Save EMT Profile ID
      And BOS - EMT : Get EMT Profile
      And Get Registered EMT Email Address
    Then CHS - EMT: Setup: Delete all non-registered AutoDeposit Registrations

    @CDB_SAN_AutoDeposit_0002
  Scenario: Login and Navigate to Interac E-Transfer
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed

    @CDB_SAN_AutoDeposit_0003
  #ADD AutoDeposit - Inline Errors
  Scenario: Verify Add AutoDeposit form -  Navigation from Landing Page
    Given Click on Send or Request Money Tab on ETransfer
    When Click Add Email link on AutoDeposit Settings
      And Wait For AutoDeposit Form to Load
      And Verify Autodeposit Registration form
      And Verify Email is Pre-Populated in Registration form
      And Verify Legal name for Retail customer
    Then Clear email on Autodeposit Registration Form
      And Select 'Register' button to Submit AD Registration form
      And Verify Account not selected Error state on AD Registration form
      And Verify Empty Email Error state on AD Registration form
      And Click Cancel to Close Autodeposit Registration Form
      And Click Leave Button on Banner Close AD Form
      And Wait for Interac eTransfer landing page is displayed

    @CDB_SAN_AutoDeposit_0004
  Scenario: Verify AutoDeposit Default Registration Form - Navigation from Manage AutoDeposit
    Given Click on Manage AutoDeposit Tab on ETransfer
    And Wait for the AutoDeposit list to load
    Then Click on Add Email Button on Manage Auto Deposit Tab
      And Wait For AutoDeposit Form to Load
      And Verify Autodeposit Registration form
      And Verify Email is Pre-Populated in Registration form
      And Verify Legal name for Retail customer

    @CDB_SAN_AutoDeposit_0005
  Scenario: Verify AutoDeposit Form Inline Empty State errors
    Given Clear email on Autodeposit Registration Form
    When Select 'Register' button to Submit AD Registration form
    Then Verify Account not selected Error state on AD Registration form
      And Verify Empty Email Error state on AD Registration form

    @CDB_SAN_AutoDeposit_0006
  #ADD AutoDeposit
  Scenario: Verify AutoDeposit Registration Submission
    Given Enter email to "addautodepositui@gmail.com" on Autodeposit registration form
      And Select "1" index Account on AD form
    When Select 'Register' button to Submit AD Registration form
    Then Verify AutoDeposit confirmation Banner
      And Wait for the AutoDeposit list to load
      And Verify Columns in Manage Auto Deposit Table
      And Verify Newly added AutoDeposit on Manage Auto Deposit Table

    @CDB_SAN_AutoDeposit_0007
  Scenario: Delete the Pending Auto Deposit Registrations
    Given Delete AutoDeposit from Details Page
    When Verify snack bar alert is seen
      And Wait for the AutoDeposit list to load
      And Verify Columns in Manage Auto Deposit Table
    Then Verify Deleted AutoDeposit not seen on Manage Auto Deposit Table

    @CDB_SAN_AutoDeposit_0008
  Scenario: EDIT and Cancel Registered Auto Deposit Registration form validation
    Given Search a Registered Record on List and Click on Details
    When Click on EDIT on Details Page
    Then Verify content of Edit Auto Deposit form
      And Cancel email editing and navigate back to Autodeposit Registration Form
      And Click on Manage AutoDeposit breadcrumb link on Details Page
      And Search a Registered Record on List and Click on Details
      And Click on EDIT on Details Page

    @CDB_SAN_AutoDeposit_0009
  Scenario: EDIT a Registered Auto Deposit Registration - Submission
    Given Select "1" index Account on Edit AD form
    When Click 'Update' button to Submit Edit AD Registration form
    Then Verify snack bar alert is seen
      And Click on Manage AutoDeposit breadcrumb link on Details Page
      And Wait for the AutoDeposit list to load
      And Verify Tabs on ETransfer screen
      And Click on Send or Request Money Tab on ETransfer
      And Verify edited AutoDeposit on Landing Page Auto Deposit Tile