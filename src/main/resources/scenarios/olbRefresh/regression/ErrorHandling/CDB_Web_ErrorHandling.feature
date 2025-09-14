@Web-Regression-ErrorHandling
Feature: BDBN - Web Regression - Error Handling

  Scenario: Pre-Condition - Error Handling
    Given Start Proxy Interceptor

  Scenario: Login - Order Cheque - Initial view
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Checking Account
      And Wait For Account Details Screen to Load
      And User Click on Account Services Tab From Bank Account Details Screen
      And User Click on Order Cheque card
    Then Verify Order Cheque Page Header

#  Scenario: Link Your Account - Content and Copy Text on Linked Account (Retail)
#    Given Launch app and Verify Home Screen
#    When Login customer with card number
#    Then Wait For Account Summary Screen to Load
#      And User Click on Profile header link
#      And Verify Title of My Profile page
#      And Verify Profile Sub-section on My Profile landing page
#      And Navigate to Bank Services page
#      And Navigate to Link Your Account page
#    And Verify Link Account Card Tile on Bank Services page
    And Stop Proxy Interceptor
