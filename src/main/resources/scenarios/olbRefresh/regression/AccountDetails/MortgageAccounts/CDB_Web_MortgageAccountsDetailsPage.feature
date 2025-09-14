@Web-Regression-AccountDetails-MortgageAccounts @BDBN-1392 @BDBN-1393 @BDBN-1564 @BDBN-165 @BDBN-2240 @BDBN-2251 @BDBN-2821 @BDBN-3758 @BDBN-2177 @BDBN-2177
Feature: Web - Regression - Mortgage Accounts Details page

  @MADP001 @MADP0012 @ACCS0037
  Scenario: Login - Mortgage Account Balance Block
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load
    And User select Mortgage account
    And Verify Mortgage Account Name and Number in Header Section on Overview
    And Verify Mortgage Account Address format in Header Section on Overview
    And Verify all of the Labels under Balance Block Section of Mortgage Account
    And Verify Current Balance tooltip under Balance Block Section of Mortgage Account
    And Verify Amount format under Balance Block Section of Mortgage Account
    And Verify Interest Rate format under Balance Block Section of Mortgage Account
    And Verify Next Payment value under Balance Block Section of Mortgage Account

  @MADP002
  Scenario:Verify Your total mortgage payment accordion of Mortgage Account - Happy Path
    Given Verify Your total mortgage payment accordion of Mortgage Account

  @MADP004
  Scenario:Verify Your interest rate accordion of Mortgage Account - Happy Path
    Given Verify Your interest rate accordion of Mortgage Account

  @MADP005
  Scenario:Verify Additional info accordion of Mortgage Account - Happy Path
    Given Verify Additional info accordion of Mortgage Account

  @MADP001
  Scenario:Verify Footer text on Overview page of Mortgage Account - Happy Path
    Given Verify Footer text on Overview page of Mortgage Account

  @MADP0010
  Scenario:Verify Additional info accordion of Mortgage Account - Not Available
    Given Navigate to Account Summary page
    When User select Mortgage account when Updated Amortization Date is not available
    And Verify Additional info accordion of Mortgage Account when Updated Amortization Date is not available

  @MADP007
  Scenario:Verify Your total mortgage payment accordion of Mortgage Account - with Property Tax and Insurance Premium
    Given Navigate to Account Summary page
    Then User select Mortgage account with Property Tax and Insurance Premium
    And Verify Interest Rate format under Balance Block Section of Mortgage Account
    And Verify Next Payment value under Balance Block Section of Mortgage Account
    And Verify Your total mortgage payment accordion of Mortgage Account with property tax and insurance data

  @MADP0011
  Scenario:Verify Mortgage insurance accordion of Mortgage Account - With Joint Life Insurance and Disability Insurance
    Given Navigate to Account Summary page
    When User select Mortgage account with Joint Life Insurance
    And Verify Mortgage insurance accordion of Mortgage Account with Joint Life Insurance

  @MADP0013
  Scenario:Verify Payment tabs with Principal Prepayment and Skipped Payment
    Given User Click on Payments Tab on Mortgage Details page
    Then Verify All Labels and Values of Mortgage Payments section under Payments tab
    And Verify All Labels and Values of Skipped Payments section under Payments tab

  @MADP003
    Scenario:Verify Mortgage Account Details page - Mortgage State Exceptions (Non-Accrual)
      Given Navigate to Account Summary page
      When User select Mortgage account with Mortgage State - Non-Accrual
      Then Verify Detail page of Mortgage Account when No Details

  @MADP003
  Scenario:Verify Mortgage Account Details page - Mortgage State Exceptions (Life Insurance Claim Outstanding)
    Given Navigate to Account Summary page
    When User select Mortgage account with Mortgage State - Life Insurance Claim Outstanding
    Then Verify Detail page of Mortgage Account when No Details

  @MADP003
  Scenario:Verify Mortgage Account Details page - Mortgage State Exceptions (Foreclouser)
    Given Navigate to Account Summary page
    When User select Mortgage account with Mortgage State - Foreclouser
    Then Verify Detail page of Mortgage Account when No Details

  @MADP0012
  Scenario:Verify Your interest rate accordion of Mortgage Account - BMO Prime Rate
    Given Navigate to Account Summary page
    Then User select Mortgage account with BMO Prime Rate
    And Verify Interest Rate format under Balance Block Section of Mortgage Account
    And Verify Next Payment value under Balance Block Section of Mortgage Account
    And Verify Your interest rate accordion of Mortgage Account with BMO Prime Rate

  @MADP006
  Scenario:Verify Mortgage insurance accordion of Mortgage Account - Happy Path
    Given Navigate to Account Summary page
    When User select Mortgage account with BMO Prime Rate
    And Verify Mortgage insurance accordion of Mortgage Account

#=================Notes======================
# 5510290013015085 Debit card needs to use to Verify Mortgage Account Details page
