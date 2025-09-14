@Web-Regression-WU-TransferHistory @BDBN-16016 @BDBN-169 @BDBN-2990

Feature: Western Union Money Transfer History

  Scenario: Pre Condition  - Western Union Money Transfer Data
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Western Union Money Transfer : Init IntRemit Landing
    And BOS - Western Union Money Transfer : Registered
    And BOS - Western Union Money Transfer : Get Transaction History

  @WUTH001
  Scenario: Verify Sorting on Western Union Transfer History
    Given  Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Western Union Money Transfer Link
      And Verify user is on Western Union Money Transfer
      And Click on Money Transfer History tab on Western Union Landing Page
      And WU - Verify User is on Western Union Transfer History Tab
      And WU - Verify the Columns on Western Union Money Transfer History page
    Then WU - Verify sorting on Western Union Money Transfer History Table

  @WUTH002
  Scenario: Verify Filter results on Western Union Transfer History
    Given WU - Verify User is on Western Union Transfer History Tab
    When WU - Click on Filter button on Western Union History tab
      # Verifying filter status "Refunded"
      And WU - User Selects Refunded Filter on Western Union History Modal
      And WU - User Clicks Apply button on Western Union History Filter Modal
    Then WU - Verify Filtered Result on Western Union Money Transfer History Table
        # Verifying filter status "Received"
      And WU - Click on Filter button on Western Union History tab
      And WU - User Selects Received Filter on Western Union History Modal
      And WU - User Clicks Apply button on Western Union History Filter Modal
      And WU - Verify Filtered Result on Western Union Money Transfer History Table
        # Verifing filter status "ALL"
      And WU - Click on Filter button on Western Union History tab
      And WU - User Selects All Filter on Western Union History Modal
      And WU - User Clicks Apply button on Western Union History Filter Modal
      And WU - Verify Filtered Result on Western Union Money Transfer History Table

   @WUTH005
   Scenario: Verify Mandatory Errors on Change Recipient Name Modal
     Given WU - Verify User is on Western Union Transfer History Tab
       And BOS - Sign In : Verify Credential and Authenticate
       And WU - Click on a Payee on WU Money Transfer History List
       And WU - Verify User is on Money Transfer Details page
     When WU - Click Edit Recipient Name on WU Money Transfer Details Page
     Then WU - Clear the field values on Change Recipient Name Modal
       And WU - Click Update Recipient Name on Change Recipient Name Modal
       And WU - Verify Mandatory First Name error on Change Recipient Modal
       And WU - Verify Mandatory Last Name error on Change Recipient Modal
       And WU - Verify Mandatory T&C checkbox error on Change Recipient Modal

   @WUTH006
   Scenario: Verify Special Character Errors on Change Recipient Modal
     Given WU - Enter Special Characters on First Name of Change Recipient Modal
     When WU - Click Update Recipient Name on Change Recipient Name Modal
     Then WU - Verify First Name Special Character error on Change Recipient Modal
       And WU - Enter New First Name on Change Recipient Name Modal
       And WU - Enter Special Characters on Last Name of Change Recipient Modal
       And WU - Click Update Recipient Name on Change Recipient Name Modal
       And WU - Verify Last Name Special Character error on Change Recipient Modal
       And WU - Close Change Recipient Modal
       And WU - Click WU Money Details breadcrumb
       And WU - Verify User is on Western Union Transfer History Tab

   @WUTH003
   Scenario: Verify Western Union Money Transfer Change Recipient Name
     Given WU - Verify User is on Western Union Transfer History Tab
       And BOS - Sign In : Verify Credential and Authenticate
       And WU - Click on a Payee on WU Money Transfer History List
       And WU - Verify User is on Money Transfer Details page
     When WU - Click Edit Recipient Name on WU Money Transfer Details Page
      And WU - Validate WU Change Recipient Name Modal
      And WU - Enter New First Name on Change Recipient Name Modal
      And WU - Enter New Last Name on Change Recipient Name Modal
      And WU - Click Terms and Conditions checkbox on Change Recipient Name Modal
      And WU - Click Update Recipient Name on Change Recipient Name Modal
      And WU - Verify Success Message on Change Recipient Name
      And WU - Click WU Money Details breadcrumb
     Then WU - Verify User is on Western Union Transfer History Tab

  @WUTH004
  Scenario: Verify Western Union Money Transfer Cancel Transfer
    Given WU - Verify User is on Western Union Transfer History Tab
      And WU - Click on a Payee on WU Money Transfer History List
      And WU - Verify content on Money Transfer Details page
    When WU - Click on Cancel Transfer CTA on WU Money Transfer Details Page
      And  WU - Verify WU Cancel Details Step 1
      And WU - Click on Continue button on Cancel Money Transfer Step 1
      And WU - Verify WU Cancel Details Step 2
      And WU - Click Terms and Conditions checkbox on Cancel Money Transfer Step 2
      And WU - Click on Continue button on Cancel Money Transfer Step 2
      And WU - Verify WU Cancel Details Step 3
      And WU - Click Done button on Cancel Money Transfer Success page
    Then WU - Verify User is on Western Union Transfer History Tab
