@Web-Prod-HelpCenter
Feature: Help Center Validation

  Scenario: Initial View
    Given Launch app and Verify Home Screen
      And Login customer with card number
      And Wait For Account Summary Screen to Load
    When Click on Help centre link
    Then Verify Help centre title

  Scenario: Verify Get Answers Fast Section
    When Verify Get Answers Fast Label
    Then Verify Online support tool link
      And Verify Frequently Asked Questions link

  Scenario: Verify Get in touch with us Section
    When Verify Get in touch Label
    Then Verify Book An Appointment content
      And Verify ATM and Branch Locator content
      And Verify Send us message content

  Scenario: Verify Give us a call Section
    When Verify Give us a call Label
    Then Verify Online banking content
      And Verify General Inquiries button
      And Verify BMO Master card button
      And Verify Investment Advice button

  Scenario: Verify Navigation on Get in touch section
    When Click on Book an Appointment button
    Then Verify Navigation for Book an Appointment
      And Click on ATM and Branch Locator button
      And Verify Navigation for ATM and Branch Locator
      And Click on Send us Message button

  Scenario: Verify Navigation on Get Answers section
    When Click on online support tool link
    Then Verify Navigation for online support tool
    And Click on Frequently asked Questions link
    And Verify Navigation for FAQ

  Scenario: Verify Inline error empty Question
    When Search with empty Question
    Then Verify Inline Error for Empty Question

  Scenario: Search for Online banking question
    When Enter Question on Online banking
    Then Verify Answer for the question appears
