@Web-Regression-WU-TransferHistoryEmpty @BDBN-3027 @BDBN-15014

Feature: Western Union Money Transfer History Empty state

  @WUHIS001
  Scenario: Verify Filter modal on Western Union Transfer History
    Given  Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And Click on Western Union Money Transfer Link
    Then Verify user is on Western Union Money Transfer
      And Click on Money Transfer History tab on Western Union Landing Page
      And WU - Verify User is on Western Union Transfer History Tab
      And WU - Click on Filter button on Western Union History tab
      And WU - Verify the Filter modal on Western Union History tab

  @WUHIS002
  Scenario: Verify the Close Modal and Refresh functionality on Western Union Transfer History
    Given WU - Verify Filter modal is displayed on Western Union History Tab
      When WU - User Clicks Outside Western Union History Filter Modal
      And WU - Click on Filter button on Western Union History tab
      And WU - Verify Filter modal is displayed on Western Union History Tab
      Then WU - User Clicks on Close Button on Western Union History Modal
        And WU - Click on Filter button on Western Union History tab
        And WU - Verify Filter modal is displayed on Western Union History Tab
        And User refresh browser
        And WU - Verify User is on Western Union Transfer History Tab

  @WUHIS004
  Scenario: Verify the Content of Money Transfer History page in Empty State and Check the Page Refresh and Browser back handling behavior
    Given WU - Verify the Content of Money Transfer History page in Empty State
    And Select Back Button
    And Wait For Account Summary Screen to Load
    Then Click on Western Union Money Transfer Link
    And Verify user is on Western Union Money Transfer
    And Click on Money Transfer History tab on Western Union Landing Page
    And WU - Verify User is on Western Union Transfer History
    And User refresh browser
    When WU - Verify the Content of Money Transfer History page in Empty State

  @WUHIS003
  Scenario: Verify the Reset button functionality of Filter Modal Western Union Transfer History
    Given WU - Verify User is on Western Union Transfer History Tab
    And WU - Click on Filter button on Western Union History tab
    When WU - User Selects Cancelled Filter on Western Union History Modal
    Then WU - Verify Reset on Western Union History Filter Modal