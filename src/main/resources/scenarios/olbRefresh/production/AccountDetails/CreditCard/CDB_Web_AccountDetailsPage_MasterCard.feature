@Web-Prod-CreditCard
Feature: Verify Account Details page of Credit Card when login with DebitCard

  Scenario:  Login and wait for Account Summary page to load
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load

  Scenario: Navigate and Verify Account Details Page is opened for Master card
    Given Navigate to Master Card Account Details page
    When Wait For Account Details Screen to Load
    Then Verify Overview tab is Selected on Account Details page

  Scenario: Verify Quick Links Heading
    Given Verify Quick Links Heading exists on Account Details page

  Scenario: Verify Labels, Amount, Dates and Button of Balance Block on Account Details page
    Given Verify Balance Block on Account Details page
    When Verify Amount format on Balance Block on Overview page
    Then Verify Amount format for Minimum Payment on Overview page

  Scenario:  Verify Last Statement Accordion on Account Details page
    Given Verify if Last Statement Accordion is Expanded by Default
    When Verify the Heading Title of Last Statement Accordion
    Then Verify all of the Labels under Last Statement Accordion
    And Verify Date format under Last Statement Accordion
    And Verify Amount format under Last Statement Accordion on Overview page

  Scenario:  Verify Interest Rate Accordion on Account Details page
    Given Verify if Interest Rate Accordion is Collapsed by Default
    When Verify if Interest Rate Accordion is Expanded after Clicking on it
    Then Verify all of the Labels under Interest Rate Accordion
    And Verify the Interest Rate format under Interest Rate Accordion

  Scenario:  Verify Navigation, Title, All Labels and Collector Number Format on Rewards page
    Given Navigate to Account Summary page
    When Navigate to Master Card Account Details page
    Then Wait For Account Details Screen to Load
    And Navigate to Rewards Tab
    And Verify the Main Title Text on Reward tab for  BMO Rewards
    And Verify Title, Sub-titles and all labels on Rewards tab for  BMO Rewards
    And Verify Collector Number format for BMO Rewards Card on Rewards Page

  Scenario:  Verify Link Navigation for Master card with BMO Rewards
    Given Verify the Navigation of Spend Your Rewards Points Rewards Button
    When Verify the Navigation of Compare Credit Card Rewards Link

# Enable only for AirMiles Credit Card
#  Scenario:  Verify Airport Experience for Master card with BMO AirMiles
#    Given Verify the Header for Airport Experience when Customer has access to LoungeKey
#    When Verify the Description for Airport Experience when Customer has access to LoungeKey
#    Then Verify the Navigation for Registration Link for Airport Experience