Feature: HealthCheck - Quick health checks on CDB Web application

  @Web-HealthCheck-DebitCard
  Scenario: Debit Card - Launch and Verify CDB home screen and Login
    Given Launch app and Verify Home Screen
    When Login with a "DebitCard" card

  @Web-HealthCheck-CreditCard
  Scenario: Credit Card - Launch and Verify CDB home screen and Login
    Given Launch app and Verify Home Screen
    When Login with a "CreditCard" card