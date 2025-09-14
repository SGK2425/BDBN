@Web-Prod-EMTDeeplink
Feature: Prod - Deeplink - EMT

  Scenario: Verify Receive EMT Landing page Error when using Invalid Token
    Given Use an Invalid token to Navigate to Receive Money Form
    And Login customer with card number
    When Verify Tabs on ETransfer screen
    Then Verify 'Invalid Receive Token' Error Landing page

  Scenario: Verify Receive EMT navigate to Online Banking for business
    Given Use an Invalid token to Navigate to Receive Money Form
    When Click on 'Continue' on Online Banking for business tile
    Then Verify Online Banking for business page can be opened from Receive Deeplink

  Scenario: Verify FullFill EMT Landing page Error when using Invalid Token
    Given Use an Invalid token to Navigate to FulFill Money Form
    And Login customer with card number
    When Verify Tabs on ETransfer screen
    Then Verify 'Invalid Fulfill Token' Error Landing page

  Scenario: Verify FullFill EMT navigate to Online Banking for business
    Given Use an Invalid token to Navigate to FulFill Money Form
    When Click on 'Continue' on Online Banking for business tile
    Then Verify Online Banking for business page can be opened from Fulfill Deeplink

  Scenario: Verify Cancel EMT Landing page Error when using Invalid Token
    Given Use an Invalid token to Navigate to Cancel Money Transfer Form
    And Login customer with card number
    When Verify Tabs on ETransfer screen
    Then Verify 'Invalid Cancel Money Transfer Token' Error Landing page

  Scenario: Verify Cancel EMT navigate to Online Banking for business
    Given Use an Invalid token to Navigate to Cancel Money Transfer Form
    When Click on 'Continue' on Online Banking for business tile
    Then Verify Online Banking for business page can be opened from Cancel Deeplink





