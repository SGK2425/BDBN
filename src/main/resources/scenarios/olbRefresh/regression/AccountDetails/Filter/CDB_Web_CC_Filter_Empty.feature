@Web-Regression-Filter-Empty # BDBN-2330 BDBN-432 BDBN-2334 BDBN-4658 BDBN-3686 BDBN-6086
Feature: Test CC Filter EMPTY

@CCTH001
Scenario: Login and Verify CC Filter Default Empty Table Transaction
Given BOS - Sign In : Verify Credential and Authenticate
  And Launch app and Verify Home Screen
  When Login customer with card number
  Then Wait For Account Summary Screen to Load
  And Go to CC empty account
  And Wait For Account Details Screen to Load
  And Validate Empty Default Table