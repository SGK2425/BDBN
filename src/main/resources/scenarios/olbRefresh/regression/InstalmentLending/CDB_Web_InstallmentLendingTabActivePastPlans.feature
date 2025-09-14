@Web-InstallmentLendingTabActivePastPlans @BNPL-2 @BNPL-19
Feature: Verify Installment Lending Tab Page

  #Happy Flow Start
  @BNPL-2
  Scenario: Launch and Verify Installment Lending Tab
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    Then User Click on linked card to select on Account Summary Page
    And Wait For Account Details Screen to Load
    Then Wait For Installment Lending Tab to Load
    When User Clicks on Installment Lending Tab
    Then Verify Installment Lending Tab Title

  @BNPL-19
  Scenario: Verify Active Past Plans Tab Details And Create Plan CTA
    Given Wait For Active Plans Tab to Load
    When User Clicks on Active Plans Tab
    Then Verify Active Plans Tab Title
    And Verify Active Plans Tab Purchase Amount Column Text
    Then Verify Active Plans Tab Monthly Payment Column Text
    And Verify Active Plans Tab Payments Left Column Text
    When Wait For Past Plans Tab to Load
    And User Clicks Past Plans Tab
    Then Verify Past Plans Tab Title
    And Verify Past Plans Tab Name Column Text
    Then Verify Past Plans Tab Date Ended Column Text
    And Verify Past Plans Tab Total Paid Column Text
    Then Verify Create A Plan CTA Text

  #Happy Flow End
