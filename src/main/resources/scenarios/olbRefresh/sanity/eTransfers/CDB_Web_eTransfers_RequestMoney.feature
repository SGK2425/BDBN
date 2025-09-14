@Web-Sanity-RequestMoney

Feature: Sanity - Request Money Forms / Review / Submit and Confirm

  @CDB_SAN_RequestMoney_0001
  Scenario: Pre-Condition - Cancel all Pending Money Requests, to avoid the Max Money Request sent condition. Ensure EMT Contacts available
    Given CHS - EMT: Get and Save EMT Profile ID
    Then CHS - EMT: Setup: Cancel pending Money Requests that were initiated before "4" hours
      And CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts
      And BOS - EMT : init Send EMT Money Request
      And Reset Money Request Object

  @CDB_SAN_RequestMoney_0002
  Scenario: Verify Request Money form for Inline Errors
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed
      And Click on Send or Request Money Tab on ETransfer
      And Click on "1" Contact Card
      And Click Request Money on "1" Contact Card
      And Wait for Request money form to Load
    When Select Continue Button on Request Money Form
    Then Verify Amount and Account Empty In-Line error
      And Enter amount "30000.15" in Request Money form
      And Select Continue Button on Request Money Form
      And Verify Amount Max limit and Account Empty In-Line error
      And Select Deposit into Account index "0" on Request Money Form
      And Select Continue Button on Request Money Form
      And Verify Amount Max limit In-Line error

  @CDB_SAN_RequestMoney_0003
  Scenario: Verify Request Money Confirmation Screen details
    Given Enter amount "0.01" in Request Money form
      And Enter message "Request For Money via Automated Cases .... because you are special. Please do not fulfill" in Request Money form
    When Select Continue Button on Request Money Form
      And Verify Verification Screen Content
      And Select Send Request Button
    Then Verify Confirmation Screen Content and Select All done Button

  @CDB_SAN_RequestMoney_0004
  Scenario: Request Clean-up using BOS
    Given BOS - EMT : Sign In and Get EMT Profile
      And BOS - EMT : Get EMT Money Request History
      And BOS - EMT : Cancel newly created EMT Money Request