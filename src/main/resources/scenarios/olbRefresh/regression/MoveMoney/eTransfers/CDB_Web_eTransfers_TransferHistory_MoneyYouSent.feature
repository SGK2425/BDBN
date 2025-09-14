@Web-Regression-eTransfer-TransferHistory-MoneyYouSent @BDBN-1590

Feature: CDB - Web - Regression - eTransfers - eTransferHistory - MoneyYouSent

    Scenario: Pre-Condition - Login with E-Transfer Card - eTransferHistory
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed
        And Click on E Transfer HistoryTab on ETransfer

    @EMTHistory001
    Scenario: Verify Sorting for Money you sent Table
      Given Verify Columns in Money You Sent Table
      Then Verify Default sorting for Money You Sent table
        And Verify ascending sorting for Date on Money You Sent table
        And Verify descending sorting for Date on Money You Sent table
        And Verify ascending sorting for Contact on Money You Sent table
        And Verify descending sorting for Contact on Money You Sent table
        And Verify ascending sorting for Amount on Money You Sent table
        And Verify descending sorting for Amount on Money You Sent table
        And Verify ascending sorting for Status on Money You Sent table
        And Verify descending sorting for Status on Money You Sent table