@Web-Regression-EMT-Register-SBNotSameLegalTradeName @BDBN-2159 @BDBN-16241

Feature: To verify the eTransfer Register page content when Legal Name is not same as Trade Name and error scenarios.

  @EMTREG-SB003
  Scenario: Verify the Register for Interac e-Transfer page when Legal name is not same as Trade name
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When Wait For Account Summary Screen to Load
    Then Click on Interac e-Transfers Link
    And Verify Register EMT Landing Page
    And Click on Register EMT Button
    And BOS - Sign In : Verify Credential and Authenticate
    And BOS - EMT : Get EMT Profile
    And Verify Small Business Interac Register form when Legal Name Not Same as Trade Name

  @EMTREG-SB004
  Scenario: Verify Top notification banner
    Given Click on Agree and Register Button on TakeOver
    Then Verify Top Notification Banner on SB Interac Register

 @EMTREG-SB005
  Scenario: Verify mandatory email Inline Error
    Given Click on Agree and Register Button on TakeOver
    Then Verify Mandatory email Address Inline Error for register EMT

  @EMTREG-SB006
  Scenario: Verify email format invalid Inline Error
    Given Enter Invalid format email Address on register EMT
    Then Verify Invalid format email Address Inline Error on register EMT

  @EMTREG-SB007
  Scenario: Verify email contains invalid character Inline Error
    Given Enter Invalid character email Address on register EMT
    Then Verify Invalid character email Address Inline Error on register EMT

 @EMTREG-SB008
  Scenario: Verify more than max length email Inline Error
    Given Enter more than max length email Address for register EMT
    Then Verify max length email Address Inline Error for register EMT