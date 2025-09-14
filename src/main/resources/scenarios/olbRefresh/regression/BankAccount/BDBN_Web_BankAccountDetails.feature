Feature: Check Bank Account Details Post Sign In

  #Happy Flow Start

  Scenario: Launch and Verify Bank Account Details Post Sign In
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on Account Type Bank Account
    And Wait For Bank Account Details Screen to Load


  #Happy Flow End