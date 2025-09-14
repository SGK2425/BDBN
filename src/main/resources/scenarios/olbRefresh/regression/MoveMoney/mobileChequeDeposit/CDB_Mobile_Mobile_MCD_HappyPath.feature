@Mob-Regression-MCD
Feature: MCD Entry point - Move Money dropdown & Bank Services tab

  @Web-Regression-MCD @MCD-0001
  Scenario: Navigate to Deposit Cheque from Move Money tab on the account summary page
    Given Launch app and Verify Home Screen
    When Login with Remember card without Nickname
      And Click on Move Money Link
    Then Verify Deposit a cheque link exists or not

  @MCD-0002
  Scenario: Enter Amount and select Account and enable don't show this screen button so that instructions page is not triggered again
    Given Click on Deposit a Cheque Link
      And Verify static text for Deposit a cheque screen
    When Enter Random transfer Amount on Deposit Cheque Page
      And Select choose and Account on Deposit Cheque Page
      And Select the front image button to upload the front end of cheque
      And Switch to Native Context
      And Click on Ok Button on native prompt
      And Verify Static Content on Photo Instructions Screen
      And Click on Don't show this screen button

  @MCD-0003
  Scenario: Upload front and back images of the cheque
    Given Upload the front image of the cheque
      And Switch to Web Context
    When Select the back image button to upload the back end of cheque
      And Switch to Native Context
    Then Upload the back image of the cheque
      And Switch to Web Context

  @MCD-0004
  Scenario: Verify Edit Flow on deposit a cheque screen
    Click on Continue button on deposit cheque screen
    When Click on Edit button on deposit cheque screen
    Then Verify static text for Deposit a cheque screen

  @MCD-0005
  Scenario: Verify Cancel - Stay flow on deposit a cheque screen
    Given Click on Cancel Button
    When Verify static text for Leave and Stay banner
    Then Click on Stay Button on Leave and Stay Banner
      And Verify static text for Deposit a cheque screen

  @MCD-0006
  Scenario: Verify Cancel - Leave flow on deposit a cheque screen
    Given Click on Cancel Button
    When Click on Leave Button on Leave and Stay Banner
    Then Wait For Account Summary Screen to Load

  @MCD-0007
  Scenario: Verify Cancel Capture Flow on Upload photo
    Given Click on Move Money Link
      And Click on Deposit a Cheque Link
      And Select the front image button to upload the front end of cheque
      And Switch to Native Context
    When Click on Cancel Capture Button on image upload screen
      And Switch to Web Context
    Then Verify static text for Deposit a cheque screen
      And Select the back image button to upload the back end of cheque
      And Switch to Native Context
      And Click on Cancel Capture Button on image upload screen
      And Switch to Web Context
      And Verify static text for Deposit a cheque screen

  @Web-Regression-MCD0001 @MCD-0008
  Scenario: Navigate to Deposit a Cheque from Bank Services tab on the account summary page
    Given Click on Bank Services Link
    And Verify Deposit a cheque link exists or not

  @MCD-0009
  Scenario: Enter Amount and Upload cheque via bank services - MCD screen
  Given Click on Deposit a Cheque Link
  When Enter Random transfer Amount on Deposit Cheque Page
    And Select choose and Account on Deposit Cheque Page
  Then Select the front image button to upload the front end of cheque
    And Switch to Native Context
    And Upload the front image of the cheque
    And Switch to Web Context
    And Select the back image button to upload the back end of cheque
    And Switch to Native Context
    And Upload the back image of the cheque
    And Switch to Web Context

  @MCD-0010
  Scenario: Verify Continue flow on deposit a cheque screen
    Given Click on Continue button on deposit cheque screen
    When Verify static text on submitting the cheque screen
    Then Click on Deposit a Cheque button on submit cheque screen
      And Verify the Error confirmation screen
