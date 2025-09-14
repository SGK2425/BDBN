@Web-Regression-OrderChequeBlueBanner @BDBN-11594
Feature: BDBN - Web - Regression - Order Cheque Banners - Blue Banner

  @OCBN0002
  Scenario: Login - Order Cheque - Blue Banner
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User click on Bank Services Sub-header
      And User Click on Order Cheque card Bank Services
    Then Verify Blue Banner is present
      And User Click on Order Cheque Cancel button
      And Verify Banking Services Page
