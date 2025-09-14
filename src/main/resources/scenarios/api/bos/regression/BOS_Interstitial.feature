@BOS-Interstitial
Feature: BOS API - Interstitial in BMO

  Scenario: BOS API - Interstitial GET Offers
    Given BOS - Sign In : Verify Credential and Authenticate
    Then BOS - Secure Forms - Interstitial GET Offer
    And BOS - Secure Forms - Interstitial GET Offer Unknown message

  Scenario: BOS API - Interstitial Enroll Estatement
    Given BOS - Secure Forms - Interstitial Enroll Estatement
    Then BOS - Secure Forms - Interstitial Enroll Estatement Unknown message
    Then BOS - Secure Forms - Interstitial Enroll Estatement "400" message

  Scenario: BOS API - Interstitial Subscribe Estatement Alert
    Given BOS - Secure Forms - Interstitial Subscribe Estatement Alert
    Then BOS - Secure Forms - Interstitial Subscribe Estatement Alert Unknown message
    Then BOS - Secure Forms - Interstitial Subscribe Estatement Alert "400" message