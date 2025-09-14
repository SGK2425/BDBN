@Web-Regression-DisputeChargeEdit @BDBN-1683 @BDBN-1753 @BDBN-2665 @BDBN-2677 @BDBN-1754 @BDBN-2678 @BDBN-2679 @BDBN-1755 @BDBN-2683 @BDBN-2684 @BDBN-3996 @BDBN-3998 @BDBN-3999 @BDBN-1755 @BDBN-2683 @BDBN-2684 @BDBN-1497 @BDBN-4104 @BDBN-3997 @BDBN-4000 @BDBN-4001 @BDBN-4002 @BDBN-1756 @BDBN-2685 @BDBN-2686 @BDBN-2187 @BDBN-1684 @BDBN-1685 @BDBN-1758 @BDBN-2687 @BDBN-4001 @BDBN-1759 @BDBN-2690 @BDBN-2691 @BDBN-4854
Feature: Check Dispute a Charge With Pre Selected Transaction Post Sign In for Edit Flow

  Scenario: Launch and Verify Transaction Details Page for Edit Flow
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

  #Alternate Flow With Editing Data Start

  @DC00024
  Scenario: Check Dispute a Charge Edit Flow With Cancelled Charge Option Selected And Then Switched To Service Never Received Option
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
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Edit Button
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Form Data Still Persists
    And User Initiate Dispute a Charge With "Service Never Received" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @DC00025
  Scenario: Check Dispute a Charge Edit Flow With Service Never Received Option Selected And Then Switched To Double Charged Option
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
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Edit Button
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Form Data Still Persists
    And User Initiate Dispute a Charge With "Double Charged" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @DC00026
  Scenario: Check Dispute a Charge Edit Flow With Double Charged Option Selected And Then Switched To Charged Wrong Amount Option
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
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Edit Button
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Form Data Still Persists
    And User Initiate Dispute a Charge With "Charged Wrong Amount" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @DC00027
  Scenario: Check Dispute a Charge Edit Flow With Charged Wrong Amount Option Selected And Then Switched To Never Received Refund Option
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Charged Wrong Amount" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Edit Button
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Form Data Still Persists
    And User Initiate Dispute a Charge With "Never Received Refund" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @DC00028
  Scenario: Check Dispute a Charge Edit Flow With Never Received Refund Option Selected And Then Switched To Did Not Authorize Transaction Option
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Never Received Refund" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Edit Button
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Form Data Still Persists
    And User Initiate Dispute a Charge With "Did Not Authorize Transaction" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @DC00029
  Scenario: Check Dispute a Charge Edit Flow With Did Not Authorize Transaction Option Selected And Then Switched To Other Reason Option
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Did Not Authorize Transaction" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Edit Button
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Form Data Still Persists
    And User Initiate Dispute a Charge With "Other Reason" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  @DC00030
  Scenario: Check Dispute a Charge Edit Flow With Other Reason Option Selected And Then Switched To Cancelled Charge Option
    Given Dispute a Charge Takeover Is Not Opened
    And User is on Credit Card Transaction Details Page
    When User Click on Dispute Transaction Button on Credit Card Transaction Details Page
    And Verify Dispute Credit Card Transaction Modal Opened
    And User Click on Primary Button on Dispute Credit Card Transaction Modal
    And Verify Dispute a Charge Takeover Opened
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    #And Verify Dispute a Charge Form Initial View
    Then User Initiate Dispute a Charge With "Other Reason" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Edit Button
    And User is on Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Takeover on Step "1"
    And Verify Dispute a Charge Form Data Still Persists
    And User Initiate Dispute a Charge With "Cancelled Charge" Option Selected
    And Verify Dispute a Charge Form Components
    And User Enters Valid Data to Dispute a Charge Form
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Takeover on Step "2"
    And Verify Dispute a Charge Details Based on Data Provided by User
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Takeover on Step "3"
    And Verify Dispute a Charge Confirmation Details
    And User Click on Dispute a Charge Takeover Primary Button
    And User is on Credit Card Transaction Details Page

  #Alternate Flow With Editing Data End