@Web-Regression-EditYourInformation-InLineError @BDBN-8651
Feature: Edit Your Information Occupation InLineError

  Scenario: Pre-Condition - BOS API - Init Profile View
    Given BOS - Sign In : Verify Credential and Authenticate
    And BOS - Get Profile Info - Success message

  @EPIO003
  Scenario: Verify In Line Mandatory Error validations for Step 1
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Wait For Account Summary Screen to Load
    And User Click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    And Navigate to Edit Your Information takeOver page
    Then Verify Your Info Takeover Opened
    And User is on Your Info Takeover on Step "1"
    And Verify Your Info Takeover on Step "1"
    And Verify All the labels and content on Your Info Step "1"
    And User Selects "EmploymentStatus" as Select One
    And Verify Mandatory Error InLine Error on Employment Status dropdown
    And User Selects Valid Employment Status Not Unemployed
    And User Selects "Occupation" as Select One
    Then User Click on Your Info Takeover Primary Button on Step "1"
    And Verify Mandatory Error InLine Error on Occupation dropdown
    And User Selects Valid Occupation from API Response
    And User Selects "Position" as Select One
    Then User Click on Your Info Takeover Primary Button on Step "1"
    And Verify Mandatory Error InLine Error on Position dropdown
    And User Selects Valid Position from API Response
    Then User Click on Your Info Takeover Primary Button on Step "1"
    And Verify Mandatory Error InLine Error on OccupationDetail
    Then User Click on Your Info Takeover Exit Button on Step "1"
    And User Click on Your Info Confirm Cancellation Leave Button on Step "1"

 @EPIO004
 Scenario: Verify In Line Error  for Occupation Details TextBox Step 1 Scenario 1
   Given Your Info Takeover Is Not Opened
   #And Verify Profile Sub-section on My Profile landing page
   #And Navigate to Profile page
   And Navigate to Edit Your Information takeOver page
   Then Verify Your Info Takeover Opened
   And User is on Your Info Takeover on Step "1"
   And Verify Your Info Takeover on Step "1"
   And Verify All the labels and content on Your Info Step "1"
   #Minimum length In-Line Error Check
   And User Enter Occupation Details as "Po"
   Then User Click on Your Info Takeover Primary Button on Step "1"
   #Repeated Value In-Line Error Check
   And User Enter Occupation Details as Same as Selected Occupation DrpDwn
   Then User Click on Your Info Takeover Primary Button on Step "1"
   And Verify OccupationDetail InLine Error repeat the value selected from occupation DrpDown
   Then User Click on Your Info Takeover Exit Button on Step "1"
   And User Click on Your Info Confirm Cancellation Leave Button on Step "1"

 @EPIO005
 Scenario: Verify In Line Error  for Occupation Details TextBox Step 1 Scenario 2
   Given Your Info Takeover Is Not Opened
   #And Verify Profile Sub-section on My Profile landing page
   #And Navigate to Profile page
   And Navigate to Edit Your Information takeOver page
   Then Verify Your Info Takeover Opened
   And User is on Your Info Takeover on Step "1"
   And Verify Your Info Takeover on Step "1"
   #Must not repeat a Single Character In-Line Error Check
   And User Enter Repeated Characters in Occupation Details
   And User Click on Your Info Takeover Primary Button on Step "1"
   And Verify OccupationDetail InLine Error not repeat single Character
   #Only alpha allowed In-Line Error Check
   And User Enter all combination Characters in Occupation Details
   And User Click on Your Info Takeover Primary Button on Step "1"
   And Verify OccupationDetail InLine Error Includes Only Letters
   Then User Click on Your Info Takeover Exit Button on Step "1"
   And User Click on Your Info Confirm Cancellation Leave Button on Step "1"

  @EYI004
  Scenario: Verify In Line Error On Your Information Details - Mandatory Inline Error
    Given Your Info Takeover Is Not Opened
    When Navigate to Edit Your Information takeOver page
    Then Verify Your Info Takeover Opened
    And User is on Your Info Takeover on Step "1"
    And Verify Your Info Takeover on Step "1"
    #Missing fields In-Line Error Check
    And Select valid value in "AptType" Dropdown field on Your Information page
    And User Clear "All" Input field on Your Information page
    And Enter valid value in "StreetName" Input field on Your Information page
    And User Clear "Province" Dropdown field on Your Information page
    And User Click on Your Info Takeover Primary Button on Step "1"
    And Verify Mandatory Error InLine Error for Your Info Takeover Page
    And User Click on Your Info Takeover Exit Button on Step "1"
    And User Click on Your Info Confirm Cancellation Leave Button on Step "1"

  @EYI002
  Scenario: Verify In Line Error On Your Information Details - Invalid values Inline Error
    Given Your Info Takeover Is Not Opened
    When Navigate to Edit Your Information takeOver page
    Then Verify Your Info Takeover Opened
    And User is on Your Info Takeover on Step "1"
    And Verify Your Info Takeover on Step "1"
    #Invalid value fields In-Line Error Check
    And Select valid value in "AptType" Dropdown field on Your Information page
    And Enter invalid value in "ALL" Input field on Your Information page
    And User Click on Your Info Takeover Primary Button on Step "1"
    And Verify Invalid Error InLine Error for Your Info Takeover Page
    And User Click on Your Info Takeover Exit Button on Step "1"
    And User Click on Your Info Confirm Cancellation Leave Button on Step "1"

  @EYI004
  Scenario: Verify In Line Error On Your Information Details - StreetName
    Given Your Info Takeover Is Not Opened
    When Navigate to Edit Your Information takeOver page
    Then Verify Your Info Takeover Opened
    And User is on Your Info Takeover on Step "1"
    And Verify Your Info Takeover on Step "1"
    #Missing StreetName field In-Line Error Check
    And Select valid value in "ALL" Dropdown field on Your Information page
    And Enter valid value in "ALL" Input field on Your Information page
    And User Clear "StreetName" Input field on Your Information page
    And User Click on Your Info Takeover Primary Button on Step "1"
    And Verify Mandatory Error InLine Error for StreetName on Your Info Takeover Page
    And User Click on Your Info Takeover Exit Button on Step "1"
    And User Click on Your Info Confirm Cancellation Leave Button on Step "1"

   # card used: 5510 2900 1300 7439