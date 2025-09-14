@Web-Sanity-DIT
Feature: Quick verification on DIT Environment is healthy

 #===Home Screen Page quick checks - Prior to SignIn====#
  @Sign-In-Baseline
  Scenario: Verify Non Sign In components
    Given Launch app and Verify Home Screen

 #===SignIn Flow ====#
  @Sign-In-Baseline
  Scenario:  Login and verify loading of Account Summary page
    Given Login customer with card number
    When Wait For Account Summary Screen to Load

 #===Account Summary Page quick checks====#
  @AccountSummary
  Scenario:  Verify greeting message on Account Summary page
    Given Verify Greeting Message on Account Summary Page

  @AccountSummary
  Scenario: Verify Overarcing Categories on Account Summary Page
    Given Verify Bank Accounts Overarcing Category on Account Summary Page
    Then Verify Credit Cards Overarcing Category on Account Summary Page
    Then Verify Loans & Mortgages Overarcing Category on Account Summary Page
    Then Verify Investments Overarcing Category on Account Summary Page

  @AccountSummary
  Scenario: Verify CAD Currency on Account Summary page
    Given Verify CAD Currency should not appear for Accounts on Account Summary

  @AccountSummary
  Scenario: Verify 4 digits of Account Number on Account Summary
    Given Verify Account Number contains 4 digit only on Account Summary

  @AccountSummary
  Scenario:  Verify Overpaid indicator for Credit Card on Account Summary Page
    Given Verify Overpaid Indicator on Account Summary Page for Credit Card

#===Account Detail Page of Bank Accounts quick checks for OVERVIEW tab====#
  @BankAccountDetails
  Scenario:  Navigate to Account Detail page and Verify Overview tab is selected for Chequing Account
    Given Click on Chequing Account by Last 4 Digit
    And Wait For Account Details Screen to Load
    And Verify Overview tab is Selected on Account Details page

  @BankAccountDetails
  Scenario: Verify the Header section, Card Image and Labels under Balance Block on Overview tab
    Given Verify Overview tab is Selected on Account Details page
    Then Verify the Account Name and Number Format on Overview Page of Bank Accounts
    Then Verify the Card Number Format on Card Image on Overview Page of Bank Accounts
    Then Verify PopOver ToolTip behavior for Money Available on Overview page of Bank Accounts
    Then Verify all of the Labels under Balance Block of Bank Accounts
    Then Verify Amount format of Balance Block on Overview page of Bank Accounts

  @BankAccountDetails
  Scenario: Verify the Account Info Accordion functionality on Overview tab
    Given Verify if Account Info Accordion is Collapsed by default of Bank Accounts
    Then Click on Account Info Accordion on Overview page of Bank Accounts
    And Verify if Account Info Accordion is Expanded of Bank Accounts
    And Verify PopOver ToolTip behavior for Plan Lead Account on Overview page of Bank Accounts
    And Verify all the Label and Values of Account Info Accordion on Overview page of Bank Accounts

 #===Account Detail Page of Credit Card quick checks for OVERVIEW tab====#
  @CreditCardDetails
  Scenario:  Navigate to Account Detail page and Verify Overview tab is selected for VISA card
    Given Navigate to Account Summary page
    Then User Click on linked card to select on Account Summary Page
      And Wait For Account Details Screen to Load
      And Verify Overview tab is Selected on Account Details page

  @CreditCardDetails
  Scenario: Verify CardName and Card Number format on page Header
    Given Verify CardName on page header for VISA Card on Account Details page
    Then Verify Card Number format on page header for VISA Card on Account Details page

  @CreditCardDetails
  Scenario: Verify CardName and Card Number format on Card Image
    Given Verify CardName on Card Image for VISA Card on Account Details page
    Then Verify Card Number format on Card Image for VISA Card on Account Details page

  @CreditCardDetails
  Scenario: Verify Last Statement Accordion on Account Details page
    Given Verify if Last Statement Accordion is Expanded by Default
    Then Verify the Heading Title of Last Statement Accordion
    And Verify all of the Labels under Last Statement Accordion
    And Verify Date format under Last Statement Accordion

  @CreditCardDetails
  Scenario: Verify Balance Block and Quick Links Heading on Account Details page
    Given Verify Balance Block on Account Details page
    Then Verify Quick Links Heading exists on Account Details page

  @CreditCardDetails
  Scenario: Verify Interest Rate Accordion on Account Details page
    Given Verify if Interest Rate Accordion is Collapsed by Default
    Then Verify if Interest Rate Accordion is Expanded after Clicking on it
    And Verify all of the Labels under Interest Rate Accordion
    And Verify the Interest Rate format under Interest Rate Accordion

# ===Account Detail Page quick checks for Account Options tab====#
  @CreditCardServiceForms
  Scenario: Verify Manage Account Hub Page Account Options
    Given Navigate to Account Summary page
    Then User Click on Account Type Credit Card
      And User Click on Account Options Tab
      And Verify Account Options Tab Title

  @CreditCardServiceForms
  Scenario: Verify Change Your Credit Limit Component
    Given User is on Manage Account Hub Account Options Page
    Then Verify Change Credit Limit Title
      And Verify Change Credit Limit Description
      And Verify Raise Credit Limit Link Text
      And Verify Lower Credit Limit Link Text
      And User Click on Raise Credit Limit Link
      And Exit Takeover on Account Hub Page
      And User Click Decrease Credit Limit Link
      And Exit Modal on Account Hub Page

  @CreditCardServiceForms
  Scenario: Verify Auto Pay Credit Card Bill Component
    Given User is on Manage Account Hub Account Options Page
    Then Verify Auto Pay Credit Card Bill Title
      And Verify Auto Pay Credit Card Bill Description
      And Verify Auto Pay Credit Card Bill Link
      And Exit Takeover on Account Hub Page

  @CreditCardServiceForms
  Scenario: Verify Balance Transfer from Other FI or CC Component
    Given User is on Manage Account Hub Account Options Page
    Then Verify Balance Transfer from Other FI or CC Title
      And Verify Balance Transfer from Other FI or CC Description
      And Verify Balance Transfer from Other FI or CC Link
      And Exit Takeover on Account Hub Page

#===Account Detail Page quick checks for Manage Card tab====#
  @ManageCards
  Scenario: Verify Manage Account Hub Page Manage Card
    Given Navigate to Manage Card Tab
      And Wait for Manage Card Tab to load
    Then Verify MissingCard banner and text on Manage Card Tab
      And Verify StolenCard banner and text on Manage Card Tab
      And Verify Lock/Unlock Your Card Tile on Manage Card Tab
      And Verify Lost/Stolen Tile on Manage Card Tab
      And Verify Damaged Card Tile on Manage Card Tab

  Scenario: Lock your Card Modal from Manage Card - Exit
    Given Verify and Click on lock your Card on Manage Card Tab
    When Verify Lock your card Modal
      And Verify and Click on Exit on Lock your Card Modal
    Then Verify Lock your Card Tile on Manage Card Tab
      And Verify UnLocked Card Toggle on Manage Card

  Scenario: Verify user can open Transfer Activity tab
    Given Navigate to Account Summary page
    Then Click on Account Transfers Link
      And Wait for Account Transfers page to load
    Then Click on Transfer Activity tab

  Scenario: Verify Default View and Columns for Transfer History Table
    Given Wait for Transfer History page to load
    Then Verify Columns on Transfer History table

  Scenario: Verify Default View and Columns for Upcoming Transfer Table
    Given Click on Upcoming Transfers tab
    And Wait for Upcoming Transfers page to load
    Then Verify Columns on Upcoming Transfer table

#===Change password Form Verification ====#
  @OTP-Framework
  Scenario: Verify Change password Form
    Given Navigate to Account Summary page
    Then User Click on Profile header link
    And User go to Change Password Screen

  @OTP-Framework
  Scenario: Verify Inline error messages for empty fields on Change Password Screen
    Given Verify User is in Change Password Screen
    Then User do not enter new and current password and inline error messages for empty fields is displayed

  @OTP-Framework
  Scenario: Verify Inline error messages for Invalid characters on Change Password Screen
    Given Verify User is in Change Password Screen
    Then User Enter Invalid Characters in new password field display inline error message for Invalid characters

  @OTP-Framework
  Scenario: Verify Logic for Password Strong vs Weak on Change Password Screen
    Given Verify User is in Change Password Screen
    Then Verify logic for Password Strong Weak

  @OTP-Framework
  Scenario: Verify Mask vs Unmask Login for Change Password on Change Password Screen
    Given Verify User is in Change Password Screen
    Then User click on unmask password will be masked again after five seconds

#=================Notes======================
# 5510290013000020 Debit card needs to use to Verify DIT environment.
