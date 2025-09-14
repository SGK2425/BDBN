@Web-Regression-Filter # BDBN-2330 BDBN-432 BDBN-2334 BDBN-4658 BDBN-3686 BDBN-6086
Feature: Test CC Filter

  @CCFTH0001 @CCFTH0002 @CCFTH0003 @CCFTH0004 @CCFTH0005 @CCFTH0007 @CCFTH0011 @CCFTH0012 @CCFTH0015
  Scenario: Login and Verify CC Filter UI
    Given BOS - Sign In : Verify Credential and Authenticate
      And Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
    Then Go to CC account with transaction for filter
      And Wait For Account Details Screen to Load
      And Validate Credit Card UI Filter Layout

  @CCFTH0009 @CCFTH0010 @CCP001 @CCFTH0013 @CCFTH0016
  Scenario: Verify CC Transaction Table Initial and Statement Date Filters
    Then Validate Credit Card Transaction Table initial Filtering
      And Validate Credit Card Transaction Table statement Date Filtering
      And Reset Credit Card Transaction Table Filters
      And Validate Credit Card Transaction Table initial Filtering

  @CCFTH0006 @CCFTH0008 @CCFTH0014 @CCFTH0017
  Scenario: Login and Verify CC Filter Search Filtering
    Then Validate Credit Card Transaction Table initial Filtering with filter string
      And Validate Credit Card Transaction Table Statement date Filtering with filter string