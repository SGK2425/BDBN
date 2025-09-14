@Web-Regression-eTransfer-TransferHistory-MoneyYouRequested @BDBN-1747

Feature: CDB - Web - Regression - eTransfers - eTransferHistory - Money You Requested

    Scenario: Pre-Condition - Login with E-Transfer Card - eTransferHistory
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed
        And Click on E Transfer HistoryTab on ETransfer
        And Click on Money You Requested Tab

    @EMTHistory002
    Scenario: Verify Sorting for Money you Requested Table
      Given Verify Columns in Money You Requested Table
      Then Verify Default sorting for Money You Requested table
        And Verify ascending sorting for Date on Money You Requested table
        And Verify descending sorting for Date on Money You Requested table
        And Verify ascending sorting for Contact on Money You Requested table
        And Verify descending sorting for Contact on Money You Requested table
        And Verify ascending sorting for Amount on Money You Requested table
        And Verify descending sorting for Amount on Money You Requested table
        And Verify ascending sorting for Status on Money You Requested table
        And Verify descending sorting for Status on Money You Requested table