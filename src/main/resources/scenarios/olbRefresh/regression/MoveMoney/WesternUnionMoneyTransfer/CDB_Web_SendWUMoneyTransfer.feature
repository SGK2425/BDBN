@Web-Regression-WU-SendMT @BDBN-2748 @BDBN-14767 @BDBN-14768 @BDBN-16318 @BDBN-2988 @BDBN-14774

Feature: Send Western Union Money Transfer functionality for Retail
 #This script will check the Western Union functionality

  Scenario: Pre Condition  - Western Union Money Transfer Data Setup
    Given BOS - Sign In : Verify Credential and Authenticate
      And BOS - Western Union Money Transfer : Init IntRemit Landing
      And BOS - Western Union Money Transfer : Registered
      And BOS - Western Union Money Transfer : Init Send Money Transfer
    Then Setup data for WU Money Transfer

  @WUREG007
  Scenario: Verify Send WU Step 1 content
    Given  Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Western Union Money Transfer Link
      And Verify user is on Western Union Money Transfer
      And Click on Send Money button on Western Union Landing Page
      And Check for Fraud Modal on Western Union Money Transfer
      And User Clicks on the Fraud Modal checkbox
      And Click Continue on Fraud Modal takeover for Western Union Money Transfer
      And Verify User is on Send Western Union Money Transfer Step 1
   Then Verify Send Western Union Money Transfer Step 1 Content

  @WUREG018
  Scenario: Verify the inline and top notification errors when dropdowns are not selected
    Given Verify User is on Send Western Union Money Transfer Step 1
    When User Clicks on Continue Button on Send Western Union Money Transfer
    Then Verify Inline Errors On Send WU Form When Dropdowns Not Selected

  @WUREG024
  Scenario: Verify the inline and top notification errors on Recipient Info section
    Given Verify User is on Send Western Union Money Transfer Step 1
      And WU - Verify Inline Errors On Send WU Form - Recipient Info section

  @WUREG025
  Scenario: Verify the inline and top notification errors on Security Info section
    Given Verify User is on Send Western Union Money Transfer Step 1
      When Select "Afghanistan" from Country dropdown on Send Western Union Money Transfer
      And BOS - Western Union Money Transfer : Get Country Info for "Afghanistan"
      And Select Currency from the dropdown of Send Western Union Money Transfer
    Then WU - Verify Inline Errors On Send WU Form - Security Info section

  @WUREG026
  Scenario: Verify the inline errors on Exchange Component Info section
    Given Verify User is on Send Western Union Money Transfer Step 1
      And WU - Verify Inline Errors On Send WU Form - Exchange component section

  @WUREG027
  Scenario: Verify the Exchange Warning banner and Promo code error
    Given Verify User is on Send Western Union Money Transfer Step 1
      And Select "Australia" from Country dropdown on Send Western Union Money Transfer
      And BOS - Western Union Money Transfer : Get Country Info for "Australia"
      And Select account from the dropdown on Send Western Union Money Transfer
      And Select Currency from the dropdown of Send Western Union Money Transfer
      And WU - Verify Exchange Warning Banner on Send WU Form
      And WU - Verify Promotion Code Error on Send WU Form

  @WUREG013
  Scenario: Verify Country dropdown functionality on Send WU with Province and City
    Given Verify User is on Send Western Union Money Transfer Step 1
    When Select "Mexico" from Country dropdown on Send Western Union Money Transfer
      And BOS - Western Union Money Transfer : Get Country Info for "Mexico"
      And Select Province and City on Send Western Union
    Then Verify Restriction Message for the country

  @WUREG014
  Scenario: Verify Country dropdown functionality on Send WU without Province
    Given Verify User is on Send Western Union Money Transfer Step 1
    When Select "Bahamas" from Country dropdown on Send Western Union Money Transfer
      And BOS - Western Union Money Transfer : Get Country Info for "Bahamas"
      And Select Province and City on Send Western Union
    Then Verify Restriction Message for the country

  @WUREG015
  Scenario: Verify Currency dropdown functionality and fixed rate Exchange Rate Info on Send WU
    Given Verify User is on Send Western Union Money Transfer Step 1
    When Select Currency from the dropdown of Send Western Union Money Transfer
      And Verify Content when Currency is Selected on Send Western Union Money Transfer
    Then Verify Exchange Rate Information Based On Country Selected

  @WUREG019
  Scenario: Verify Floating Rate Exchange Rate Info on Send WU
    Given Verify User is on Send Western Union Money Transfer Step 1
    When Select "Argentina" from Country dropdown on Send Western Union Money Transfer
     And BOS - Western Union Money Transfer : Get Country Info for "Argentina"
    Then Select Currency from the dropdown of Send Western Union Money Transfer
    Then Verify Content when Currency is Selected on Send Western Union Money Transfer
    Then Verify Exchange Rate Information Based On Country Selected

  @WUREG017
  Scenario: Verify Exchange CTA functionality while entering Amount in Destination currency field.
    Given Verify User is on Send Western Union Money Transfer Step 1
    When Select "Austria" from Country dropdown on Send Western Union Money Transfer
     And BOS - Western Union Money Transfer : Get Country Info for "Austria"
    Then Select Currency from the dropdown of Send Western Union Money Transfer
      And Enter Promo code - "A0027" in Send Western Union Money Transfer
      And Enter amount "7" in "Destination" field and verify Exchange Rate on Send Western Union Money Transfer
      And Verify Security Information section on Send Western Union Money Transfer

  @WUREG016
  Scenario: Verify Account, Recipient Info and Exchange CTA functionality while entering Amount in Sender currency field.
    Given Verify User is on Send Western Union Money Transfer Step 1
    When Select "Switzerland" from Country dropdown on Send Western Union Money Transfer
      And BOS - Western Union Money Transfer : Get Country Info for "Switzerland"
      And Select Currency from the dropdown of Send Western Union Money Transfer
    Then Enter amount "10" in "Sender" field and verify Exchange Rate on Send Western Union Money Transfer
      And Enter Promo code - "A0027" in Send Western Union Money Transfer
      And Select account from the dropdown on Send Western Union Money Transfer
      And Enter Recipient's First Name on Send Western Union Money Transfer
      And Enter Recipient's Last Name on Send Western Union Money Transfer
      And Enter Recipient's Email on Send Western Union Money Transfer
      And Verify Security Information section on Send Western Union Money Transfer
      And Enter Security Question on Send Western Union Money Transfer
      And Enter Security Answer on Send Western Union Money Transfer
      And Re-Enter Security Question on Send Western Union Money Transfer
      And Verify Security Information section on Send Western Union Money Transfer

  @WUREG020
  Scenario: Verify cancel functionality on Send WU
    Given Verify User is on Send Western Union Money Transfer Step 1
    When User Clicks on Cancel Button on Send Western Union Money Transfer
    Then Verify Cancel banner content on Send Western Union Money Transfer - Step "1"
      And User Clicks Stay Button on Send Western Union Money Transfer - Step "1"
      And Verify User is on Send Western Union Money Transfer Step 1
      And User Clicks on Cancel Button on Send Western Union Money Transfer
      And User Clicks Leave Button on Send Western Union Money Transfer - Step "1"
      And Verify user is on Western Union Money Transfer
      And Click on Send Money button on Western Union Landing Page

  @WUREG008
  Scenario: Verify browser back and page refresh on Send WU
    Given Verify User is on Send Western Union Money Transfer Step 1
    When Select Back Button
    Then Verify user is on Western Union Money Transfer
      And Click on Send Money button on Western Union Landing Page
      And Verify User is on Send Western Union Money Transfer Step 1
      And User refresh browser
      And Verify User is on Send Western Union Money Transfer Step 1

  @WUREG021
  Scenario: Verify Send WU Step 2
    Given Verify User is on Send Western Union Money Transfer Step 1
    When Select "France" from Country dropdown on Send Western Union Money Transfer
      And BOS - Western Union Money Transfer : Get Country Info for "France"
      And Verify Restriction Message for the country
      And Select Currency from the dropdown of Send Western Union Money Transfer
      And Enter Promo code - "A0027" in Send Western Union Money Transfer
    Then Enter amount "10" in "Sender" field and verify Exchange Rate on Send Western Union Money Transfer
      And Select account from the dropdown on Send Western Union Money Transfer
      And Enter Recipient's First Name on Send Western Union Money Transfer
      And Enter Recipient's Last Name on Send Western Union Money Transfer
      And Click on - Send your recipient a notification email checkbox
      And Enter Recipient's Email on Send Western Union Money Transfer
      And Enter Security Question on Send Western Union Money Transfer
      And Enter Security Answer on Send Western Union Money Transfer
      And Re-Enter Security Question on Send Western Union Money Transfer
      And User Clicks on Continue Button on Send Western Union Money Transfer
      And Verify User is on Send Western Union Money Transfer Step 2
      And Verify Send Western Union Money Transfer Step 2

  @WUREG022
  Scenario: Verify Edit functionality on Send WU Step 2 and verify country with Security Questions
    Given Verify User is on Send Western Union Money Transfer Step 2
      And User Clicks Edit button Send Western Union Money Transfer - Step 2
      And Verify User is on Send Western Union Money Transfer Step 1
    When Select "Australia" from Country dropdown on Send Western Union Money Transfer
      And BOS - Western Union Money Transfer : Get Country Info for "Australia"
      And Verify Restriction Message for the country
      And Select Currency from the dropdown of Send Western Union Money Transfer
    Then Enter amount "10" in "Sender" field and verify Exchange Rate on Send Western Union Money Transfer
      And User Clicks on Continue Button on Send Western Union Money Transfer
      And Verify User is on Send Western Union Money Transfer Step 2
      And Verify Send Western Union Money Transfer Step 2

  @WUREG023
  Scenario: Verify Send WU Step 3 and verify details on Money Transfer history
      Given Verify User is on Send Western Union Money Transfer Step 2
      When Click on Terms and Conditions checkbox on Send Western Union Money Transfer - Step 2
        And User Clicks on Continue Button on Send Western Union Money Transfer
        And Verify and Submit RSA Challenge prompt on Send Western Union Money Transfer - Step 2
        And Verify Send Western Union Money Transfer Step 3
        And Click on Done Button on Send Western Union Money Transfer - Step 3
        And Verify user is on Western Union Money Transfer
        And Click on Money Transfer History tab on Western Union Landing Page
      Then Verify Transaction details on WU Money Transfer