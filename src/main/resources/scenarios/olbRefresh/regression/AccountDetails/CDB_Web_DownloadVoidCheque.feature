@Web-Regression-DownloadVoidCheque
Feature: Download Void Cheque

  @BDBN-7898 @BDBN-8128 @VC002
  Scenario: Download Void cheque - Bank services - Alternate path
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Bank Services
      And Verify Banking Services Page
    When User click on Download Void cheque from Banking Services
    Then Verify Void Cheque Page on Bank services
      And Click Download Void cheque button on Bank services
      And Verify Inline Error for Account selection Void cheque
      And Verify Back to Bank Services link Void cheque
      And Click Back to Bank services Link Void cheque
      And Verify Banking Services Page

  @BDBN-7898 @BDBN-8128 @VC003
  Scenario: Download Void cheque - Bank services - Happy path
    When User click on Download Void cheque from Banking Services
      And Select Account from Dropdown Void cheque Bank services
      And Click Download Void cheque button on Bank services
    Then Verify void cheque is downloaded

  @BDBN-8128 @VC001
  Scenario: Download Void cheque - Account Details - Happy path
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Account Type Bank Account
    And Account Details - User Click on Manage button for Credit Card
    When User Click on Download void cheque
    Then Verify void cheque is downloaded
    And Verify Content from Void cheque pdf file
