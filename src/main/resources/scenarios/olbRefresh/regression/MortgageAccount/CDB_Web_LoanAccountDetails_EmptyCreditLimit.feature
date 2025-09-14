@Web-Regression-LoanAccount-EmptyCreditLimit @BDBN-6487

Feature: Verify Credit limit field is not Visible when limit is Empty for Loan Account

  @LACL-0001
  Scenario: Launch and Verify Loan Account Detail page when Credit limit field is Empty
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Linked Mortgage Account to Select on Account Summary Page
    And Wait For Account Details Screen to Load
    And Verify Credit limit field is not visible when limit is empty

# Card used 5510290013015101