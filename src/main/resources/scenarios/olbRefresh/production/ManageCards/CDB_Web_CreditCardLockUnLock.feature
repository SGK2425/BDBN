@Web-Prod-LockUnlock
Feature: CDB - Web - Prod - Manage Cards - Lock Unlock

    Scenario: Pre-Condition - Login with card - Lock/UnLock
      Given Launch app and Verify Home Screen
        And Login customer with card number
        And Wait For Account Summary Screen to Load
        And User Click on linked card to select on Account Summary Page
        And Wait For Account Details Screen to Load
        And Wait for Credit Card Overview screen to load

    Scenario: Verify Manage Card Tab for Lock / Unlock
      Given Navigate to Manage Card Tab
      When Wait for Manage Card Tab to load
      Then Verify MissingCard banner and text on Manage Card Tab
        And Verify StolenCard banner and text on Manage Card Tab

    Scenario: Lock your Credit Card
      Given Verify and Click on lock your Card on Manage Card Tab
      When Lock your card from Tab
      Then Verify Locked Card Banner
        And Verify UnLock your Card Tile on Manage Card Tab

    Scenario: UnLock Credit Card from Manage Card Tab
      Given Verify and Click on Unlock your Card on Manage Card Tab
      When UnLock your card from Tab
      Then Verify UnLocked Card Banner
      And Verify Lock your Card Tile on Manage Card Tab

    Scenario: Verify Manage Card Hub Tab - Active Card
      When Navigate to Manage Card Tab
        And Wait for Manage Card Tab to load
      Then Verify Lost/Stolen Tile on Manage Card Tab
        And Verify Damaged Card Tile on Manage Card Tab