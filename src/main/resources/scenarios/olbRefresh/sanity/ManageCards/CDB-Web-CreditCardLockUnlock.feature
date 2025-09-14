@Web-Sanity-LockUnlock @BDBN-266 @BDBN-269 @BDBN-276 @BDBN-278
Feature: CDB - Web - Sanity - Manage Cards - Lock Unlock

   @CDB_SAN_CC_LockUnlock_0001
   Scenario: Pre-Condition - Login with Card - Lock/Unlock
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on linked card to select on Account Summary Page
      And Wait For Account Details Screen to Load
      And Wait for Credit Card Overview screen to load

    @CDB_SAN_CC_LockUnlock_0003
  Scenario: Verify Manage Card Tab for Lock / Unlock
    Given Navigate to Manage Card Tab
    When Wait for Manage Card Tab to load
    Then Verify MissingCard banner and text on Manage Card Tab
      And Verify StolenCard banner and text on Manage Card Tab

    @CDB_SAN_CC_LockUnlock_0004
  Scenario: Lock your Credit Card
    Given Verify and Click on lock your Card on Manage Card Tab
    When Lock your card from Tab
    Then Verify Locked Card Banner
      And Verify UnLock your Card Tile on Manage Card Tab

    @CDB_SAN_CC_LockUnlock_0005
  Scenario: UnLock Credit Card from Manage Card Tab
    Given Verify and Click on Unlock your Card on Manage Card Tab
    When UnLock your card from Tab
    Then Verify UnLocked Card Banner
      And Verify Lock your Card Tile on Manage Card Tab


