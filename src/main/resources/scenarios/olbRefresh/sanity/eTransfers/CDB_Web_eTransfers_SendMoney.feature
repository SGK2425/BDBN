@Web-Sanity-SendMoney
Feature: Regression - Send Money Forms / Review / Submit and Cancel Money Transfer via EMT History

    @CDB_SAN_SendMoney_0001
  Scenario: Pre-Condition - Ensure EMT Contacts available
    Given CHS - EMT: Get and Save EMT Profile ID
      And CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts
      And BOS - EMT : init Send EMT

    @CDB_SAN_SendMoney_0002
  Scenario: Verify send money form by selecting contact
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed
      And Click on Send or Request Money Tab on ETransfer
      And Click on "1" Contact Card
      And Click Send Money on "1" Contact Card
      And Wait for Send Money form to load
      And Verify Send Money form with empty fields
      And Verify Send Money form with empty Security Question Answer fields
      And Select Continue Button on Send Money Form
    Then Verify Amount,Account and Security Question Answer Empty In-Line error

    @CDB_SAN_SendMoney_0003
  Scenario: Verify send money form with values and proceed to review
    Given Enter amount "0.40" in Send Money form
    When Select From your Account on Send Money Form
      And Enter message "Sending you some money via Automated Cases... just because you are special" in Send Money form
      And Input Security question and answer on Send Money Form
      And Select Continue Button on Send Money Form
    Then Wait for Review and Confirm screen to load

    @CDB_SAN_SendMoney_0004
  Scenario: Verify send money verification / review screen and proceed to confirmation
    Given Verify Send Money review screen displayed as expected
    When Send Money details displayed on review screen matches with user input on Send Money form
    Then Submit the Review and confirm details

    @CDB_SAN_SendMoney_0005
  Scenario: Verify send money confirmation screen with details
    Given Send Money Confirmation screen is displayed
    When Verify details displayed on Send Money confirmation screen are as expected
    Then Select 'All Done' in Send Money Confirmation screen

    @CDB_SAN_SendMoney_0006
  Scenario: Verify money transfers sent in History and cancel transfer
    Given Wait for Interac eTransfer landing page is displayed
    When Click on E Transfer HistoryTab on ETransfer
      And Click on Money You Sent Tab
    Then Click on Cancel link on money you sent table list
      And Verify Cancel E-Transfer form and Inline Errors
      And Select account and enter message "Automation Test Cancel" on Cancel Money Request form and proceed to review
      And Verify Cancel Money Transfer Review screen
      And Click on Cancel E Transfer Button on Review Screen
      And Wait and Verify Cancel Money Transfer Confirmation screen

    @CDB_SAN_SendMoney_0007
    Scenario: Clean up in case UI transaction failed
      Given CHS - EMT: Get and Save EMT Profile ID
      When BOS - EMT : Get EMT Transaction History V03
      Then BOS - EMT : Cancel money you sent transfer