@Mob-Regression-MCD-ErrorHandling
Feature: Mobile Cheque Deposit Error Handling Scenarios

  @MCDEr-0001
  Scenario: Verify Full page Error Scenarios on deposit cheque screen
    Given Launch app and Verify Home Screen
    When Login with Remember card without Nickname
      And Click on Move Money Link
      And Click on Deposit a Cheque Link
      And Click on Continue button on deposit cheque screen
    Then Verify full page banner and inline errors on deposit cheque screen

  @MCDEr-0002
    Scenario: Verify Error Scenarios when Amount field is left blank or zero or non-zero
    Given Enter Zero transfer Amount on Deposit Cheque Page
    When Enter Random transfer Amount on Deposit Cheque Page
      And Click on Continue button on deposit cheque screen
    Then Verify static text for banner error and inline error when Amount is entered

  @MCDEr-0003
  Scenario: Verify Error Scenarios when Account is selected
    Given Select choose and Account on Deposit Cheque Page
    When Click on Continue button on deposit cheque screen
    Then Verify static text for banner error and inline error when Account is selected

  @MCDEr-0004
  Scenario: Verify Error Scenarios when front image of cheque is uploaded
    Given Select the front image button to upload the front end of cheque
      And Switch to Native Context
      And Click on Ok Button on native prompt
      And Click on Don't show this screen button
      And Upload the front image of the cheque
      And Switch to Web Context
    When Click on Continue button on deposit cheque screen
    Then Verify static text for banner error and inline error when Image is uploaded

  @MCDEr-0005
  Scenario: Verify no errors when back image of cheque is uploaded and navigate to submit screen
    Given Select the back image button to upload the back end of cheque
    When Switch to Native Context
      And Upload the back image of the cheque
      And Switch to Web Context
      And Click on Continue button on deposit cheque screen
    Then Verify static text on submitting the cheque screen

  @MCDEr-0007
  Scenario: Verify banner and inline errors when front image uploaded in the back field and back image uploaded in the front field
    Given Click on Edit button on deposit cheque screen
    When Click on Retake front photo button
      And Switch to Native Context
      And Upload the back image of the cheque
      And Switch to Web Context
      And Click on Retake back photo button
      And Switch to Native Context
      And Upload the front image of the cheque
      And Switch to Web Context
    Then Click on Continue button on deposit cheque screen
      And Click on Deposit a Cheque button on submit cheque screen
      And Verify inline and banner errors on the cheque deposit screen

  @MCDEr-0008
  Scenario: Verify banner and inline errors when front image is uploaded at both the places
    Given Select the front image button to upload the front end of cheque
      And Switch to Native Context
    When Upload the front image of the cheque
      And Switch to Web Context
      And Select the back image button to upload the back end of cheque
      And Switch to Native Context
      And Upload the front image of the cheque
      And Switch to Web Context
      And Click on Continue button on deposit cheque screen
      And Click on Deposit a Cheque button on submit cheque screen
    Then Verify inline and banner errors on the cheque deposit screen

  @MCDEr-0008
  Scenario: Verify banner and inline errors when back image is uploaded at both the places
    Given Select the front image button to upload the front end of cheque
      And Switch to Native Context
    When Upload the back image of the cheque
      And Switch to Web Context
    And Select the back image button to upload the back end of cheque
      And Switch to Native Context
    And Upload the back image of the cheque
    And Switch to Web Context
    And Click on Continue button on deposit cheque screen
    And Click on Deposit a Cheque button on submit cheque screen
    Then Verify inline and banner errors on the cheque deposit screen

  @MCDEr-0006
    Scenario: Verify full page error when camera access is blocked
      Given Launch app and Verify Home Screen
      When Login with Remember card without Nickname
        And Click on Bank Services Link
        And Click on Deposit a Cheque Link
        And Select the front image button to upload the front end of cheque
        And Switch to Native Context
        And Click on Dont Allow Button for Biometrics native prompt
    Then Verify full page banner error for camera access