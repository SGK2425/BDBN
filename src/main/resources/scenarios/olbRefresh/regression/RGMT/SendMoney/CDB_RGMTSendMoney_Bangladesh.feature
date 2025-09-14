@Web-Regression-RGMT-SendMoney-Bangladesh
Feature: CDB - Web - Regression - RGMT - SendMoney - Bangladesh

@RGMT_SendMoney_BD_001
  Scenario: Pre-Condition - Login with Debit Card - Manage Contacts
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - RMGT : Get RetrieveRDMDataset
    And BOS - RMGT : Get RGMT Recipient List
    And BOS - RGMT : Get RGMT FX Indicative Rate
    And Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When Click on RGMT Link
    Then Wait for Global Money Transfer page to load

  @RGMT_SendMoney_BD_002
  Scenario: Add country and contact
    Given Click on Add Contact Button on Overview Page
    And Verify Step 1 page in Add Contact TakeOver
    And Select country Bangladesh
    And Click on Continue Button on takeOver
    And Verify 'What need from add contact' page in Add Contact TakeOver
    And Click on Enter Info Button on takeOver
    And Verify Sender Information Page in Add Contact Flow
    And Enter data in Sender Information Page
    And Verify 'Step 2' page in Add Contact TakeOver
    And Enter a random First name on the required First name field on TakeOver
    And Enter a random Last name on the required Last name field on TakeOver
    And Enter a random Address on the required Address field on TakeOver
    And Enter a random City on the required City field on TakeOver
    And Enter Other Mandatory Receiver Details
    And Click on Continue Button on takeOver
    And Verify 'Step 3' page in Add Contact TakeOver
    And Enter Receiver Bank information
    And BOS - RGMT : Get RGMT Bank Details for country
    And Verify Bank information
    And Click on Continue Button on takeOver
    And Verify 'Step 4' page in Add Contact Flow
    When Click on Add Contact Button
    And Authenticate with OTP
    Then Verify 'Step 5' page in Add Contact TakeOver
    And Click All done Button
    And Wait for Global Money Transfer page to load

  @RGMT_SendMoney_BD_003
  Scenario: Send money to added country and contact
    Given Click on last added contact on Overview Page
    And Verify Global money transfer Page
    And Click Got It button
    And BOS - RGMT : Get RGMT Transaction Limit for country
    And Verify Step 1 page in Transfer Money
    And Click Continue Button in Transfer Money step
    And Verify From Account Inline Error
    And Verify You send Inline Error in Forward FX Quote
    And Click FX Quote button
    When Click Continue Button in Transfer Money step
    Then Verify They Receive Inline Error in Reverse FX Quote
    And Verify Reason for Sending Inline Error

  @RGMT_SendMoney_BD_004
  Scenario: Forward and Reverse Min Amount Inline Error
    Given Select "1" Account in DropDown
    And Click FX Quote button
    And Enter amount "10" in Forward FX Quote
    And Verify min limit inline error in Forward FX Quote
    And Click FX Quote button
    When Enter amount "10" in Reverse FX Quote
    Then Verify min limit inline error in Reverse FX Quote

  @RGMT_SendMoney_BD_006
  Scenario: Verify Yellow Banner
    Given Click FX Quote button
    And Enter amount "115" in Forward FX Quote
    When Click Continue Button in Transfer Money step
    Then Verify Yellow Banner

  @RGMT_SendMoney_BD_008
  Scenario: How much cost to send money in foreign currency
    Given Click Exchange button
    And BOS - RGMT : Get RGMT FX Quote amount "115.00" in "CAD"
    And Verify how much they will receive money in foreign currency
    And Verify Exchange rate
    And Enter Sender Information in Transfer Screen
    When Click Continue Button in Transfer Money step
    Then Verify Step 2 Page in Transfer Money
    And Click back button In RGMT

@RGMT_SendMoney_BD_009
  Scenario: Confirm Transfer
    Given Click Continue Button in Transfer Money step
    And Verify Step 2 Page in Transfer Money
    When Click Confirm Transfer Button
    Then Verify Step 3 Page in Transfer Money
    And Click Check Status Button

  @RGMT_SendMoney_BD_010
  Scenario: Verify money transfers sent in Global Transfer History
    Given Verify Columns in Global transfer history Table on RGMT
    And BOS - RGMT : Get RGMT Payment History
    When Search and Click last added contact name on RGMT history page
    Then Verify Transfer Details Page on Money transfer history
    And Click Money transfer history link
    And Verify Columns in Global transfer history Table on RGMT

  @RGMT_SendMoney_BD_011
  Scenario: Delete last contact
    Given Click on Manage Contacts Tab on RGMT
    And Search and Click on Details on a Contact in Manage Contacts Tab
    And Verify View contact Page
    And Click on Delete Contact Button on View contact Page
    When Click on Delete Button on Banner
    Then Verify not seen Deleted Contact on Manage Contacts Tab