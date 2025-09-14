@Web-Regression-DisputeChargeAlt @BDBN-1683 @BDBN-1753 @BDBN-2665 @BDBN-2677 @BDBN-1754 @BDBN-2678 @BDBN-2679 @BDBN-1755 @BDBN-2683 @BDBN-2684 @BDBN-3996 @BDBN-3998 @BDBN-3999 @BDBN-1755 @BDBN-2683 @BDBN-2684 @BDBN-1497 @BDBN-4104 @BDBN-3997 @BDBN-4000 @BDBN-4001 @BDBN-4002 @BDBN-1756 @BDBN-2685 @BDBN-2686 @BDBN-2187 @BDBN-1684 @BDBN-1685 @BDBN-1758 @BDBN-2687 @BDBN-4001 @BDBN-1759 @BDBN-2690 @BDBN-2691 @BDBN-4854
Feature: Check Dispute a Charge With Pre Selected Transaction Post Sign In for Alternate Flow

  Scenario: Launch and Verify Transaction Details Page for Alternate Flow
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

  #Alternate Flow With Exit Stay/Leave Start

  @DC00031
  Scenario: Check User Exit Dispute a Charge Takeover Without Entering Data on Step 1
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    Then User Click on Dispute a Charge Takeover Exit Button
    And User is on Credit Card Transaction Details Page

  @DC00031
  Scenario: Check User Exit Dispute a Charge Takeover After Entering Data on Step 1
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Cancelled Charge" Option Selected
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Exit Button
    And Verify Dispute a Charge Confirm Cancellation Components
    And User Click on Dispute a Charge Confirm Cancellation Leave Button
    And User is on Credit Card Transaction Details Page

  @DC00033
  Scenario: Check User Exit Dispute a Charge Takeover After Entering Data on Step 2
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Service Never Received" Option Selected
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Exit Button
    And Verify Dispute a Charge Confirm Cancellation Components
    And User Click on Dispute a Charge Confirm Cancellation Leave Button
    And User is on Credit Card Transaction Details Page

  @DC00034
  Scenario: Check User Stay on Dispute a Charge Takeover
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Double Charged" Option Selected
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Exit Button
    And Verify Dispute a Charge Confirm Cancellation Components
    And User Click on Dispute a Charge Confirm Cancellation Stay Button
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Exit Button
    And Verify Dispute a Charge Confirm Cancellation Components
    And User Click on Dispute a Charge Confirm Cancellation Stay Button
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  #Alternate Flow With Exit Stay/Leave End