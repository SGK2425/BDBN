@Web-Prod-RequestMoney
Feature: Prod - Request Money Forms / Review / Submit and Confirm

  Scenario: Verify Request Money form for Inline Errors
    Given BOS - EMT : Sign In and Get EMT Profile
      And BOS - EMT : init Send EMT Money Request
      And Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed
      And Click on Send or Request Money Tab on ETransfer
      And Click on "1" Contact Card
      And Click Request Money on "1" Contact Card
      And Wait for Request money form to Load
      And Verify contact card on Request money form

  Scenario: Verify Request Money Review And Confirmation Screen details
    Given Enter amount "0.01" in Request Money form
      And Select Deposit into Account index "0" on Request Money Form
      And Enter message "Request For Money via Automated Cases .... because you are special. Please do not fulfill" in Request Money form
    When Select Continue Button on Request Money Form
      And Verify Verification Screen Content
      And Select Send Request Button
    Then Verify Confirmation Screen Content and Select All done Button

  Scenario: Verify Money request sent in History
    Given Click on E Transfer HistoryTab on ETransfer
    When Click on Money You Requested Tab
      And Verify Columns in Money You Requested Table
    Then Verify Money Request created in session on Money Requests Table Details Page

  Scenario: Cancel Money request sent from Table and confirm
    Given Click on Cancel on Details Page
    When Verify Cancel Money Request takeOver values
      And Click Cancel Request on Cancel Money Request takeOver
    Then Verify snack bar alert is seen

  Scenario: Request Clean-up using BOS
    Given BOS - EMT : Sign In and Get EMT Profile
      And BOS - EMT : Get EMT Money Request History
      And BOS - EMT : Cancel newly created EMT Money Request