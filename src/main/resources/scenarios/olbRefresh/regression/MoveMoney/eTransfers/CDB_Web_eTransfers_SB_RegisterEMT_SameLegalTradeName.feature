@Web-Regression-EMT-Register-SBSameLegalTradeName @BDBN-2159 @BDBN-16241

Feature: To verify the eTransfer Register page content when Legal Name is same as Trade Name

    @EMTREG-SB001
    Scenario: Verify the Register for Interac e-Transfer page when Legal name is same as Trade name
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
      Then Click on Interac e-Transfers Link
        And Verify Register EMT Landing Page
        And Click on Register EMT Button
        And BOS - Sign In : Verify Credential and Authenticate
        And BOS - EMT : Get EMT Profile
        And Verify Small Business Interac Register form when Legal Name Same as Trade Name