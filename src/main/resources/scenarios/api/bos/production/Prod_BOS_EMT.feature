@Prod-BOS-EMT
Feature: BOS API - EMT

    #getEMTProfile
    Scenario: BOS API - EMT - getEMTProfile
      Given BOS - Sign In : Verify Credential and Authenticate
      Then BOS - EMT : Get EMT Profile

    #getEMTAutoDepositRegistrationList
    Scenario: BOS API - EMT - Get EMT Auto Deposit Registration List
      Then BOS - EMT : Get EMT Auto Deposit Registration List

    #addEMTAutoDepositRegistration
    Scenario: BOS API - EMT - Add EMT Auto Deposit Registration
      Then BOS - EMT : Add EMT Auto Deposit Registration

    #updateEMTAutoDepositRegistration
    Scenario: BOS API - EMT - Update EMT Auto Deposit Registration
      Then BOS - EMT : Update EMT Auto Deposit Registration

    #deleteEMTAutoDepositRegistration
    Scenario: BOS API - EMT - Delete EMT Auto Deposit Registration
      Then BOS - EMT : Delete EMT Auto Deposit Registration

    #getEMTRecipientListV02
    Scenario: BOS API - EMT - Get EMT Recipient List V02
      Then  BOS - EMT : Get EMT Recipient List V02

    #addEMTRecipientNonOTP
    Scenario: BOS API - EMT - Add EMT Recipient Non OTP
      Given BOS - EMT : Add EMT Recipient Non OTP - Unknown Error
      Then  BOS - EMT : Add EMT Recipient Non OTP

    #updateEMTRecipientNonOTP
    Scenario: BOS API - EMT - Update EMT Recipient Non OTP
      Given BOS - EMT : Update EMT Recipient Non OTP - Unknown Error
      Then BOS - EMT : Update EMT Recipient Non OTP

    #initSendEMT
    Scenario: BOS API - EMT - init Send EMT
      Then  BOS - EMT : init Send EMT

    #getEMTRecipient
    Scenario: BOS API - EMT - Get EMT Recipient
      Then BOS - EMT : Get EMT Recipient

    #initTranSession
    Scenario: BOS API - EMT - init Tran Session
      Then  BOS - EMT : init Tran Session

    #sendEMT
    Scenario: BOS API - EMT - Send EMT
      Then  BOS - EMT : Send EMT

    #getEMTTransactionHistoryV03
    Scenario: BOS API - EMT - Get EMT Transaction History V03
      Given BOS - EMT : Get EMT Transaction History V03
      Then BOS - EMT : Get EMT Transaction History V03 - Unknown Error

    #sendEMTReminder
    Scenario: BOS API - EMT - Send EMT Reminder
    Then BOS - EMT : Send EMT Reminder

    #initCancelEMT
    Scenario: BOS API - EMT - init Cancel EMT
      Then BOS - EMT : init Cancel EMT

    #cancelEMT
    Scenario: BOS API - EMT - Cancel EMT
      Then BOS - EMT : Cancel EMT

    #initSendEMTMoneyRequest
    Scenario: BOS API - EMT - init Send EMT Money Request
      Then BOS - EMT : init Send EMT Money Request

    #sendEMTMoneyRequest
    Scenario: BOS API - EMT - Send EMT Money Request
      Then BOS - EMT : Send EMT Money Request

    #getEMTMoneyRequestHistory
    Scenario: BOS API - EMT - Get EMT Money Request History
      Then BOS - EMT : Get EMT Money Request History

    #sendEMTMoneyRequestReminder
    Scenario: BOS API - EMT - Send EMT Money Request Reminder
      Then BOS - EMT : Send EMT Money Request Reminder

    #cancelEMTMoneyRequest
    Scenario: BOS API - EMT - Cancel EMT Money Request
      Then BOS - EMT : Cancel EMT Money Request

    #deleteEMTRecipient
    ## Switching the Login User to Delete the newly added Recipient
    Scenario: BOS API - EMT - Delete EMT Recipient
      Then  BOS - EMT : Delete EMT Recipient