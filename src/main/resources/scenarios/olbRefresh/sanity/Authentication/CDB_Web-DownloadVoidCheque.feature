@Web-Sanity-DownloadVoidCheque
Feature: Download Void Cheque

  @BDBN-7898 @BDBN-8128 @VC003 @CDB_SAN_DownloadVoidCheque_0001
  Scenario: Download Void cheque - Bank services - Happy path
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Bank Services
      And Verify Banking Services Page
    When User click on Download Void cheque from Banking Services
    Then Verify Void Cheque Page on Bank services
      And Select Account from Dropdown Void cheque Bank services
      And Click Download Void cheque button on Bank services
      And Verify void cheque is downloaded