@BOS-Lending

Feature: BOS - Lending Details And History - DownloadLOCTransactions

  Scenario: BOS - Lending Details And History - DownloadLOCTransactions (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Lending Details And History - DownloadLOCTransactions
    And BOS - Lending Details And History - DownloadLOCTransactions Unknown message
