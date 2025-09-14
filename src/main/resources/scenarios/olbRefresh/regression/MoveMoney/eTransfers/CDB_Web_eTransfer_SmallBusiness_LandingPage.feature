@Web-Regression-eTransfer-LandingPageSB @BDBN-10418

  Feature: CDB - Web - Regression - eTransfer - Landing Page for Small Business Debit Card

    Scenario: Pre-Condition - Login with E-Transfer Card - Landing Page
      Given BOS - Sign In : Verify Credential and Authenticate
      And BOS - EMT : Get EMT Profile
      And BOS - EMT : Get EMT Transaction History V03
      And BOS - EMT : Get EMT Recipient List V02
      And Get Registered EMT Email Address
      And Launch app and Verify Home Screen
      And Login customer with card number
      When Wait For Account Summary Screen to Load
      And Click on Interac e-Transfers Link
      And Wait for Interac eTransfer landing page is displayed

    @EMTSB-001
    Scenario: Verify EMT Landing Page for Small Business - Profile information tile and Click on Edit CTA
      Given Verify E-Transfer Profile Information Tile details for SB Debit Card
       When Click on EDIT EMT Email Address

    @EMTSB-002
    Scenario: Verify Content of Edit Email Address Modal and Update the details on Profile Information Tile
      Given Verify Contents of Edit Email Address modal for SB Debit Card
        And Clear Email Address on EDIT EMT Email Address
        And Verify Mandatory Email Address Inline Error
       When Enter Random Email Address
        And Click on Update EMAIL Address Button