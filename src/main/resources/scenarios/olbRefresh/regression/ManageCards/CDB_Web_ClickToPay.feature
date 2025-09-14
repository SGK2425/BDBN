@Web-Regression-ManageCard-ClickToPay
Feature: CDB - Web - Regression - Manage Cards - ClickToPay(C2P)

  @C2P0001
  Scenario: Verify Content of Set Up C2P tile and Description
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Click on linked card to select on Account Summary Page
    And Wait For Account Details Screen to Load
    And Navigate to Manage Card Tab
    And Wait for Manage Card Tab to load
    Then Verify Click to Pay Tile on Manage Card Tab

  @C2P0002
  Scenario: Verify that Back arrow and browser on Click to Pay Information page
    Given Click Set Up Click to Pay Tile
    And CLick on Back Arrow
    And Verify Click to Pay Tile on Manage Card Tab
    When Click Set Up Click to Pay Tile
    And CLick on Back Arrow from browser
    Then Verify Click to Pay Tile on Manage Card Tab

  @C2P0003
  Scenario: Verify Content of Setup C2P Information Page 1, Confirmation Modal Screen and check "Set Up Now" Btn
    Given Click Set Up Click to Pay Tile
    And Check image size
    And Check the Content of Body on Setup C2P Information Page
    And Check the set up now button
    When Click Set UP Now Btn
    And Verify content of Confirmation Modal Screen
    And Verify Cross Btn functionality
    And Click Set UP Now Btn
    And Click Continue Btn
    Then Verify navigates user to external page

  @C2P0004
  Scenario: Verify Content of Setup C2P Information Page 2
    Given Navigate back to click to pay page
    When Verify CLick to Pay information page section2 header
    Then Verify sub-headings and body


  @C2P0005
  Scenario: Verify Content of Setup C2P, Section 3 FAQ
    Given Scroll down to FAQ questions
    And Validate all FAQ Chevrons are in collapse state by default
    When Verify all the FAQ question
    And Click on the "first" FAQ Chevron and verify is expended and check its answer
    And Click on the "second" FAQ Chevron and verify is expended and check its answer
    And Click on the "third" FAQ Chevron and verify is expended and check its answer
    And Click on the "fourth" FAQ Chevron and verify is expended and check its answer
    And Click on the "fifth" FAQ Chevron and verify is expended and check its answer
    Then Validate footer of the click to pay page

  @C2P0006
  Scenario: Validate FAQ-5 question's hyperlink
    Given Click on the hyperlink
    And Click Continue Btn
    When Verify navigates user to external page
    Then Navigate back to click to pay page

