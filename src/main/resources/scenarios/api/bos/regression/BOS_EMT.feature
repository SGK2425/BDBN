@BOS-EMT
Feature: BOS API - EMT

    #getEMTProfile
    Scenario: BOS API - EMT - getEMTProfile
      Given CHS - EMT: Get and Save EMT Profile ID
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
      Then  BOS - EMT : Send EMT and Set Payment ID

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

#    # AUTO DEPOSIT is not working in SIT2 environment so commenting below cases
#    #initSendEMT - New Session needed for Auto Deposit
#    Scenario: BOS API - EMT - init Send EMT
#      Then  BOS - EMT : init Send EMT
#
#    #initTranSession - New Session needed for Auto Deposit
#    Scenario: BOS API - EMT - init Tran Session
#      Then  BOS - EMT : init Tran Session
#
#    #sendEMT - AutoDeposit
#    Scenario: BOS API - EMT - Send EMT Money Auto Deposit
#      Then BOS - EMT : Send EMT Auto Deposit

    #initSendEMTMoneyRequest
    Scenario: BOS API - EMT - init Send EMT Money Request
      Then BOS - EMT : init Send EMT Money Request

    #sendEMTMoneyRequest
    Scenario: BOS API - EMT - Send EMT Money Request
      Then BOS - EMT : Send EMT Money Request and set Payment ID

    #getEMTMoneyRequestHistory
    Scenario: BOS API - EMT - Get EMT Money Request History
      Then BOS - EMT : Get EMT Money Request History

    #sendEMTMoneyRequestReminder
    Scenario: BOS API - EMT - Send EMT Money Request Reminder
      Then BOS - EMT : Send EMT Money Request Reminder

    #cancelEMTMoneyRequest
    Scenario: BOS API - EMT - Cancel EMT Money Request
      Then BOS - EMT : Cancel EMT Money Request

    ## Send and Receive EMT E2E FLOW
    ## CHS API is internally called in init Receive EMT Step
    ## Verify Transaction History to Make sure Transaction got Deposited
    Scenario: BOS API - EMT - Send and Receive EMT - E2E flow
      Given BOS - EMT : init Send EMT
        And BOS - EMT : init Tran Session
        And BOS - EMT : Send EMT and Set Payment ID
    ## Switching the User to another User for receiving the Request
      When BOS - Sign In : Switch to Another EMT User
        And BOS - EMT : init Receive EMT V02
      Then BOS - EMT : Receive EMT
    ## Switching the Login User to check the status of the request
        And BOS - Sign In : Switch to Original User
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : Verify Deposited Status on Transaction History

    ## Request and Fulfill EMT E2E FLOW
    ## CHS API is internally called in Fulfill Money Request Step
    ## Verify Transaction History to Make sure Transaction got Deposited
    Scenario: BOS API - EMT - Money Request and Fulfill EMT - E2E Flow
      Given BOS - Sign In : Switch to Original User
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : init Send EMT Money Request
        And BOS - EMT : Send EMT Money Request and set Payment ID
    ## Switching the User to another User for Fulfilling the Request
      When BOS - Sign In : Switch to Another EMT User
        And BOS - EMT : init Fulfill Money Request
      Then BOS - EMT : Fulfill Money Request
    ## Switching the Login User to check the status of the request
        And BOS - Sign In : Switch to Original User
        And BOS - EMT : Get EMT Profile
        And BOS - EMT : Verify status on Money Request History

    #deleteEMTRecipient
    ## Switching the Login User to Delete the newly added Recipient
    Scenario: BOS API - EMT - Delete EMT Recipient
      Given BOS - Sign In : Switch to Original User
      When BOS - EMT : Get EMT Profile
      Then  BOS - EMT : Delete EMT Recipient