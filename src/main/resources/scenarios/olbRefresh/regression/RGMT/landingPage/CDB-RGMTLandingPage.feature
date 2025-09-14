@Web-Regression-RGMT-LandingPage
Feature: CDB - Web -Regression- RGMT - Landing Page

   @RGMT_LP_0001
   Scenario: Pre-Condition - Login with Debit Card - Landing Page
      Given BOS - Sign In : Verify Credential and Authenticate
        And BOS - RMGT : Get RGMT Recipient List       
        And BOS - RMGT : Get RetrieveRDMDataset
        And BOS - RGMT : Get RGMT Favorite Currency
        And BOS - RGMT : Get RGMT FX Indicative Rate
        And BOS - RGMT : Get RGMT Payment History       
       When Launch app and Verify Home Screen
        And Login customer with card number
        And Wait For Account Summary Screen to Load
        And Click on RGMT Link
       Then Wait for Global Money Transfer page to load

    @RGMT_LP_0002
    Scenario: Verify Tabs - On RGMT Screen
       Given Verify Tabs on RGMT screen
         And Click on Overview Tab on RGMT
         And Click on Global transfer history Tab on RGMT
         And Click on Manage Contacts Tab on RGMT
             
    @RGMT_LP_0003
    Scenario: Verify Overview Tab - Your currency watchlist
       Given Click on Overview Tab on RGMT
        Then Verify Your currency watchlist on Overview Tab    
    
    @RGMT_LP_0004
    Scenario: Add country - On RGMT currency watchlist
       Given Click on Overview Tab on RGMT
         And Click on Edit button
         And Verify Edit your currency watchlist page
         And Click all country in the page
         And Verify country name top and bottom list
         When Click on Continue button
         And Wait for Global Money Transfer page to load
         And BOS - RGMT : Get RGMT Favorite Currency
         Then Verify Country name in currency watchlist

    @RGMT_LP_0004
    Scenario: Remove country - On RGMT currency watchlist
        Given Click on Edit button
         And Verify Edit your currency watchlist page
         And Click to remove all country
        When Click on Continue button
        Then Verify Your currency watchlist on Overview Tab

    @RGMT_LP_0005
    Scenario: Add any random list of country - On RGMT currency watchlist
       Given Click on Overview Tab on RGMT
         And Click on Edit button
         And Verify Edit your currency watchlist page
         And Click 5 random country in the page
         And Verify country name top and bottom list
        When Click on Continue button
         And Wait for Global Money Transfer page to load
         And BOS - RGMT : Get RGMT Favorite Currency
        Then Verify Country name in currency watchlist

    @RGMT_LP_0006
    Scenario: Verify Confirm Cancellation Component - On RGMT currency watchlist
       Given Click on Overview Tab on RGMT
         And Click on Edit button
         And Verify Edit your currency watchlist page
         And Click on Cancel button on RGMT
         And Verify Confirm Cancellation Component in RGMT
         And Click on Stay button on RGMT
         And Verify Edit your currency watchlist page
         And Click on Cancel button on RGMT
        When Click on Leave button on RGMT
        Then Verify Tabs on RGMT screen
        
    @RGMT_LP_0007
    Scenario: Verify Overview Tab - Choose a contact
       Given Click on Overview Tab on RGMT
        Then Verify Choose a contact on Overview Tab
        Then Verify Recipients on Overview Tab
        
    @RGMT_LP_0008
    Scenario: Verify Overview Tab - Global transfer history
       Given Click on Overview Tab on RGMT
        Then Verify Global transfer history on Overview Tab
    
    @RGMT_LP_0009
    Scenario: Verify Overview Tab - Other actions
       Given Click on Overview Tab on RGMT
        Then Verify Other actions on Overview Tab