@Web-Regression-LinkAccountsToProfile @BDBN-2839 @BDBN-5828 @BDBN-5828
Feature: BDBN - Web Regression - Link Accounts

  @LATP0001
  Scenario: Login - Link Your Accounts To Profile - Initial view
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Bank Services Sub-header
      And User Click on Link Your Account Card
      And User Click on Link Accounts To Your Profile card
    Then Verify Link Accounts To Your Profile Page Header
      And Verify Link Accounts To Your Profile Page Body
      And Verify Link Accounts To Your Profile Page Body Extended

  @LATP0001
  Scenario: Login - Link Your Accounts To Profile - When Click Cancel and Not entered data into the form navigate back to Link account main page
    Given User Click On Cancel Button On Link Your Accounts To Profile Initial Page
    Then Verify User is in Link account main page

  @LATP0001
  Scenario: Login - Link Your Accounts To Profile - When Click Cancel and entered data into the form check Overlay Banner
    Given User Click on Link Accounts To Your Profile card
    When User Click On Continue Button On Link Your Accounts To Profile Initial Page
      And User Click On Cancel Button On Link Your Accounts To Profile Initial Page
    Then Verify Overlay Banner is present and validate functionality
      And Verify User is in Link account main page

  @LATP0001
  Scenario: Login - Link Your Accounts To Profile - Validate Inline Errors
    Given User Click on Link Accounts To Your Profile card
    Then Verify Link Accounts To Your Profile Page Header
      And User Validate Inline Errors in Link Accounts To Your Profile Initial Page

  @LATP0002
  Scenario: Login - Link Your Accounts To Profile - Enter Data and Validate Second Page
    Given User Click on Link Accounts To Your Profile card
      And User Enter Valid Data Link Your Accounts To Profile
    When User Click On Continue Button On Link Your Accounts To Profile Initial Page
    Then Verify Link Accounts To Your Profile Second Page Header
      And User Click On Edit Button On Link Your Accounts To Profile Second Page
      And Validate Data Entered before is still present
      And User Click On Continue Button On Link Your Accounts To Profile Initial Page
      And Verify Link Accounts To Your Profile Second Page Header
      And Verify Link Accounts To Your Profile Second Page Body
      And User Click On Cancel Button On Link Your Accounts To Profile Second Page
      And User validate Overlay Banner and stay On Link Your Accounts To Profile Second Page

  @LATP0003
  Scenario: Login - Link Your Accounts To Profile - Validate Confirmation Page
    Given User Click On Update Button On Link Your Accounts To Profile Second Page
    Then Verify Link Accounts To Your Profile Confirmation Page Header
      And Verify Link Accounts To Your Profile Confirmation Page Body
      And User Click On Okay Button On Link Your Accounts To Profile Confirmation Page
      And Verify User is in Link account main page