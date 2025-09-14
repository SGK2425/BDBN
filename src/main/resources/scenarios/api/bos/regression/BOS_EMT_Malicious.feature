@BOS-EMT-Malicious
Feature: BOS API - EMT - Malicious Text

    Scenario: BOS API - EMT - Send EMT - Memo Malicious text
      Given CHS - EMT: Get and Save EMT Profile ID
      When BOS - EMT : Get EMT Profile
        And BOS - EMT : Add EMT Recipient Non OTP
      Then BOS - EMT : Check Send EMT Error with "memo" Malicious Text

    Scenario: BOS API - EMT - Send EMT - Sender Email Malicious text
      Then BOS - EMT : Check Send EMT Error with "senderEmail" Malicious Text

    Scenario: BOS API - EMT - Add EMT - Recipient Email Malicious text
      Then BOS - EMT : Check Add EMT Recipient Error with Malicious Text

    Scenario: BOS API - EMT - Update EMT - Recipient Email Malicious text
      Then BOS - EMT : Check Update EMT Recipient Error with Malicious Text

   Scenario: BOS API - EMT - Cancel EMT - Message Malicious text
      Given BOS - EMT : init Send EMT
        And BOS - EMT : init Tran Session
      When BOS - EMT : Send EMT and Set Payment ID
        And BOS - EMT : Get EMT Transaction History V03
      Then BOS - EMT : Check Cancel EMT Error with Malicious Text

    Scenario: BOS API - EMT - Receive EMT - Memo Malicious text
      Given BOS - EMT : init Send EMT
        And BOS - EMT : init Tran Session
        And BOS - EMT : Send EMT and Set Payment ID
        ## Switching the User to another User for receiving the Request
      When BOS - Sign In : Switch to Another EMT User
      Then BOS - EMT : Check Receive EMT Error with Malicious Text

    Scenario: BOS API - EMT - Delete Added Recipient - Cleanup
      Given BOS - Sign In : Switch to Original User
      When BOS - EMT : Get EMT Profile
        And CHS - EMT: Cancel all pending Money Transfers
      Then  BOS - EMT : Delete EMT Recipient
