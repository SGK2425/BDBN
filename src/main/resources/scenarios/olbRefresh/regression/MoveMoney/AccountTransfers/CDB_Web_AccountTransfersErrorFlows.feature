@Web-Regression-AccountTransfers-Errors @BDBN-2093 @BDBN-1875 @BDBN-2232
Feature: CDB - Web - Regression - Account Transfers -Errors

  Scenario: Pre-Condition - Login with Debit Card (Eligible Accounts)
    Given BOS - Sign In : Verify Credential and Authenticate
      And Get To/FROM Account List from BOS API
    When Launch app and Verify Home Screen
      And Login customer with card number
    Then Wait For Account Summary Screen to Load
      And Click on Account Transfers Link
      And Verify Account Transfers Landing Page for eligible accounts

  @AcctTrfErr0001
  Scenario: Account Transfer Negative Scenario - Check Mandatory From/To/Amount - Inline Error
    Given Verify TakeOver is not Open and reset the Data Object
    When Click Continue on Account Transfers Page
    Then Verify Mandatory From Drop Down Inline Error
      And Verify Mandatory To Drop Down Inline Error
      And Verify Mandatory Amount Inline Error

  @AcctTrfErr0003
  Scenario: Account Transfer Negative Scenario - Alphanumeric Amount - Inline Error
    Given Enter Alphanumeric Amount on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify To Invalid Amount Inline Error

  @AcctTrfErr0003
  Scenario: Account Transfer Negative Scenario - Max Amount Inline Error
    Given Verify TakeOver is not Open and reset the Data Object
    And Enter Max Amount on Account Transfers Page
    And Click Continue on Account Transfers Page
    Then Verify Max Amount InLine Error

  @AcctTrfErr0002
  Scenario: Account Transfer Negative Scenario - Same From/To -  Inline Error
    Given Verify TakeOver is not Open and reset the Data Object
    When  Select "0" index FROM Account on Account Transfers Page
      And Select Same FROM IN TO Account on Account Transfers Page
      And Click Continue on Account Transfers Page
    Then Verify Same To and FROM DropDown Inline Error

  @AcctTrfErr0003
  Scenario: Account Transfer Negative Scenario - More than Account Balance Amount Inline Error
    Given Select "1" index FROM Account on Account Transfers Page
      And Select "0" index TO Account on Account Transfers Page
      And Enter more than account Balance Amount on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify More than Account Balance Amount InLine Error

  @AcctTrfErr0003
  Scenario: Account Transfer Negative Scenario - Zero Amount Transfer Inline Error
    Given Enter Zero Amount on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify Zero Amount InLine Error

  @AcctTrfErr0016
  Scenario: Account Transfer Negative Scenario - Past Date on Transfer Date Error
    Given Verify TakeOver is not Open and reset the Data Object
      And Select "1" index FROM Account on Account Transfers Page
      And Select "2" index TO Account on Account Transfers Page
      And Enter Random transfer Amount on Account Transfers Page
      And Select frequency Once on Account Transfers Page
      And Clear Date field on Account Transfers Page
      And Enter past Date on Transfer Date on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify Transfer Date cannot be past Date Error

  @AcctTrfErr0017
  Scenario: Account Transfer Negative Scenario - Date greater than 30 yrs on Transfer Date Error
    Given Select frequency Once on Account Transfers Page
      And Clear Date field on Account Transfers Page
      And Enter Transfer Date on greater than 30 yrs on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify Transfer Date cannot be greater than 30 yrs Error
      And Clear Date field on Account Transfers Page
      And Enter today Date on Transfer Date on Account Transfers Page

  @AcctTrfErr0004
  Scenario: Account Transfer Negative Scenario - Mandatory Start Date Max/Min
    Given Verify TakeOver is not Open and reset the Data Object
      And Select frequency Once on Account Transfers Page
      #And Verify Date Max and Min Field Values
      And Clear Date field on Account Transfers Page
      And Verify Mandatory Date Inline Error
      And Enter Alphanumeric Transfer Date on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify Invalid Date Format Date Inline Error
      And Select frequency Every Week on Account Transfers Page
      And Clear Date field on Account Transfers Page
      And Click Continue on Account Transfers Page
      And Verify Mandatory First Transfer Date Inline Error

  @AcctTrfErr0018
  Scenario: Account Transfer Negative Scenario - Today's Date on first Transfer Date Error
    Given Select frequency Every Week on Account Transfers Page
      And Clear Date field on Account Transfers Page
      And Enter today Date on Transfer Date on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify First Transfer Date cannot be today or past Error

  @AcctTrfErr0019
  Scenario: Account Transfer Negative Scenario - Date greater than 30 yrs on first Transfer Date Error
    Given Select frequency Every Week on Account Transfers Page
      And Clear Date field on Account Transfers Page
      And Enter Transfer Date on greater than 30 yrs on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify Transfer Date cannot be greater than 30 yrs Error
      And Clear Date field on Account Transfers Page
      And Enter today Date on Transfer Date on Account Transfers Page

  @AcctTrfErr0005
  Scenario: Schedule Every Week transfer for future date with an NO/Invalid End Date - InLine Error
    Given Verify TakeOver is not Open and reset the Data Object
      And Select frequency Every Week on Account Transfers Page
      And Select "10" Days Future Date on Account Transfers Page
      And Select End Date Radio on when Transfer will end
    When Click Continue on Account Transfers Page
    Then Verify Mandatory End Date Inline Error
      And Select End Date Radio on when Transfer will end
      And Enter "5" Days End Transfer Date on Account Transfers Page
      And Click Continue on Account Transfers Page
      And Verify Invalid End Date Inline Error
      And Verify First Transfer Date cannot be after End Date Error
      And Clear END Date field on Account Transfers Page
      And Enter Alphanumeric End Transfer Date on Account Transfers Page
      And Click Continue on Account Transfers Page
      And Verify Invalid Date Format End Date Inline Error

  @AcctTrfErr0020
  Scenario: Account Transfer Negative Scenario - Date greater than 30 yrs on end Transfer Date Error
    Given Select frequency Every Week on Account Transfers Page
      And Clear END Date field on Account Transfers Page
      And Enter Transfer End Date on greater than 30 yrs on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify Transfer End Date cannot be greater than 30 yrs Error

  @AcctTrfErr0006
  Scenario: Schedule Every Six Months transfer for future date with Invalid Number of Transfers - Inline Error
    Given Verify TakeOver is not Open and reset the Data Object
      And Select frequency Every Six Months on Account Transfers Page
      And Select "5" Days Future Date on Account Transfers Page
      And Verify Heads UP txt on Account Transfer Page
      And Select Number of Transfers Radio when Transfer will end
    When Click Continue on Account Transfers Page
    Then Verify To Mandatory Number of Transfer Inline Error

  @AcctTrfErr0006
  Scenario: Schedule Every Six Months transfer for future date with 1 Number of Transfers - Inline Error
    Given Enter "1" transfer on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify To Invalid Number of Transfer Inline Error

  @AcctTrfErr0006
  Scenario: Schedule Every Six Months transfer for future date with 0 Number of Transfers - Inline Error
    Given Enter "0" transfer on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify To Invalid Number of Transfer Inline Error

  @AcctTrfErr0006
  Scenario: Schedule Every Six Months transfer for future date with Alphanumeric Number of Transfers - Inline Error
    Given Enter "AB" transfer on Account Transfers Page
    When Click Continue on Account Transfers Page
    Then Verify To Mandatory Number of Transfer Inline Error
      And Enter "E" transfer on Account Transfers Page
      And Click Continue on Account Transfers Page
      And Verify To Mandatory Number of Transfer Inline Error