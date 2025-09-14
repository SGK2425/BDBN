@Web-Prod-CRADirectDeposit
Feature: CRA Direct Deposit Registration

  Scenario: Initial View
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Account Type Bank Account
    And Account Details - User Click on Manage button for Credit Card
    When User click on CRA Direct Deposit Link
    Then Verify Enter details Header
      And Verify Enter details content

  Scenario: Click Cancel and verify
    When Click Cancel on Enter details
    Then Verify CRA Direct Deposit Link
    And User click on CRA Direct Deposit Link
    And Verify Enter details Header

  Scenario: Alternate path - Account dropdown
    When Select Choose Account from Dropdown
    When User enter valid SIN
    And User click Continue on Enter details
    Then Verify Error Message When No Account is selected
      And Choose an Account from Dropdown

  Scenario: Alternate path - Empty SIN
    When SIN Field is empty
      And User click Continue on Enter details
    Then Verify Error Message when No SIN is entered

  Scenario: Alternate path - Invalid SIN
    When User enter Invalid SIN
      And User click Continue on Enter details
    Then Verify Error Message for Invalid SIN

  Scenario: Alternate path - Numeric SIN starting with 0
    When User enter SIN Starts with zero
      And User click Continue on Enter details
    Then Verify Error Message for Invalid SIN

  Scenario: Alternate path - Incorrect SIN Format
    When User enter Incorrect SIN
      And User click Continue on Enter details
    Then Verify Error Message for Incorrect SIN

  Scenario: Show and Hide SIN field
    When User enter valid SIN
     And Verify HeadsUp Content for SIN Field
      And UnMask the SIN Number value and verify
    Then Mask the SIN Number value and verify

  Scenario: SIN Field Validations
    When Enter alphanumeric chars in SIN field and verify
    Then Enter SIN greater than 9 chars and verify