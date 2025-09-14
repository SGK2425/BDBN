@BDBN231
Feature: Test components in isolation - In Page Navigation

  Scenario: Test in Page Navigation Load - tab selected is loading the page
    Given  User loaded components page
    When  User has loaded page with in page navigation
    Then  User selects tab from the in page navigation and page for tab is selected

  Scenario: Test in Page Navigation Load - tab selected is highlighted
    When  User has loaded page with in page navigation
    Then  User selects tab from the in page navigation and tab is highlighted

  Scenario: Test in Page Navigation Load - maximum tabs displayed
    When  User has loaded page with in page navigation
    Then  Only maximum six tabs should to be displayed

  Scenario: Test in Page Navigation Load - shift focus
    When  User has loaded page with in page navigation
    Then  Tab is focused if user shift focus on tab

  Scenario: Test in Page Navigation Load - truncate tab title
    When  User has loaded page with in page navigation
    Then  Tab titles with more than twenty characters EN and twenty five characters FR should have ellipsis