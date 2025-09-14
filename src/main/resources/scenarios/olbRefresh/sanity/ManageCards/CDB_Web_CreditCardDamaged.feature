@Web-Sanity-ReplaceDamagedCard
Feature: CDB - Web - Regression - Manage Cards - Damaged Card

    @CDB_SAN_CC_ReplaceDamagedCard_0001
    Scenario: Pre-Condition - Login with Card - Damaged Card
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Manage Card : Validate Eligibility for Linked Credit Card
        And Launch app and Verify Home Screen
        And Login customer with card number
        And Wait For Account Summary Screen to Load
      When User Click on linked card to select on Account Summary Page
        And Wait For Account Details Screen to Load
      Then Wait for Credit Card Overview screen to load

    @CDB_SAN_CC_ReplaceDamagedCard_0002
    Scenario: Verify Damage Card Tile and Modal - Exit
      Given Navigate to Manage Card Tab
        And Wait for Manage Card Tab to load
        And Verify Damaged Card Tile on Manage Card Tab
      When Verify and Click on Damaged Card Tile on Manage Card Tab
      Then Verify Damaged Card Modal
        And Click on Exit Damaged Card Modal
        And Verify Damaged Card Tile on Manage Card Tab