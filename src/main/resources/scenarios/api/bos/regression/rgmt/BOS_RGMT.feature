@BOS_RGMT
Feature: BOS API - RGMT

 #retrieveRDMDataset
    Scenario: BOS API - RGMT - retrieveRDMDataset
       Given BOS - Sign In : Verify Credential and Authenticate
        Then BOS - RMGT : Get RetrieveRDMDataset
             
 #getRGMTRecipientList
    Scenario: BOS API - RGMT - getRGMTRecipientList
        Then BOS - RMGT : Get RGMT Recipient List
        
 #getRGMTPaymentHistory
    Scenario: BOS API - RGMT - Get RGMT Payment History
       Then BOS - RGMT : Get RGMT Payment History

 #getFavoriteCurrency
    Scenario: BOS API - RGMT - Get RGMT Favorite Currency
      Then BOS - RGMT : Get RGMT Favorite Currency
            
 #getFXIndicativeRates
    Scenario: BOS API - RGMT - Get RGMT FX Indicative Rate
      Then BOS - RGMT : Get RGMT FX Indicative Rate
  
  #getBankDetails
    Scenario: BOS API - RGMT - Get RGMT Bank Details
      Then BOS - RGMT : Get RGMT Bank Details for country Info 1    