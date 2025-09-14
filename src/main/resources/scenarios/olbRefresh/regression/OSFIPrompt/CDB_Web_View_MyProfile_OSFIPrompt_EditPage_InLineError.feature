@CDB-Web-Regression-OSFIPrompt-EditPage-InLineError  @BDBN-6507 @BDBN-5497 @BDBN-5303 @BDBN-8136 @BDBN-10722

  Feature: Web-Regression-Profile-OSFIPrompt-EditPage-InLineError
 #This script will check the New labels and check for Mandatory Inline errors on Edit Page Step1
    @OPEYI-0001
    Scenario: Login - OSFIPrompt & Click Edit - Check new Labels and Mandatory Inline errors
      Given Launch app and Verify Home Screen
      When Login customer with card number
      And Click on Edit Button on OSFI Prompt
      And Verify the new changes introduced by OSFI to the Edit Step 1
      And User Selects "EmploymentStatus" as Select One
      Then Verify Mandatory Error InLine Error on Employment Status dropdown
      And User Enters EmploymentStatus Details as Full Time
      And User Selects "Occupation" as Select One
      And User Click on Your Info Takeover Primary Button on Step "1"
      Then Verify Mandatory Error InLine Error on Occupation dropdown
      #Clearing the input fields in Contact Info and Primary Address sections
      And Select valid value in "AptType" Dropdown field on Your Information page
      And User Clear "All" Input field on Your Information page
      And User Clear "Province" Dropdown field on Your Information page
      And User Click on Your Info Takeover Primary Button on Step "1"
      Then User Clears Input and Dropdown fields in Rural address and Extra Info Accordion
      #Verifying InLine Errors in Physical Address Accordion
      And User Select valid value in "APTTYPE" Dropdown field on Physical Address Accordion
      And User Clear "ALL" Input fields in Physical Address Accordion
      Then User Clear "Province" Dropdown fields in Physical Address Accordion
      And User Click on Your Info Takeover Primary Button on Step "1"
      And Verify InLine Errors in Physical Address Accordion

      #This script will check for Inline errors for Invalid input on Edit page Step 1
      @OPEYI-0002
      Scenario: Login - OSFIPrompt & Click Edit - Verify Invalid Values Inline Error
        Given Launch app and Verify Home Screen
        When Login customer with card number
        And Click on Edit Button on OSFI Prompt
        And User is on Your Info Takeover on Step "1"
        And Verify the new changes introduced by OSFI to the Edit Step 1
        #Invalid value fields In-Line Error Check for Primary Address fields
        And Select valid value in "AptType" Dropdown field on Your Information page
        And Enter invalid value in "ALL" Input field on Your Information page
        And User Click on Your Info Takeover Primary Button on Step "1"
        And Verify Invalid Error InLine Error for Your Info Takeover Page
        #Clearing All Input and Dropdown fields of Primary Address part
        And User Clear "All" Input field on Your Information page
        And User Clear "All" Dropdown field on Your Information page
        And User Clears Input and Dropdown fields in Rural address and Extra Info Accordion
        #Entering invalid input in Physical Address accordion
        And User Select valid value in "APTTYPE" Dropdown field on Physical Address Accordion
        And User Enter Invalid input in "All" Input fields On Physical Address accordion
        And User Click on Your Info Takeover Primary Button on Step "1"
        And Verify Invalid input InLine Errors for Physical Address Accordion
        And User Click on Your Info Takeover Exit Button on Step "1"
        And User Click on Your Info Confirm Cancellation Leave Button on Step "1"

        #This script will check for Inline errors and top notification banner for Invalid input on Edit page Step 1
        @OPEYI-003
        Scenario: Login - OSFIPrompt - Occupation Details Validation
          Given Launch app and Verify Home Screen
          When Login customer with card number
          And Click on Edit Button on OSFI Prompt
          And User is on Your Info Takeover on Step "1"
          And User Enters EmploymentStatus Details as Full Time
          And User Selects Valid Occupation With OccupationDetails and No Position value
          #Minimum length In-Line Error Check
          And User Enter Occupation Details as "Po"
          And Verify OccupationDetail InLine Error MinimumLength
          #Must not repeat a Single Character In-Line Error Check
          And User Enter Repeated Characters in Occupation Details
          And User Click on Your Info Takeover Primary Button on Step "1"
          And Verify OccupationDetail InLine Error not repeat single Character
          #Prohibited Occupation Detail In-line error and Top Notification Banner
          And User Enter Occupation Details as "Manager"
          And User Click on Your Info Takeover Primary Button on Step "1"
          And Verify Occupation Details Inline Error when Prohibited value entered
          And Verify Top Notification Banner for Prohibited Occupation
          #Only alpha allowed In-Line Error Check
          And User Enter all combination Characters in Occupation Details
          And User Click on Your Info Takeover Primary Button on Step "1"
          And Verify OccupationDetail InLine Error Includes Only Letters
          #Single Repeated Character In-liner error and Top Notification Banner
          And User Enter Occupation Details as "ManagerAAAAAA"
          And User Click on Your Info Takeover Primary Button on Step "1"
          And Verify Occupation Details Inline Error when Single Repeated value entered
          And Verify Top Notification Banner for Single Repeated Occupation