@Web-Regression-RGMT-SendMoney-UnitedStates-BMOHarris
Feature: CDB - Web - Regression - RGMT - SendMoney - UnitedStates - BMO Harris

  @RGMT_SendMoney_US_BMOHarris_001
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

  @RGMT_SendMoney_US_BMOHarris_002
  Scenario: Add country and contact
    Given Click on Add Contact Button on Overview Page
    And Verify Step 1 page in Add Contact TakeOver
    And Select country United States BMOHarris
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

  @RGMT_SendMoney_US_BMOHarris_003
  Scenario: Send money to added country and contact
    Given Click on last added contact on Overview Page
    And Verify Global money transfer Page
    And Click Got It button
    And BOS - RGMT : Get RGMT Transaction Limit for country
    And Verify Step 1 page in Transfer Money
    And Select "1" Account in DropDown
    And Click FX Quote button
    And Enter amount "115" in Reverse FX Quote
    When Click Exchange button
    And BOS - RGMT : Get RGMT FX Reverse Quote amount "115.00" in "USD"
    And Verify how much they need to send local currency
    Then Verify Transaction Fees Amount for BMO Harris Account in Step 1 Page
    And Click Continue Button in Transfer Money step
    And Verify Transaction Fees Amount for BMO Harris Account in Step 2 Page
    And Click Confirm Transfer Button
    And Verify Transaction Fees Amount for BMO Harris Account in Step 3 Page
    And Click Check Status Button