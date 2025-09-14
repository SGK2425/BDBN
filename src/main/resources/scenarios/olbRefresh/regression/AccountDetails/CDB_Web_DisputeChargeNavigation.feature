@Web-Regression-DisputeChargeNav @BDBN-1683 @BDBN-1753 @BDBN-2665 @BDBN-2677 @BDBN-1754 @BDBN-2678 @BDBN-2679 @BDBN-1755 @BDBN-2683 @BDBN-2684 @BDBN-3996 @BDBN-3998 @BDBN-3999 @BDBN-1755 @BDBN-2683 @BDBN-2684 @BDBN-1497 @BDBN-4104 @BDBN-3997 @BDBN-4000 @BDBN-4001 @BDBN-4002 @BDBN-1756 @BDBN-2685 @BDBN-2686 @BDBN-2187 @BDBN-1684 @BDBN-1685 @BDBN-1758 @BDBN-2687 @BDBN-4001 @BDBN-1759 @BDBN-2690 @BDBN-2691 @BDBN-4854
Feature: Check Dispute a Charge With Pre Selected Transaction Post Sign In for Links Navigation Flow

  Scenario: Launch and Verify Transaction Details Page for Links Navigation Flow
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Account Type Credit Card
    And Wait For Account Details Screen to Load
    And Verify Empty Table is Not Present
    And User Filter Disputable Transactions on Credit Card Transaction Details Page
    Then User Click on Transaction Link to Initiate Dispute a Charge
    And User is on Credit Card Transaction Details Page
    And User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And Verify Dispute Credit Card Transaction Modal Components
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User Click on Dispute a Charge Takeover Exit Button
    And User is on Credit Card Transaction Details Page

  #Alternate Flow With No Proof to Proceed to Step 2 Start

  @DC00035
  Scenario: Check Dispute a Charge Flow With Cancelled Charge Option Selected With Proof False
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    Then User Initiate Dispute a Charge With "Double Charged" Option Selected With Proof "False"
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And Verify User is Not Able to Proceed to Next Step on Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Exit Button
    And Verify Dispute a Charge Confirm Cancellation Components
    And User Click on Dispute a Charge Confirm Cancellation Leave Button
    And User is on Credit Card Transaction Details Page

  @DC00036
  Scenario: Check Dispute a Charge Flow With Cancelled Charge Option Selected With Proof False
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    Then User Initiate Dispute a Charge With "Charged Wrong Amount" Option Selected With Proof "False"
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And Verify User is Not Able to Proceed to Next Step on Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Exit Button
    And Verify Dispute a Charge Confirm Cancellation Components
    And User Click on Dispute a Charge Confirm Cancellation Leave Button
    And User is on Credit Card Transaction Details Page

  @DC00037
  Scenario: Check Dispute a Charge Flow With Cancelled Charge Option Selected With Proof False
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    Then User Initiate Dispute a Charge With "Never Received Refund" Option Selected With Proof "False"
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And Verify User is Not Able to Proceed to Next Step on Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Exit Button
    And Verify Dispute a Charge Confirm Cancellation Components
    And User Click on Dispute a Charge Confirm Cancellation Leave Button
    And User is on Credit Card Transaction Details Page

  #Alternate Flow With No Proof to Proceed to Step 2 Start