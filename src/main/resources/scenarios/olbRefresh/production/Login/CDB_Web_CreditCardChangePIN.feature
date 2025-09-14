@Web-Prod-ChangePIN
Feature: CDB-Web-Regression-Manage Cards-Change your PIN

    Scenario: Pre-Condition - Login with Card - Change your PIN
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

    Scenario: Verify Change Your PIN Tile and TakeOver - Invalid PIN check
      Given Verify and Click on Change your PIN Tile on Manage Card Tab
      When Verify Change your PIN TakeOver
      Then Invalid values check on Enter your new PIN
        And Enter a valid value on Enter your new PIN
        And Enter invalid values on Re-Enter your new PIN
        And Click on Close Button on Change your PIN TakeOver

    Scenario: Verify Change Your PIN Tile and TakeOver - Valid PIN Change
      Given Verify and Click on Change your PIN Tile on Manage Card Tab
      When Enter a valid value on Enter your new PIN
        And Enter a valid value on Re-Enter your new PIN
      Then Verify the PIN match container
        And Click on Change PIN Button
        And Verify Change your PIN Confirmation TakeOver
        And Click on 'Back to ManageCard' Button
        And Wait for Manage Card Tab to load
        And Verify MissingCard banner and text on Manage Card Tab
        And Verify StolenCard banner and text on Manage Card Tab
