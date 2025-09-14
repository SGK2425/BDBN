@Web-Regression-RGMT-SendMoney
Feature: CDB - Web - Regression - RGMT - SendMoney

  @RGMT_SendMoney_001
  Scenario: Pre-Condition - Login with Debit Card - Manage Contacts
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - RMGT : Get RetrieveRDMDataset
    And BOS - RMGT : Get RGMT Recipient List
    And BOS - RGMT : Get RGMT FX Indicative Rate
    When Launch app and Verify Home Screen
    And Login customer with card number
    Then Wait For Account Summary Screen to Load
    And Click on RGMT Link
    And Wait for Global Money Transfer page to load

  @RGMT_SendMoney_002
  Scenario: Add country and contact
    Given Click on Add Contact Button on Overview Page
    And Verify Step 1 page in Add Contact TakeOver
    And Select country Uganda
    And Click on Continue Button on takeOver
    And Verify 'What need from add contact' page in Add Contact TakeOver
    And Click on Enter Info Button on takeOver
    And Verify 'Step 2' page in Add Contact TakeOver
    And Enter a random First name on the required First name field on TakeOver
    And Enter a random Last name on the required Last name field on TakeOver
    And Enter a random Address on the required Address field on TakeOver
    And Enter a random City on the required City field on TakeOver
    And Enter a random State/Province on the required State/Province field on TakeOver
    And Click on Continue Button on takeOver
    And Verify 'Step 3' page in Add Contact TakeOver
    And Enter Receiver Bank information
    And Click on Verify Button
    And BOS - RGMT : Get RGMT Bank Details for country
    And Verify Bank information
    And Click on Continue Button on takeOver
    And Verify 'Step 4' page in Add Contact TakeOver
    When Click on Add Contact Button
    And Authenticate with OTP
    Then Verify 'Step 5' page in Add Contact TakeOver
    And Click All done Button
    And Wait for Global Money Transfer page to load

  @RGMT_SendMoney_003
  Scenario: Send money to added country and contact
    Given Click on last added contact on Overview Page
    And Verify Global money transfer Page
    And Click Got It button
    And BOS - RGMT : Get RGMT Transaction Limit for country
    And Verify Step 1 page in Transfer Money
    And Click Continue Button in Transfer Money step
    And Verify From Account Inline Error
    And Verify You send Inline Error in Forward FX Quote
    When Click FX Quote button
    And Click Continue Button in Transfer Money step
    Then Verify They Receive Inline Error in Reverse FX Quote
    And Verify Reason for Sending Inline Error

  @RGMT_SendMoney_004
  Scenario: Forward and Reverse Min Amount Inline Error
    Given Select "1" Account in DropDown
    And Select "1" Reason in DropDown
    And Select "1" Alert in DropDown
    And Click FX Quote button
    And Enter amount "10" in Forward FX Quote
    And Verify min limit inline error in Forward FX Quote
    And Click FX Quote button
    When Enter amount "10" in Reverse FX Quote
    Then Verify min limit inline error in Reverse FX Quote

  @RGMT_SendMoney_005
  Scenario: Forward and Reverse Max Amount Inline Error
    Given Click FX Quote button
    And Enter amount "5001" in Forward FX Quote
    And Verify max limit inline error in Forward FX Quote
    And Click FX Quote button
    When Enter amount "13083431" in Reverse FX Quote
    Then Verify max limit inline error in Reverse FX Quote

  @RGMT_SendMoney_006
  Scenario: Verify Yellow Banner
    Given Click FX Quote button
    And Enter amount "115" in Forward FX Quote
    When Click Continue Button in Transfer Money step
    Then Verify Yellow Banner

  @RGMT_SendMoney_007
  Scenario: How much cost to send money in local currency
    Given Click FX Quote button
    And Enter amount "351560" in Reverse FX Quote
    When Click Exchange button
    And BOS - RGMT : Get RGMT FX Quote amount "351560" in "UGX"
    Then Verify how much they need to send local currency

  @RGMT_SendMoney_008
  Scenario: How much cost to send money in foreign currency
    Given Click FX Quote button
    And Enter amount "120" in Forward FX Quote
    And Click Exchange button
    And BOS - RGMT : Get RGMT FX Quote amount "120" in "CAD"
    And Verify how much they will receive money in foreign currency
    And Verify Exchange rate
    And Enter Sender Information in Transfer Screen
    When Click Continue Button in Transfer Money step
    Then Verify Step 2 Page in Transfer Money
    And Click back button In RGMT

  @RGMT_SendMoney_009
  Scenario: Confirm Transfer
    Given Click Continue Button in Transfer Money step
    And Verify Step 2 Page in Transfer Money
    When Click Confirm Transfer Button
    Then Verify Step 3 Page in Transfer Money
    And Click Check Status Button