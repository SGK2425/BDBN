@Web-Regression-eTransfers-AutoDeposit @Web-Regression-eTransfer-AutoDepositSB @BDBN-1795 @BDBN-1794 @BDBN-1788 @BDBN-9207 @BDBN-10470
Feature: Regression - Auto Deposit Forms / Registration / Delete Registration

  Scenario: Pre-Condition - Delete all Non Registered Auto Deposit Registrations
    Given BOS - Sign In : Verify Credential and Authenticate
      And CHS - EMT: Get and Save EMT Profile ID
      And BOS - EMT : Get EMT Profile
      And Get Registered EMT Email Address
    Then CHS - EMT: Setup: Delete all non-registered AutoDeposit Registrations

  Scenario: Login and Navigate to Interac E-Transfer
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed

  #ADD AutoDeposit - Inline Errors
  @AutoDeposit001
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

  @AutoDeposit002
  Scenario: Verify AutoDeposit Default Registration Form - Navigation from Manage AutoDeposit
    Given Click on Manage AutoDeposit Tab on ETransfer
      And Wait for the AutoDeposit list to load
    Then Click on Add Email Button on Manage Auto Deposit Tab
      And Wait For AutoDeposit Form to Load
      And Verify Autodeposit Registration form
      And Verify Email is Pre-Populated in Registration form
      And Verify Legal name for Retail customer

  @AutoDeposit003
  Scenario: Verify AutoDeposit Form Inline Empty State errors
    Given Clear email on Autodeposit Registration Form
    When Select 'Register' button to Submit AD Registration form
    Then Verify Account not selected Error state on AD Registration form
      And Verify Empty Email Error state on AD Registration form

  #ADD AutoDeposit
  @AutoDeposit004
  Scenario: Verify AutoDeposit Registration Submission
    Given Enter email to "addautodepositui@gmail.com" on Autodeposit registration form
      And Select "1" index Account on AD form
    When Select 'Register' button to Submit AD Registration form
    Then Verify AutoDeposit confirmation Banner
      And Wait for the AutoDeposit list to load
      And Verify Newly added AutoDeposit on Manage Auto Deposit Table

  #Delete and Keep AutoDeposit
  @AutoDeposit008
  Scenario: Delete and Keep the Pending Auto Deposit Registrations
    Given Click Delete and Click on Keep on AutoDeposit from Details Page
    When Click on Manage AutoDeposit breadcrumb link on Details Page
      And Wait for the AutoDeposit list to load
    Then Verify Newly added AutoDeposit on Manage Auto Deposit Table

  #Delete AutoDeposit
  @AutoDeposit005
  Scenario: Delete the Pending Auto Deposit Registrations
    Given Delete AutoDeposit from Details Page
    When Verify snack bar alert is seen
      And Wait for the AutoDeposit list to load
      And Verify Empty state of Manage Autodeposit Registration screen
    Then Verify Deleted AutoDeposit not seen on Manage Auto Deposit Table

  Scenario: Verify Deleted Registration not seen on Landing Page
    Given Verify Tabs on ETransfer screen
    When Click on Send or Request Money Tab on ETransfer
    Then Verify Deleted AutoDeposit not seen on Landing Page Auto Deposit Tile
      And Click on Manage AutoDeposit Tab on ETransfer
      And Wait for the AutoDeposit list to load

  #Edit And Cancel Registered AutoDeposit
  @AutoDeposit009
  Scenario: EDIT and Cancel Registered Auto Deposit Registration form validation
    Given Search a Registered Record on List and Click on Details
    When Click on EDIT on Details Page
    Then Verify content of Edit Auto Deposit form
      And Cancel email editing and navigate back to Autodeposit Registration Form
      And Click on Manage AutoDeposit breadcrumb link on Details Page
      And Search a Registered Record on List and Click on Details
      And Click on EDIT on Details Page
      And Cancel email editing and navigate back to Autodeposit Registration Form

  #Edit Registered AutoDeposit
  @AutoDeposit007
  Scenario: EDIT a Registered Auto Deposit Registration - Submission
    Given Select "1" index Account on Edit AD form
    When Click 'Update' button to Submit Edit AD Registration form
    Then Verify snack bar alert is seen
      And Click on Manage AutoDeposit breadcrumb link on Details Page
      And Wait for the AutoDeposit list to load
      And Verify Tabs on ETransfer screen
      And Click on Send or Request Money Tab on ETransfer
      And Verify edited AutoDeposit on Landing Page Auto Deposit Tile

  @EMT0006
  Scenario: Verify Auto Deposit Registration
    Given BOS - Sign In : Verify Credential and Authenticate
      And BOS - EMT : Get EMT Profile
    Then Click on Send or Request Money Tab on ETransfer
      And Verify Auto Deposit Tile on Send or Request Money Tab
#
  @EMT0007
  Scenario: Verify Auto Deposit Registration with Max Auto Deposits
    Given Verify Add Email button on Auto Deposit
      And Add Max number of Auto Deposit Registration
    When Navigate to Account Summary page
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed
    Then Verify Auto Deposit Tile on Send or Request Money Tab
      And BOS - EMT : Delete added Auto Deposit Registration