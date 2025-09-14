@Web-Regression-eTransfer-TransferHistory-MoneyYouReceived @BDBN-1748
Feature: CDB - Web - Regression - eTransfers - eTransferHistory - Money You Received

    Scenario: Pre-Condition - Login with E-Transfer Card - eTransferHistory
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
        And Click on Interac e-Transfers Link
        And Wait for Interac eTransfer landing page is displayed
        And Click on E Transfer HistoryTab on ETransfer
        And Click on Money You Received Tab

    @EMTHistory003
    Scenario: Verify Sorting for Money you Received Table
      Given Verify Columns in Money You Received Table
      Then Verify Default sorting for Money You Received table
        And Verify ascending sorting for Date on Money You Received table
        And Verify descending sorting for Date on Money You Received table
        And Verify ascending sorting for Contact on Money You Received table
        And Verify descending sorting for Contact on Money You Received table
        And Verify ascending sorting for Amount on Money You Received table
        And Verify descending sorting for Amount on Money You Received table