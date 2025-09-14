@CDB-Web-Regression-OSFIPrompt-HappyPath

Feature: BDBN-Web-Regression-Profile-OSFIPrompt-HappyPath

 @OP-0002
Scenario: Login - OSFI Prompt - Click Edit - Fill the Physical Address details on Step 1 - Go to Step 2 - Go to Step 3
 Given Launch app and Verify Home Screen
  When Login customer with card number
  And Click on Edit Button on OSFI Prompt
  Then Verify the new changes introduced by OSFI to the Edit Step 1
  #Clearing input fields of Primary Address section
  And User Clear "StreetName" Input field on Your Information page
  And User Clear "StreetNumber" Input field on Your Information page
  And User Clear "PROVINCE" Dropdown field on Your Information page
  And User Clear "City" Input field on Your Information page
  And User Clear "Postal Code" Input field on Your Information page
  And User Clear "APTTYPE" Dropdown field on Your Information page
  #Clearing input fields in Physical Address accordion
  Then User Select valid value in "APTTYPE" Dropdown field on Physical Address Accordion
  And User Clear "ALL" Input fields in Physical Address Accordion
  And Enter valid value in "ALL" Input fields On Physical Address accordion
  And Enter valid Primary Address details on Edit Page Step 1
  #Going to Edit your info Step 2 and verifying OSFI changes
  Then User Click on Your Info Takeover Primary Button on Step "1"
  And User is on Your Info Takeover on Step "2"
  And Verify the OSFI Content on Step "2"
  #Going to Edit your info Step 3 and verifying OSFI changes
  Then User Click on Your Info Takeover Primary Button on Step "2"
  And User is on Your Info Takeover on Step "3"
  Then Verify the OSFI Content on Step "3"
  And User Click on Your Info Takeover Primary Button on Step "3"