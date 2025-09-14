@Web-Regression-AcctSummary-QuickLinks-Debit-SB  @BDBN-14688

  Feature: Verify and Check the Content of Quick Links on Account Summary page for SB-Debit Card Login

    @QLSB-001
    Scenario: Click and Check the Content of Account Summary Quick Links for SB Debit Card Login
      Given Launch app and Verify Home Screen
       And Login customer with card number
       And Wait For Account Summary Screen to Load
      When Verify Quick Links Heading exists on Account Summary
       And Click on Quick Links - Account Transfer
       And Verify the Content for Account Transfer Landing Page
      Then Navigate to Account Summary page
       And Click on Quick Links - Bill Payments
       And Verify the Content of Bill Payment Landing Page
       And Navigate to Account Summary page
       And Click on Quick Links - Interac e-Transfer
       And Verify the Content on Interac e-Transfer Landing Page
       And Navigate to Account Summary page