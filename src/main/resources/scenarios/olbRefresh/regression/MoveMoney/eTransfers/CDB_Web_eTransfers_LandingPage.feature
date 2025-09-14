@Web-Regression-eTransfer-LandingPage @BDBN-1480 @BDBN-1827 @BDBN-5271 @BDBN-1930 @BDBN-6271 @BDBN-1724 @BDBN-2065 @BDBN-2568 @BDBN-1818 @BDBN-1928
@BDBN-3220 @BDBN-1821 @BDBN-9207 @BDBN-10204

Feature: CDB - Web - Regression - eTransfers - Landing Page

  Scenario: Pre-Condition - Login with E-Transfer Card - Landing Page
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - EMT : Get EMT Profile
    And BOS - EMT : Get EMT Transaction History V03
    And BOS - EMT : Get EMT Recipient List V02
    And Get Registered EMT Email Address
    And Launch app and Verify Home Screen
    And Login customer with card number
    When Wait For Account Summary Screen to Load
    And Click on Interac e-Transfers Link
    And Wait for Interac eTransfer landing page is displayed

  @EMT0001
  Scenario: Verify Tabs - On EMT Screen
    Given Verify Tabs on ETransfer screen
    Then Click on Send or Request Money Tab on ETransfer
    And Click on E Transfer HistoryTab on ETransfer
    And Click on Manage Contacts Tab on ETransfer
    And Click on Manage AutoDeposit Tab on ETransfer

  @EMT0002
  Scenario: Verify Send or Request Money Tab - Send or Request Money TAB verification
    Given Click on Send or Request Money Tab on ETransfer
    When Verify Add or Search a Contact section on Send or Request Money Tab

  @EMT0012
  Scenario: Verify Contacts - Show More / Show Less behavior
    Given Verify Contacts - Show More / Show Less behavior

  @EMT0003
  Scenario: Verify Send or Request Money Tab - Contact Card Verification
    Given Click on Show more contacts Button
    And Verify Recipients on Send or Request Money Tab
    When Click on "0" Contact Card
    And Verify Send or Request Money Buttons for "0" Contact Card
    And Click on "2" Contact Card
    And Verify Send or Request Money Buttons for "2" Contact Card
    Then Verify Collapsed state for "2" Contact Card
    And Click on Show less contacts Button

  @EMT0004
  Scenario: Verify your recent EMT Transaction History
    Given Click on Send or Request Money Tab on ETransfer
    When Verify Recent EMT Transactions History on the Send or Request Money Tab

  @EMT0005
  Scenario: Verify your e-Transfer email address
    Given Verify ETransfer Email Address on the Send or Request Money Tab

  @EDITEMTEMAIL0001
  Scenario: Verify EDIT your e-Transfer email address modal
    Given Click on EDIT EMT Email Address
    Then Verify EDIT EMT Email Address Modal

  @EDITEMTEMAIL0002
  Scenario: EDIT your e-Transfer email address modal - Mandatory Inline Error
    Given Clear Email Address on EDIT EMT Email Address
    When Click on Update EMAIL Address Button
    Then Verify Mandatory Email Address Inline Error

  @EDITEMTEMAIL0003
  Scenario: EDIT your e-Transfer email address modal - Invalid Email Inline Error
    Given Click on EDIT EMT Email Address
    And Enter Invalid Email Address
    When Click on Update EMAIL Address Button
    Then Verify Invalid Email Address Inline Error

  @EDITEMTEMAIL0004
  Scenario: EDIT your e-Transfer email address modal - Update Email
    Given Click on EDIT EMT Email Address
    And Clear Email Address on EDIT EMT Email Address
    And Enter Random Email Address
    When Click on Update EMAIL Address Button
    Then Verify snack bar alert is seen
    And Verify ETransfer Email Address on the Send or Request Money Tab
    And BOS - Sign In : Verify Credential and Authenticate
    And BOS - EMT : Get EMT Profile
    And Get Registered EMT Email Address
    And Verify ETransfer Email Address on the Send or Request Money Tab

  @EMT0009
  Scenario: Verify Send or Request Money Tab - Verify Predictive Search
    Given Enter "e" string on Search Contact
    When Verify Contacts Predictive Search Results
    Then Clear Contact Predictive Search InputBox

  @EMT0010
  Scenario: Verify Send or Request Money Tab - Verify Predictive Search with 2 words
    Given Enter "jon snow" string on Search Contact
    When Verify Contacts Predictive Search Results
    Then Clear Contact Predictive Search InputBox

  @EMT0011
  Scenario: Verify Send or Request Money Tab - Select Searched result
    Given Enter "test" string on Search Contact
    When Verify Contacts Predictive Search Results
    And Select "0" predictive result
    Then Verify Send or Request Money Buttons for "0" Contact Card
    And Clear Contact Predictive Search InputBox

    #Add Contact Inline Error validations
  @ADDCONTACTERR001
  Scenario: Add contact - Mandatory email and Name
    Given Reset EMT Contact Data Object
    And Click on Add Contact link on Send or Request Money Tab
    When Verify Add Contact TakeOver
    And Click on Add Contact Button on takeOver
    Then Verify 'Contact Name' mandatory Inline Error
    And Verify 'Contact Email' mandatory Inline Error

  @ADDCONTACTERR002
  Scenario: Add contact - Special characters on email and Name
    Given Enter Special Char in Name on the Name field on TakeOver
    And Enter Special Char on the Email field on TakeOver
    When Click on Add Contact Button on takeOver
    Then Verify 'Contact Name' contains special characters Inline Error
    And Verify 'Contact Email' contains special characters Inline Error

  @ADDCONTACTERR003
  Scenario: Add contact - Duplicate Name Banner Error
    Given Enter 'Duplicate Name' on Name field on TakeOver
    And Enter a random email on the email on TakeOver
    When Click on Add Contact Button on takeOver
    Then Verify 'Duplicate Recipient Name' error Banner on TakeOver

  @ADDCONTACTERR004
  Scenario: Add contact - Duplicate email Banner Error
    Given Enter a random name on the name on TakeOver
    And Enter 'Duplicate Email' on email field on TakeOver
    When Click on Add Contact Button on takeOver
    Then Verify 'Duplicate Recipient Email' error Banner on TakeOver