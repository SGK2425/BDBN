@Web-Sanity-ChangePIN
Feature: CDB-Web-Sanity-Manage Cards-Change your PIN

    @CDB_SAN_CC_ChangePIN_0001
    Scenario: Pre-Condition - Login with Card - Change PIN
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - Entitlements - Bank Entitlements Success message
        And Launch app and Verify Home Screen
        And Login customer with card number
        And Wait For Account Summary Screen to Load
      When User Click on linked card to select on Account Summary Page
        And Wait For Account Details Screen to Load
        And Wait for Credit Card Overview screen to load
        And Navigate to Manage Card Tab
        And Wait for Manage Card Tab to load
      Then Verify MissingCard banner and text on Manage Card Tab
        And Verify StolenCard banner and text on Manage Card Tab

    @CDB_SAN_CC_ChangePIN_0002
    Scenario: Verify Change Your PIN Tile and TakeOver - Invalid PIN check
      Given Verify and Click on Change your PIN Tile on Manage Card Tab
      When Change Your Pin - Verify Change your PIN TakeOver
      Then Change Your Pin - Invalid values check on Enter your new PIN
        And Change Your Pin - Enter a valid value on Enter your new PIN
        And Change Your Pin - Enter invalid values on Re-Enter your new PIN
        And Change Your Pin - Click on Close Button on Change your PIN TakeOver

    @CDB_SAN_CC_ChangePIN_0003
    Scenario: Verify Change Your PIN Tile and TakeOver - Valid PIN Change
      Given Verify and Click on Change your PIN Tile on Manage Card Tab
      When Change Your Pin - Enter a valid value on Enter your new PIN
        And Change Your Pin - Enter a valid value on Re-Enter your new PIN
      Then Change Your Pin - Verify the PIN match container
        And Change Your Pin - Click on Change PIN Button
        And Change Your Pin - Verify Change your PIN Confirmation TakeOver
        And Change Your Pin - Click on 'Back to ManageCard' Button
        And Wait for Manage Card Tab to load
        And Verify MissingCard banner and text on Manage Card Tab
        And Verify StolenCard banner and text on Manage Card Tab