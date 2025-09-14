@Web-Regression-LockUnlock @BDBN-266 @BDBN-269 @BDBN-276 @BDBN-278 @BDBN-11687 @BDBN-8717 @BDBN-11191
Feature: CDB - Web - Regression - Manage Cards - Lock Unlock

    Scenario: Pre-Condition - Login with card - Lock/UnLock
      Given Launch app and Verify Home Screen
        And BOS - Sign In : Verify Credential and Authenticate
        And Get the list of existing payees for the customer from BOS API
        And BOS - Check and Add "8" Payees
        And BOS - Bill Payment : Init Pay Bill
      When Login customer with card number
        And Wait For Account Summary Screen to Load
        And User Click on linked card to select on Account Summary Page
        And Wait For Account Details Screen to Load
        And Wait for Credit Card Overview screen to load

    Scenario: Verify Manage Card Tab for Lock / Unlock
      Given Navigate to Manage Card Tab
      When Wait for Manage Card Tab to load
      Then Verify MissingCard banner and text on Manage Card Tab
        And Verify StolenCard banner and text on Manage Card Tab
      Then Verify Lock your Card Tile on Manage Card Tab

  @LOCK0003
  Scenario: Lock your Credit Card
    Given Verify and Click on lock your Card on Manage Card Tab
    When Lock your card from Tab
    Then Verify Locked Card Banner
    And Verify UnLock your Card Tile on Manage Card Tab

  @LOCK0009
  Scenario: Account Transfer from Locked Credit Card - Error Expected
    Given Click on Account Transfers Link
    And Verify Account Transfers Landing Page for eligible accounts
    And Get To/FROM Account List from BOS API
    And Verify TakeOver is not Open and reset the Data Object
    And Select CAD Linked Credit Card in FROM Account on Account Transfers Page
    And Select "0" index TO Account on Account Transfers Page
    When Enter Random transfer Amount on Account Transfers Page
    And Select frequency Once on Account Transfers Page
    And Select Today's Date on Account Transfers Page
    When Click Continue on Account Transfers Page
    And Verify Step 2 on Account Transfers Page
    Then Click On Confirm Transfer Button
    And Verify Error Page and P57 Error Code on Account Transfers Step-3
    And Click on 'Back to Account Transfers' Button

  Scenario: Navigate to Overview Page
    Given Verify TakeOver is not Open and reset the Data Object
    And Navigate to Account Summary page
    And Wait For Account Summary Screen to Load
    And User Click on linked card to select on Account Summary Page
    And Wait For Account Details Screen to Load
    And Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    And Wait for Manage Card Tab to load
    And Manage Card - Navigate back to Overview Tab from Manage Card screen

  @LOCK0011
  Scenario: Bill Payment from Locked Credit Card (From Overview) - Error Expected
    Given Click on Bill Payments Link
    And Verify Bill Payment TakeOver is not Open and reset the Data Object
    And Select "0" index Payee on Bill payment
    And Verify Bill Payment Step 1 TakeOver
    And Select CAD Linked Credit Card in From Account on Bill Payment
    And Enter Default Amount on Bill Payment
    And Select frequency Once on Bill Payment
    And Select Today's Date on Bill Payment
    When Click On Bill Payment Primary Button
    And Verify Step 2 on Bill Payment
    And Click On Bill Payment Primary Button
    Then Verify Error Page and P57 Error Code on Bill Payment Step-3
    And Click on 'Back to Bill Payments' Button

  Scenario: Navigate to Manage Card
    Given Verify Bill Payment TakeOver is not Open and reset the Data Object
    And Navigate to Account Summary page
    And Wait For Account Summary Screen to Load
    When User Click on linked card to select on Account Summary Page
    And Wait For Account Details Screen to Load
    Then Wait for Credit Card Overview screen to load
    And Navigate to Manage Card Tab
    And Wait for Manage Card Tab to load

  @LOCK0006
  Scenario: UnLock your Card Modal from Manage Card - Exit
    Given Verify and Click on Unlock your Card on Manage Card Tab
    When Verify and Click on Exit on UnLock your Card Modal
    Then Verify UnLock your Card Tile on Manage Card Tab

  @LOCK0006
  Scenario: UnLock your Card Modal from Manage Card No Security Code - Inline Error
    Given Verify and Click on Unlock your Card on Manage Card Tab
    When Click on UnLock Button on UnLock your Card Modal
    Then Verify Inline Error Message on UnLock Card Modal
    And Verify and Click on Exit on UnLock your Card Modal
    And Verify UnLock your Card Tile on Manage Card Tab
#        And Verify Locked Card Toggle on Manage Card

  @LOCK0006
  Scenario: UnLock your Card Modal from Manage Card 2 Number Security Code - Inline Error
    Given Verify and Click on Unlock your Card on Manage Card Tab
    When Enter 2 Digit Invalid Security Code
    And Click on UnLock Button on UnLock your Card Modal
    Then Verify Inline Error Message on UnLock Card Modal
    And Verify and Click on Exit on UnLock your Card Modal
    And Verify UnLock your Card Tile on Manage Card Tab
#        And Verify Locked Card Toggle on Manage Card

  @LOCK0006
  Scenario: UnLock your Card Modal from Manage Card Invalid Security Code - Error Banner
    Given Verify and Click on Unlock your Card on Manage Card Tab
    When Enter Invalid Security Code
    And Click on UnLock Button on UnLock your Card Modal
    Then Verify Unable to Unlock Card Banner
    And Verify and Click on Exit on UnLock your Card Modal
    And Verify UnLock your Card Tile on Manage Card Tab

  @LOCK0005
  Scenario: UnLock Credit Card from Manage Card Tab
    Given Verify and Click on Unlock your Card on Manage Card Tab
    When UnLock your card from Tab
    Then Verify UnLocked Card Banner
    And Verify Lock your Card Tile on Manage Card Tab

    @LOCK0004
    Scenario: Lock your Card Modal from Manage Card - Exit
      Given Verify and Click on lock your Card on Manage Card Tab
      When Verify Lock your card Modal
        And Verify and Click on Exit on Lock your Card Modal
      Then Verify Lock your Card Tile on Manage Card Tab

    @LOCK0003
    Scenario: Lock your Credit Card
      Given Verify and Click on lock your Card on Manage Card Tab
      When Lock your card from Tab
      Then Verify Locked Card Banner
        And Verify UnLock your Card Tile on Manage Card Tab

  @LOCK0005
  Scenario: UnLock Credit Card from Manage Card Tab
    Given Verify and Click on Unlock your Card on Manage Card Tab
    When UnLock your card from Tab
    Then Verify UnLocked Card Banner
      And Verify Lock your Card Tile on Manage Card Tab
      And Manage Card - Navigate back to Overview Tab from Manage Card screen

  @LOCK0010
    Scenario: Account Transfer from UnLocked Credit Card - Success Expected
      Given Click on Account Transfers Link
        And Verify Account Transfers Landing Page for eligible accounts
        And Get To/FROM Account List from BOS API
        And Verify TakeOver is not Open and reset the Data Object
        And Select CAD Linked Credit Card in FROM Account on Account Transfers Page
        And Select "0" index TO Account on Account Transfers Page
        And Enter Random transfer Amount on Account Transfers Page
        And Select frequency Once on Account Transfers Page
        And Select Today's Date on Account Transfers Page
      When Click Continue on Account Transfers Page
        And Verify Step 2 on Account Transfers Page
        And Click On Confirm Transfer Button
      Then Verify today's account transfer Step 3 on Account Transfers Page
        And Click On All Done Button

    @LOCK0012
    Scenario: Bill Payment from UnLocked Credit Card (From Overview) - Success Expected
      Given Click on Bill Payments Link
        And Verify Bill Payment TakeOver is not Open and reset the Data Object
        And Select "0" index Payee on Bill payment
        And Verify Bill Payment Step 1 TakeOver
        And Select CAD Linked Credit Card in From Account on Bill Payment
        And Enter Default Amount on Bill Payment
        And Select frequency Once on Bill Payment
        And Select Today's Date on Bill Payment
      When Click On Bill Payment Primary Button
        And Verify Step 2 on Bill Payment
        And Click On Bill Payment Primary Button
      Then Verify SameDay Payment Step 3 on Bill Payment
        And Click on 'All Done' Button on Bill Payment Step-3 Page

    Scenario: Clean-up Bill payment
      Then Cancel Existing Bill Payments from BOS in case UI unsuccessful