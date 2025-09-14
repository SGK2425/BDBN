@CDB-Web-Regression-OSFIAddressPrompt-HappyPath @BDBN-10786

Feature: BDBN-Web-Regression-Profile-OSFIAddressPrompt-HappyPath
    #This script validates E2E physical address update on Standalone page
    #when user comes from 5.2 prompt
 @OAP-0001
Scenario: Login - 5.2 Address Prompt - Physical Address Standalone E2E
  Given Launch app and Verify Home Screen
  When Login customer with card number
  And Check the Content of 5.2 OSFI Prompt
  And Click on Yes it's Right on 5.2 OSFI Prompt
  And Click on Add Physical Address button on Yes It's right screen
  And User is on Physical Address Takeover on Step "1"
  And User Enters And Validate Data to Physical Address take over form Step "1"
  And User Click on Physical Address Takeover Primary Button on Step "1"
  And User is on Physical Address Takeover on Step "2"
  And Verify Physical Address Takeover on Step "2"
  And User Enters And Validate Data to Physical Address take over form Step "2"
  And User Click on Physical Address Takeover Primary Button on Step "2"
  And User is on Physical Address Takeover on Step "3"
  And Verify Physical Address Takeover on Step "3"
  And User Enters And Validate Data to Physical Address take over form Step "3"
  And User Click on Physical Address Takeover Primary Button on Step "3"
   And BOS - Sign In : Verify Credential and Authenticate
   And BOS - Get Profile Info - Success message
   Then Verify Physical address on My Profile page