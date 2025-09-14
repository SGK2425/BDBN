@Web-Regression-CRADirectDeposit
Feature: CRA Direct Deposit Registration

  @BDBN-5622 @CRA001
  Scenario: Initial View
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Account Type Bank Account
      And Account Details - User Click on Manage button for Credit Card
    When User click on CRA Direct Deposit Link
    Then Verify Enter details Header
     And Verify Enter details content

  @BDBN-5622 @CRA001
  Scenario: Click Cancel and verify
    When Click Cancel on Enter details
    Then Verify CRA Direct Deposit Link
    And User click on CRA Direct Deposit Link
    And Verify Enter details Header

  @BDBN-5622 @CRA002
  Scenario: Alternate path - Account dropdown
    When Select Choose Account from Dropdown
    When User enter valid SIN
    And User click Continue on Enter details
    Then Verify Error Message When No Account is selected
      And Choose an Account from Dropdown

  @BDBN-5622 @CRA002
  Scenario: Click Cancel and stay back - Enter Details
    When Click Cancel and Stay on Takeover
    Then Verify Enter details Header

  @BDBN-5622 @CRA002
  Scenario: Alternate path - Empty SIN
    When SIN Field is empty
      And User click Continue on Enter details
    Then Verify Error Message when No SIN is entered

  @BDBN-5622 @CRA002
  Scenario: Alternate path - Invalid SIN
    When User enter Invalid SIN
      And User click Continue on Enter details
    Then Verify Error Message for Invalid SIN

  @BDBN-5622 @CRA002
  Scenario: Alternate path - Numeric SIN starting with 0
    When User enter SIN Starts with zero
      And User click Continue on Enter details
    Then Verify Error Message for Invalid SIN

  @BDBN-5622 @CRA002
  Scenario: Alternate path - Incorrect SIN Format
    When User enter Incorrect SIN
      And User click Continue on Enter details
    Then Verify Error Message for Incorrect SIN

  @BDBN-5622 @CRA001
  Scenario: Stay on Enter details page
    When Click Cancel and Stay on Takeover
    Then Verify Enter details Header

  @BDBN-5622 @CRA001
  Scenario: Leave Enter details page
    When Click Cancel and Leave Takeover
    Then Verify CRA Direct Deposit Link
    And User click on CRA Direct Deposit Link
    And Verify Enter details Header

  @BDBN-5622 @CRA003
  Scenario: Show and Hide SIN field
    When User enter valid SIN
      And UnMask the SIN Number value and verify
    Then Mask the SIN Number value and verify

  @BDBN-5622 @CRA001
  Scenario: SIN Field Validations
    When Enter alphanumeric chars in SIN field and verify
    Then Enter SIN greater than 9 chars and verify
      And User enter valid SIN
       And Verify HeadsUp Content for SIN Field
      And User click Continue on Enter details
      And Verify User is on CRA Review page

  @BDBN-5622 @CRA003
  Scenario: Review Page - Edit page
    When User click Edit on Review
    Then Verify Enter details Header
      And User click Continue on Enter details

  @BDBN-7982 @CRA004
  Scenario: Review Page - Copy check
    When UnMask the SIN Number value on Review and verify
      And Mask the SIN Number value on Review and verify
    Then Verify Content on Review page
      And Verify Account Number on Review page
      And Verify Terms and Condition Link on CRA Review

  @BDBN-7982 @CRA007
  Scenario: Review Page - Terms and Conditions
    When Click Terms and Condition Link on CRA Review
    Then Verify Navigation to Terms and Condition Tab CRA
      And Verify Content on Terms and Condition Tab CRA
      And Verify Navigation to InfoSource and Closed
      And Verify Terms and Conditions is closed

  @BDBN-7982 @CRA004
  Scenario: Stay on Review page
    When Click Cancel and Stay on Takeover
    Then Verify User is on CRA Review page

  @BDBN-7982 @CRA001
  Scenario: Leave Enter details page
    When Click Cancel and Leave Takeover
    Then Verify CRA Direct Deposit Link

  @BDBN-7982 @BDBN-5622 @CRA004
  Scenario: Happy path
    When User click on CRA Direct Deposit Link
      And Verify Enter details Header
      And User enter valid SIN
    And User click Continue on Enter details
    Then Verify User is on CRA Review page

  @BDBN-8009 @CRA005
  Scenario: Confirmation Page
   When User click Continue on Enter details
    Then Verify User is on CRA Confirmation page
      And Verify CRA Confirmation Content
      And User click Continue on Enter details
      And Verify CRA Direct Deposit Link

  @BDBN-9345 @CRA006
  Scenario: CRA via Banking services (Happy path)
    And Navigate to Account Summary page
      And Wait For Account Summary Screen to Load
      And User click on Bank Services
      And Verify Banking Services Page
    When User click on CRA Direct Deposit from Banking Services
    Then Verify Enter details Header
     And Verify Enter details content
      And Select an Account from Dropdown for CRA Deposit
      And User enter valid SIN
       And Verify HeadsUp Content for SIN Field
      And User click Continue on Enter details
      And Verify User is on CRA Review page
      And Verify Terms and Condition Link on CRA Review
      And User click Continue on Enter details
      And Verify User is on CRA Confirmation page
      And Verify CRA Confirmation Content
      And User click Continue on Enter details
      And Verify Banking Services Page