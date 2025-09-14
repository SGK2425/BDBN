#@BDBN-1683 @BDBN-1753 @BDBN-2665 @BDBN-2677 @BDBN-1754 @BDBN-2678 @BDBN-2679 @BDBN-1755 @BDBN-2683 @BDBN-2684 @BDBN-3996 @BDBN-3998 @BDBN-3999 @BDBN-1755 @BDBN-2683 @BDBN-2684 @BDBN-1497 @BDBN-4104 @BDBN-3997 @BDBN-4000 @BDBN-4001 @BDBN-4002 @BDBN-1756 @BDBN-2685 @BDBN-2686 @BDBN-2187 @BDBN-1684 @BDBN-1685 @BDBN-1758 @BDBN-2687 @BDBN-4001 @BDBN-1759 @BDBN-2690 @BDBN-2691 @BDBN-4854
#Feature: Check Dispute a Charge Post Sign In
#
#  Scenario: Launch and Verify Navigation to Account Hub Account Options Page
#    Given Launch app and Verify Home Screen
#    When Login customer with card number
#    And Wait For Account Summary Screen to Load
#    Then User Click on Account Type Credit Card
#    And Wait For Account Details Screen to Load
#    Then User Click on Account Options Tab
#    And Verify Account Options Tab Title
#    And User is on Manage Account Hub Account Options Page
#
#  #Happy Flow Start
#
#  @DC00001
#  Scenario: Check Dispute a Charge Flow With Cancelled Charge Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    Then User Initiate Dispute a Charge With "Cancelled Charge" Option Selected
#    And Verify Dispute a Charge Form Components
#    And User Enters Valid Data to Dispute a Charge Form
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Details Based on Data Provided by User
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Confirmation Details
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00002
#  Scenario: Check Dispute a Charge Flow With Service Never Received Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    Then User Initiate Dispute a Charge With "Service Never Received" Option Selected
#    And Verify Dispute a Charge Form Components
#    And User Enters Valid Data to Dispute a Charge Form
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Details Based on Data Provided by User
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Confirmation Details
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00003
#  Scenario: Check Dispute a Charge Flow With Double Charged Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    Then User Initiate Dispute a Charge With "Double Charged" Option Selected
#    And Verify Dispute a Charge Form Components
#    And User Enters Valid Data to Dispute a Charge Form
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Details Based on Data Provided by User
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Confirmation Details
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00004
#  Scenario: Check Dispute a Charge Flow With Charged Wrong Amount Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    Then User Initiate Dispute a Charge With "Charged Wrong Amount" Option Selected
#    And Verify Dispute a Charge Form Components
#    And User Enters Valid Data to Dispute a Charge Form
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Details Based on Data Provided by User
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Confirmation Details
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00005
#  Scenario: Check Dispute a Charge Flow With Never Received Refund Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    Then User Initiate Dispute a Charge With "Never Received Refund" Option Selected
#    And Verify Dispute a Charge Form Components
#    And User Enters Valid Data to Dispute a Charge Form
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Details Based on Data Provided by User
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Confirmation Details
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00006
#  Scenario: Check Dispute a Charge Flow With Did Not Authorize Transaction Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    Then User Initiate Dispute a Charge With "Did Not Authorize Transaction" Option Selected
#    And Verify Dispute a Charge Form Components
#    And User Enters Valid Data to Dispute a Charge Form
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Details Based on Data Provided by User
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Confirmation Details
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00007
#  Scenario: Check Dispute a Charge Flow With Other Reason Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    Then User Initiate Dispute a Charge With "Other Reason" Option Selected
#    And Verify Dispute a Charge Form Components
#    And User Enters Valid Data to Dispute a Charge Form
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Takeover on Step "2"
#    And Verify Dispute a Charge Details Based on Data Provided by User
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Takeover on Step "3"
#    And Verify Dispute a Charge Confirmation Details
#    And User Click on Dispute a Charge Takeover Primary Button
#    And User is on Manage Account Hub Account Options Page
#
#  #Happy Flow End
#
#  #Required Field Validations Start
#
#  @DC00008
#  Scenario: Check Required Field Validations For Dispute a Charge Common Fields
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    And User Click on Dispute a Charge Takeover Primary Button
#    Then Verify Dispute a Charge Common Required Field Validation
#    And User Click on Dispute a Charge Takeover Exit Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00009
#  Scenario: Check Required Field Validations For Cancelled Charge Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    And User Initiate Dispute a Charge With "Cancelled Charge" Option Selected
#    And User Click on Dispute a Charge Takeover Primary Button
#    Then Verify Dispute a Charge Required Field Validation
#    And User Click on Dispute a Charge Takeover Exit Button
#    And User Click on Dispute a Charge Confirm Cancellation Leave Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00010
#  Scenario: Check Required Field Validations For Service Never Received Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    And User Initiate Dispute a Charge With "Service Never Received" Option Selected
#    And User Click on Dispute a Charge Takeover Primary Button
#    Then Verify Dispute a Charge Required Field Validation
#    And User Click on Dispute a Charge Takeover Exit Button
#    And User Click on Dispute a Charge Confirm Cancellation Leave Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00011
#  Scenario: Check Required Field Validations For Double Charged Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    And User Initiate Dispute a Charge With "Double Charged" Option Selected
#    And User Click on Dispute a Charge Takeover Primary Button
#    Then Verify Dispute a Charge Required Field Validation
#    And User Click on Dispute a Charge Takeover Exit Button
#    And User Click on Dispute a Charge Confirm Cancellation Leave Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00012
#  Scenario: Check Required Field Validations For Charged Wrong Amount Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    And User Initiate Dispute a Charge With "Charged Wrong Amount" Option Selected
#    And User Click on Dispute a Charge Takeover Primary Button
#    Then Verify Dispute a Charge Required Field Validation
#    And User Click on Dispute a Charge Takeover Exit Button
#    And User Click on Dispute a Charge Confirm Cancellation Leave Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00013
#  Scenario: Check Required Field Validations For Never Received Refund Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    And User Initiate Dispute a Charge With "Never Received Refund" Option Selected
#    And User Click on Dispute a Charge Takeover Primary Button
#    Then Verify Dispute a Charge Required Field Validation
#    And User Click on Dispute a Charge Takeover Exit Button
#    And User Click on Dispute a Charge Confirm Cancellation Leave Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00014
#  Scenario: Check Required Field Validations For Did Not Authorize Transaction Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    And User Initiate Dispute a Charge With "Did Not Authorize Transaction" Option Selected
#    And User Click on Dispute a Charge Takeover Primary Button
#    Then Verify Dispute a Charge Required Field Validation
#    And User Click on Dispute a Charge Takeover Exit Button
#    And User Click on Dispute a Charge Confirm Cancellation Leave Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00015
#  Scenario: Check Required Field Validations For Other Reason Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    And User Initiate Dispute a Charge With "Other Reason" Option Selected
#    And User Click on Dispute a Charge Takeover Primary Button
#    Then Verify Dispute a Charge Required Field Validation
#    And User Click on Dispute a Charge Takeover Exit Button
#    And User Click on Dispute a Charge Confirm Cancellation Leave Button
#    And User is on Manage Account Hub Account Options Page
#
#  #Required Field Validations End
#
#  #Format Field Validations Start
#
#  @DC00016
#  Scenario: Check Format Field Validations For Dispute a Charge Common Fields
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    And User Click on Dispute a Charge Takeover Primary Button
#    Then Verify Dispute a Charge Common Format Field Validation
#    And User Click on Dispute a Charge Takeover Exit Button
#    And User is on Manage Account Hub Account Options Page
#
#  @DC00017
#  Scenario: Check Format Field Validations For Cancelled Charge Option Selected
#    Given Dispute a Charge Takeover Is Not Opened
#    And User is on Manage Account Hub Account Options Page
#    When User Click on Dispute a Charge Card From Account Services Hub Page
#    And Verify Dispute a Charge Takeover Opened
#    And User is on Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Takeover on Step "1"
#    And Verify Dispute a Charge Form Initial View
#    And User Initiate Dispute a Charge With "Cancelled Charge" Option Selected
#    And User Click on Dispute a Charge Takeover Primary Button
#    Then Verify Dispute a Charge Format Field Validation
#    And User Click on Dispute a Charge Takeover Exit Button
#    And User Click on Dispute a Charge Confirm Cancellation Leave Button
#    And User is on Manage Account Hub Account Options Page
#
#  #Format Field Validations End