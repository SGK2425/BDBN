@Web-Regression-RequestMoney @BDBN-1609 @BDBN-1679 @BDBN-1680 @BDBN-2042 @BDBN-1612 @BDBN-1870 @BDBN-1822 @BDBN-1725 @BDBN-9207
Feature: Regression - Request Money Forms / Review / Submit and Confirm

  Scenario: Pre-Condition - Cancel all Pending Money Requests, to avoid the Max Money Request sent condition. Ensure EMT Contacts available
    Given CHS - EMT: Get and Save EMT Profile ID
    Then CHS - EMT: Setup: Cancel pending Money Requests that were initiated before "4" hours
      And CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts
      And BOS - EMT : init Send EMT Money Request

  @RequestMoney003
  Scenario: Verify Request Money form for Inline Errors
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed
      And Click on Send or Request Money Tab on ETransfer
      And Click on "1" Contact Card
      And Click Request Money on "1" Contact Card
      And Wait for Request money form to Load
      And Verify contact card on Request money form
    When Select Continue Button on Request Money Form
    Then Verify Amount and Account Empty In-Line error
      And Enter amount "30000.15" in Request Money form
      And Select Continue Button on Request Money Form
      And Verify Amount Max limit and Account Empty In-Line error
      And Select Deposit into Account index "0" on Request Money Form
      And Select Continue Button on Request Money Form
      And Verify Amount Max limit In-Line error

  @RequestMoney001
  Scenario: Verify Request Money Review And Confirmation Screen details
    Given Enter amount "0.01" in Request Money form
      And Enter message "Request For Money via Automated Cases .... because you are special. Please do not fulfill" in Request Money form
    When Select Continue Button on Request Money Form
      And Verify Verification Screen Content
      And Select Send Request Button
    Then Verify Confirmation Screen Content and Select All done Button

  @RequestMoney002
  Scenario: Verify Money request sent in History
    Given Click on E Transfer HistoryTab on ETransfer
    When Click on Money You Requested Tab
      And Verify Columns in Money You Requested Table
    Then Verify Money Request created in session on Money Requests Table Details Page

  @SendReminder001
  Scenario: Send Reminder from details Page 3 times
    Given Click on Send Reminder on Details Page
    When Confirm Send Reminder on banner
    Then Verify Request money send reminder success snackbar
      And Click on Send Reminder on Details Page
      And Confirm Send Reminder on banner
      And Verify Request money send reminder success snackbar
      And Click on Send Reminder on Details Page
      And Confirm Send Reminder on banner
      And Verify Request money send reminder success snackbar

  @SendReminder002
  Scenario: Send 1 more Reminder from table for an error condition
    Given Click on e-Transfer History breadcrumb link
      And Click on Send Reminder on money Requested table
    When Confirm Send Reminder on banner
    Then Verify Request money Send Reminder Error

  @CancelMoneyRequest001
  Scenario: Cancel Money request sent from Details and EXIT
    Given Verify Money Request created in session on Money Requests Table Details Page
    When Click on Cancel on Details Page
    Then Verify Cancel Money Request takeOver values
      And Click Exit on Cancel Money Request takeOver

  @CancelMoneyRequest002
  Scenario: Cancel Money request sent from Table and confirm
    Given Click on e-Transfer History breadcrumb link
      And Click on Cancel on money Requested table
    When Verify Cancel Money Request takeOver values
      And Click Cancel Request on Cancel Money Request takeOver
    Then Verify snack bar alert is seen

  Scenario: Request Clean-up using BOS
    Given BOS - EMT : Sign In and Get EMT Profile
      And BOS - EMT : Get EMT Money Request History
      And BOS - EMT : Cancel newly created EMT Money Request