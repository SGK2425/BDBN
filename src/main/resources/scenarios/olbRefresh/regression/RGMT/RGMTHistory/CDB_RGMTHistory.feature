@Web-Regression-RGMT-History
Feature: CDB - Web -Regression- RGMT - TransferHistory

    @RGMT_TH_0001
    Scenario: Pre-Condition - Login with Debit Card - Transfer History
      Given BOS - Sign In : Verify Credential and Authenticate
       When Launch app and Verify Home Screen
        And Login customer with card number
       Then Wait For Account Summary Screen to Load
        And Click on RGMT Link
        And Wait for Global Money Transfer page to load
        And Click on Global transfer history Tab on RGMT

     @RGMT_TH_0002
     Scenario: Verify Sorting for Global transfer history Table on RGMT
      Given Verify Columns in Global transfer history Table on RGMT
       When Verify Default sorting for Global transfer history Table on RGMT
       Then Verify ascending sorting for Date on Global transfer history Table
        And Verify descending sorting for Date on Global transfer history Table
        And Verify ascending sorting for Contact on Global transfer history Table
        And Verify descending sorting for Contact on Global transfer history Table
        And Verify ascending sorting for Amount on Global transfer history Table
        And Verify descending sorting for Amount on Global transfer history Table
        And Verify ascending sorting for Status on Global transfer history Table
        And Verify descending sorting for Status on Global transfer history Table