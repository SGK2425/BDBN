@Web-Regression-GICRenewal
Feature: Verify GIC Renewal functionality, Appropriateness page

  @RIDG-239
  Scenario: Validate product appropriateness disclosure page
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When Click on the GIC Renewal Banner
    # Added only to test French flow (temporary)
    # And Navigate to French GIC pages Temporary Use Only
    Then Validate that the Appropriateness page is displayed
    And Validate that all the elements and content in Appropriateness page is displayed correctly

  @RIDG-240
  Scenario: Validate cancel Button functionality in  product appropriateness page
    Given Validate that the Appropriateness page is displayed
    When Click on the Cancel button in Appropriateness page
    # Added only to test French flow (temporary)
    # And Click on the Cancel button in Appropriateness page
    Then Wait For Account Summary Screen to Load

  @RIDG-241
  Scenario: Validate the continue functionality in product appropriateness page
    Given Wait For Account Summary Screen to Load
    And Click on the GIC Renewal Banner
    # Added only to test French flow (temporary)
    # And Navigate to French GIC pages Temporary Use Only
    And Validate that the Appropriateness page is displayed
    When Click on the Continue button in Appropriateness page
    Then Validate that the Step"1" of 3 of GIC Renewal flow is displayed

  @RIDG-502 @RIDG-503 @RIDG-504 @RIDG-505 @RIDG-506 @RIDG-507 @RIDG-508 @RIDG-543 @RIDG-392 @RIDG-178
  Scenario: Validate the Term Navigation Bar And GIC Rates Table in Step1 of GIC Renewal flow
    Given Validate that the Step"1" of 3 of GIC Renewal flow is displayed
    Then Select the GIC "Term Deposit Receipt" from the Maturing GICs Table
    Then Validate the Term Navigation Bar
    And Validate all fields in the Rates Table and validate the links
    And Select the GIC "Cashable RateRiser" from the Rates Table
    And Validate all the tables under each Term


  @RIDG-341 @RIDG-152 @RIDG-127 @RIDG-349 @RIDG-343
  Scenario: Validate Step1 page Header ,Note section,Maturing Investment section and Choose your Investment section
    Given Validate that the Step"1" of 3 of GIC Renewal flow is displayed
    When Validate Step1 Page header of GIC Renewal flow
    Then Validate the Note Section
    And Validate Step1 Maturing Investment Details Section
    And Validate Choose your Investment Section content

  @RIDG-200 @RIDG-201 @RIDG-586 @RIDG-587
  Scenario: Validate the content and radio buttons in Payout section when it appears
    Given Select the GIC "Cashable RateRiser" from the Rates Table
    And Validate the payout section text and the two radio buttons visibility
    And Validate that the Continue button is showing as disabled
    When Validate that User can select the Auto rollover radio button and the Continue button gets Enabled
    Then Validate that User can select Pay To Bank Acct radio button and Select an Account dropdown gets displayed
    And Select the "1" account from the Pay to Bank acct dropdown and validate that Continue button gets enabled

  @RIDG-623 @RIDG-897
  Scenario: Validate Step2 Renewal GIC flow
    Given Validate Clicking on Continue button Navigates to Step2 of Renewal GIC flow
    When Verify Step2 Maturing Investment details Section
    Then Verify Step2 Reinvestment details Section
    And verify step2 of Renewal GIC flow contains Back,Cancel and Renew GIC buttons
    And Click on BACK button in step2 Renewal GIC flow
    Then Validate that the Step"1" of 3 of GIC Renewal flow is displayed
    And Select the GIC "Cashable RateRiser" from the Rates Table
    When Validate that User can select the Auto rollover radio button and the Continue button gets Enabled
    Then Validate Clicking on Continue button Navigates to Step2 of Renewal GIC flow
    Then Verify Step2 Maturing Investment details Section
    Then Verify Step2 Reinvestment details Section




