Feature: HealthCheck - Check JVM's for CDB Web application

  @Web-HealthCheck-DebitCard-BCC-Prod1
  Scenario: Debit Card - Login to CDB JVM - BCC:11
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Prod2
  Scenario: Debit Card - Login to CDB JVM - BCC:12
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Prod3
  Scenario: Debit Card - Login to CDB JVM - BCC:13
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Prod4
  Scenario: Debit Card - Login to CDB JVM - BCC:21
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Prod5
  Scenario: Debit Card - Login to CDB JVM - BCC:22
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Prod6
  Scenario: Debit Card - Login to CDB JVM - BCC:23
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Prod1
  Scenario: Debit Card - Login to CDB JVM - SCC:11
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Prod2
  Scenario: Debit Card - Login to CDB JVM - SCC:12
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Prod3
  Scenario: Debit Card - Login to CDB JVM - SCC:13
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Prod4
  Scenario: Debit Card - Login to CDB JVM - SCC:21
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Prod5
  Scenario: Debit Card - Login to CDB JVM - SCC:22
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Prod6
  Scenario: Debit Card - Login to CDB JVM - SCC:23
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

    #Blue BCC
  @Web-HealthCheck-DebitCard-BCC-Blue-Prod1
  Scenario: Debit Card - Login to CDB JVM - BCC-Blue:11
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Blue-Prod2
  Scenario: Debit Card - Login to CDB JVM - BCC-Blue:12
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Blue-Prod3
  Scenario: Debit Card - Login to CDB JVM - BCC-Blue:13
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Blue-Prod4
  Scenario: Debit Card - Login to CDB JVM - BCC-Blue:21
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
     And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Blue-Prod5
  Scenario: Debit Card - Login to CDB JVM - BCC-Blue:22
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Blue-Prod6
  Scenario: Debit Card - Login to CDB JVM - BCC-Blue:23
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

        #Green BCC
  @Web-HealthCheck-DebitCard-BCC-Green-Prod1
  Scenario: Debit Card - Login to CDB JVM - BCC-Green:11
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Green-Prod2
  Scenario: Debit Card - Login to CDB JVM - BCC-Green:12
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Green-Prod3
  Scenario: Debit Card - Login to CDB JVM - BCC-Green:13
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Green-Prod4
  Scenario: Debit Card - Login to CDB JVM - BCC-Green:21
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Green-Prod5
  Scenario: Debit Card - Login to CDB JVM - BCC-Green:22
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-BCC-Green-Prod6
  Scenario: Debit Card - Login to CDB JVM - BCC-Green:23
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

        #Blue SCC
  @Web-HealthCheck-DebitCard-SCC-Blue-Prod1
  Scenario: Debit Card - Login to CDB JVM - SCC-Blue:11
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Blue-Prod2
  Scenario: Debit Card - Login to CDB JVM - SCC-Blue:12
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Blue-Prod3
  Scenario: Debit Card - Login to CDB JVM - SCC-Blue:13
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Blue-Prod4
  Scenario: Debit Card - Login to CDB JVM - SCC-Blue:21
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Blue-Prod5
  Scenario: Debit Card - Login to CDB JVM - SCC-Blue:22
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Blue-Prod6
  Scenario: Debit Card - Login to CDB JVM - SCC-Blue:23
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

        #Green SCC
  @Web-HealthCheck-DebitCard-SCC-Green-Prod1
  Scenario: Debit Card - Login to CDB JVM - SCC-Green:11
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Green-Prod2
  Scenario: Debit Card - Login to CDB JVM - SCC-Green:12
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Green-Prod3
  Scenario: Debit Card - Login to CDB JVM - SCC-Green:13
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Green-Prod4
  Scenario: Debit Card - Login to CDB JVM - SCC-Green:21
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Green-Prod5
  Scenario: Debit Card - Login to CDB JVM - SCC-Green:22
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History

  @Web-HealthCheck-DebitCard-SCC-Green-Prod6
  Scenario: Debit Card - Login to CDB JVM - SCC-Green:23
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Switch jSessionID cookie
      And Sign out from Application
    Then Login customer with card number
      And Verify jSessionID cookie has changed for JVM
      And Verify Greeting Message on Account Summary Page
      And Make One Time Same Day Bill Payment and Cancel it from History