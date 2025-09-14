@Web-Regression-OrderChequeYellowBanner @BDBN-11594
Feature: BDBN - Web - Regression - Order Cheque Banners - Yellow Banner

  Scenario: Login - Order Cheque - Yellow Banner - Prep Step
    Given CHS - Update Parties - AddressInfo

  @OCBN0003
  Scenario: Login - Order Cheque - Yellow Banner
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Bank Services
      And User Click on Order Cheque card Bank Services
    Then Verify Yellow Banner is present
      And Verify Your Information hyperlink
      And User Click on Order Cheque Cancel button
      And Verify Banking Services Page