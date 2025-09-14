@Web-Sanity-ManageCardHub-ActiveCard @BDBN-271 @BDBN-423 @BDBN-418
Feature: CDB - Web - Regression - Manage Cards - Hub

    @CDB_SAN_CC_ManageCardHub_ActiveCard_0001
    Scenario: Pre-Condition - Login with Card (Already Activated)
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Entitlements - Bank Entitlements Success message
        And BOS - Manage Card : Validate Eligibility for Linked Credit Card
        And Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
      Then User Click on linked card to select on Account Summary Page
        And Wait For Account Details Screen to Load
        And Wait for Credit Card Overview screen to load

    @CDB_SAN_CC_ManageCardHub_ActiveCard_0002
    Scenario: Verify Manage Card Hub Tab - Active Card
      When Navigate to Manage Card Tab
        And Wait for Manage Card Tab to load
      Then Verify MissingCard banner and text on Manage Card Tab
        And Verify StolenCard banner and text on Manage Card Tab
        And Verify Lock/Unlock Your Card Tile on Manage Card Tab
        And Verify Change Your PIN Tile on Manage Card Tab
        And Verify Lost/Stolen Tile on Manage Card Tab
        And Verify Damaged Card Tile on Manage Card Tab

    @CDB_SAN_CC_ManageCardHub_ActiveCard_0003
    Scenario: Verify Manage Card Hub Tab - Navigated from Quick Link
      Given Navigate to Overview Tab
        And Wait for Credit Card Overview screen to load
      When Verify and Click on Replace Lost/Stolen/Damaged Card quick link on Overview
        And Wait for Manage Card Tab to load
      Then Verify MissingCard banner and text on Manage Card Tab
        And Verify StolenCard banner and text on Manage Card Tab
        And Verify Lock/Unlock Your Card Tile on Manage Card Tab
        And Verify Change Your PIN Tile on Manage Card Tab
        And Verify Lost/Stolen Tile on Manage Card Tab
        And Verify Damaged Card Tile on Manage Card Tab
