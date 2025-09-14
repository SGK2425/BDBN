@Web-Regression-EMT-Register-SBNoTradeName @BDBN-2159 @BDBN-16241

Feature: To verify the eTransfer Register page content when the data has Only Legal Name

  @EMTREG-SB002
  Scenario: Verify the Register for Interac e-Transfer page when No Trade Name on profile
    Given Launch app and Verify Home Screen
    And Login customer with card number
    When Wait For Account Summary Screen to Load
    Then Click on Interac e-Transfers Link
    And Verify Register EMT Landing Page
    And Click on Register EMT Button
    And BOS - Sign In : Verify Credential and Authenticate
    And BOS - EMT : Get EMT Profile
    And Verify Small Business Interac Register form when No Trade Name