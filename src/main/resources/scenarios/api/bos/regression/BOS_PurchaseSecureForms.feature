@BOS-PurchaseSecureForms
Feature: BOS API - Purchase Secure forms in BMO

  Scenario: BOS API - Purchase Secure Forms Interest Rate - RRSP (NEW)
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Secure Forms - Purchase Secure Forms Interest Rate
    And BOS - Secure Forms - Purchase Secure Forms Interest Rate Unknown message
    And BOS - Secure Forms - Purchase Secure Forms Interest Rate "400" message

  Scenario: BOS API - Purchase Secure Forms Purchase RRSP (NEW)
    Given BOS - Secure Forms - Purchase Secure Forms Purchase RRSP
    Then BOS - Secure Forms - Purchase Secure Forms Purchase RRSP Unknown message

  Scenario: BOS API - Purchase Secure Forms Init Purchase RRSP (NEW)
    Given BOS - Secure Forms - Purchase Secure Forms Init PurchaseRRSP
    Then BOS - Secure Forms - Purchase Secure Forms Init PurchaseRRSP Unknown message

  Scenario: BOS API - Purchase Secure Forms Init Purchase TFSA (NEW)
    Given BOS - Secure Forms - Purchase Secure Forms Init PurchaseTFSA
    Then BOS - Secure Forms - Purchase Secure Forms Init PurchaseTFSA Unknown message

  Scenario: BOS API - Purchase Secure Forms Purchase TFSA (NEW)
    Given BOS - Secure Forms - Purchase Secure Forms PurchaseTFSA
    Then BOS - Secure Forms - Purchase Secure Forms PurchaseTFSA Unknown message

  Scenario: BOS API - Purchase Secure Forms Init Purchase GIC (NEW)
    Given BOS - Secure Forms - Purchase Secure Forms Init PurchaseGIC
    Then BOS - Secure Forms - Purchase Secure Forms Init PurchaseGIC Unknown message

  Scenario: BOS API - Purchase Secure Forms Purchase GIC (NEW)
    Given BOS - Secure Forms - Purchase Secure Forms Purchase GIC
    Then BOS - Secure Forms - Purchase Secure Forms Purchase GIC Unknown message

  Scenario: BOS API - Purchase Secure Forms Validate Purchase GIC (NEW)
    Given BOS - Secure Forms - Purchase Secure Forms Validate Purchase GIC
    Then BOS - Secure Forms - Purchase Secure Forms Validate Purchase GIC Unknown message

  Scenario: BOS API - Purchase Secure Forms Validate Purchase RRSP (NEW)
    Given BOS - Secure Forms - Purchase Secure Forms Validate Purchase RRSP
    Then BOS - Secure Forms - Purchase Secure Forms Validate Purchase RRSP Unknown message

  Scenario: BOS API - Purchase Secure Forms Validate Purchase TFSA (NEW)
    Given BOS - Secure Forms - Purchase Secure Forms Validate Purchase TFSA
    Then BOS - Secure Forms - Purchase Secure Forms Validate Purchase TFSA Unknown message

  Scenario: BOS API - Purchase Secure Forms Validate Validate SIN (NEW)
    Given BOS - Secure Forms - Purchase Secure Forms Validate Sin
    Then BOS - Secure Forms - Purchase Secure Forms Validate Sin Unknown message

  Scenario: BOS API - Secure Forms - Init AddAuthorizedUser (NEW)
    Given BOS - Secure Forms - Credit Card Secure Forms Init AddAuthorizedUser
    Then BOS - Secure Forms - Credit Card Secure Forms Init AddAuthorizedUser Unknown message

  Scenario: BOS API - Secure Forms - AddAuthorizedUser (NEW)
    Given BOS - Secure Forms - Credit Card Secure Forms AddAuthorizedUser
    Then BOS - Secure Forms - Credit Card Secure Forms AddAuthorizedUser Unknown message
