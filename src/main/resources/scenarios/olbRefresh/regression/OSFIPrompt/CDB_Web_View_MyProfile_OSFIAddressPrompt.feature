@CDB-Web-Regression-OSFI-AddressPrompt @BDBN-1953 @BDBN-2304 @BDBN-2305

Feature: CDB-Web-Regression-OSFI-AddressPrompt
    #This script will check the Initial Content of OSFI 5.2 Address Prompt

  @OAP-0001
  Scenario: Login - 5.2 Address Prompt - Check the Content of Address Prompt
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Check the Content of 5.2 OSFI Prompt
    Then Click on Yes it's Right on 5.2 OSFI Prompt
    And Check the Content on Yes it's Right Screen of 5.2 OSFI Prompt
    And Click on Back button of Yes it's Right Screen of 5.2 OSFI Prompt
    Then Click on No it's Not Button on 5.2 OSFI Prompt
    And Check the Content on No it's Not Screen of 5.2 OSFI Prompt


  @OAP-0002
  Scenario: Login - 5.2 Address Prompt - address validation
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Check the Content of 5.2 OSFI Prompt
    Then Click on No it's Not Button on 5.2 OSFI Prompt
    And  Click on the UpdateInfo button for Your Information address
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