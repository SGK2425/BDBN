@CDB-Web-Regression-OSFIStandaloneErr @BDBN-10786

Feature: CDB-Web-Regression-OSFI-AddressPrompt-PhysicalAddressStandalone-ErrorValidations

    #This script will check the  error validations on physical address standalone page
    # when user comes from 5.2 prompt.
  @OAPE-0001
  Scenario: Login - 5.2 Address Prompt - Verify the mandatory inline error validations on Physical Address Standalone
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Check the Content of 5.2 OSFI Prompt
    And Click on Yes it's Right on 5.2 OSFI Prompt
    And Click on Add Physical Address button on Yes It's right screen
      #Verify inline errors when fields are blank
    And User Click on Physical Address Takeover Primary Button on Step "1"
    And Verify Inline errors on Physical Address take over

    #This script validates Top notification error on physical address standalone page
    #when user comes from 5.2 prompt
  @OAPE-0002
  Scenario: Login - 5.2 Address Prompt - Verify the top error notification on Physical Address Standalone
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Check the Content of 5.2 OSFI Prompt
    And Click on Yes it's Right on 5.2 OSFI Prompt
    And Click on Add Physical Address button on Yes It's right screen
    And User Enters And Validate Data to Physical Address take over form Step "1"
    #Verify Top notification error when prohibited value is entered on StreetName field
    And User Enters Prohibited Value for "StreetName" field on Physical Address take over
    And User Click on Physical Address Takeover Primary Button on Step "1"
    And Verify The Top Notification Error Banner
    #Clear prohibited value and enter valid value in StreetName
    And User Clear "StreetName" Input field on Physical Address take over
    #Verify Top notification error when prohibited value is entered on StreetNumber field
    And User Enters Prohibited Value for "StreetNumber" field on Physical Address take over
    And User Click on Physical Address Takeover Primary Button on Step "1"
    And Verify The Top Notification Error Banner
    #Clear prohibited value and enter valid value in StreetAddress
    And User Clear "StreetNumber" Input field on Physical Address take over
    #Verify Top notification error when prohibited value is entered on City field
    And User Enters Prohibited Value for "City" field on Physical Address take over
    And User Click on Physical Address Takeover Primary Button on Step "1"
    And Verify The Top Notification Error Banner
    #Clear prohibited value and enter valid value in City field
    And User Clear "City" Input field on Physical Address take over
    #Verify Top notification error when prohibited value is entered on Other Description field
    And User Enters Prohibited Value for "OtherDescription" field on Physical Address take over
    And User Click on Physical Address Takeover Primary Button on Step "1"
    And Verify The Top Notification Error Banner
    #Clear prohibited value and enter valid value in Other Description field
    And User Clear "OtherDescription" Input field on Physical Address take over
    #Verify Top notification error when prohibited value is entered on Apt Type field
    And User Enters Prohibited Value for "APTNUMBER" field on Physical Address take over
    And User Click on Physical Address Takeover Primary Button on Step "1"
    And Verify The Top Notification Error Banner


    #This script validates inline error on physical address standalone page
    #when user comes from 5.2 prompt and enters invalid data
  @OAPE-0003
  Scenario: Login - 5.2 Address Prompt - Verify the invalid inline error validations on Physical Address Standalone
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Check the Content of 5.2 OSFI Prompt
    And Click on Yes it's Right on 5.2 OSFI Prompt
    And Click on Add Physical Address button on Yes It's right screen
    And User is on Physical Address Takeover on Step "1"
      #Verify inline errors when fields are blank
    And User Enters Invalid Data on Physical Address Takeover
    And Verify Invalid Inline Errors on Physical Address Takeover