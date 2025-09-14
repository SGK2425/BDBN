#@Web-Regression-InvestInTFSAFT @BDBN-2439 @BDBN-5629 @BDBN-5579 @BDBN-5334 @BDBN-5357 @BDBN-5821 @BDBN-5743 @BDBN-5121 @BDBN-5122
#
#Feature: Check Invest in TFSA Post Sign In for First Time Investment
#
# Scenario: Pre-Condition - CHS - Retrieve and Update Party
#   Given CHS - Update Parties - AddressInfo

#  #Happy Flow Start
#
#  Scenario: Launch and Verify Invest in TFSA Link for First Time Investment
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    Then User Click on Invest in TFSA Takeover Exit Button on Step "0"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1002
#  Scenario: Check Invest in TFSA Step 0 Content When User Confirms that He Will be the Only One Using this Account as "True"
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    Then Verify the Content on Invest in TFSA Takeover Initial Step
#    And User Click on Invest in TFSA Takeover Exit Button on Step "0"
#    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "0"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1003
#  Scenario: Check Invest in TFSA Step 0 Content When User Confirms that He Will be the Only One Using this Account as "False"
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "False"
#    Then Verify the Content on Invest in TFSA Takeover Initial Step
#    And User Click on Invest in TFSA Takeover Exit Button on Step "0"
#    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "0"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1004
#  Scenario: Check Invest in TFSA Flow
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Form Initial View
#    Then User Initiate Invest in TFSA and Has an Existing TFSA "False"
#    And Verify Invest in TFSA Form Components
#    And User Enters Valid Data to Invest in TFSA Form
#    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
#    And User is on Invest in TFSA Takeover on Step "2"
#    And Verify Invest in TFSA Takeover on Step "2"
#    And Verify Invest in TFSA Details Based on Data Provided by User
#    And User Click on Invest in TFSA Takeover Primary Button on Step "2"
#    And User is on Invest in TFSA Takeover on Step "3"
#    And Verify Invest in TFSA Takeover on Step "3"
#    And Verify Invest in TFSA Confirmation Details
#    And User Click on Invest in TFSA Takeover Primary Button on Step "3"
#    And Wait For Account Summary Screen to Load
#
#  #Happy Flow End
#
#  #Required Field Validations Start
#
#  @IITFSA1005
#  Scenario: Check Required Field Validations For Invest in TFSA on Initial View
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    Then Verify Invest in TFSA Required Field Validation on Initial View
#    And User Click on Invest in TFSA Takeover Exit Button on Step "0"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1006
#  Scenario: Check Required Field Validations For Invest in TFSA
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Form Initial View
#    Then User Initiate Invest in TFSA and Has an Existing TFSA "False"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
#    And Verify Invest in TFSA Required Field Validation
#    And User Click on Invest in TFSA Takeover Exit Button on Step "1"
#    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "1"
#    And Wait For Account Summary Screen to Load
#
#  #Required Field Validations End
#
#  #Format Field Validations Start
#
#  @IITFSA1007
#  Scenario: Check Format Field Validations For Invest in TFSA
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Form Initial View
#    Then User Initiate Invest in TFSA and Has an Existing TFSA "False"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
#    And Verify Invest in TFSA Format Field Validation
#    And User Click on Invest in TFSA Takeover Exit Button on Step "1"
#    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "1"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1008
#  Scenario: Check Valid Sin Validations For Invest in TFSA
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Form Initial View
#    Then User Initiate Invest in TFSA and Has an Existing TFSA "False"
#    And Verify Invest in TFSA Form Components
#    And User Enters Valid Data to Invest in TFSA Form
#    And User Enters Invalid SIN to Invest in TFSA Form
#    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
#    And Verify Invest in TFSA Invalid SIN Format Field Validation
#    And User Click on Invest in TFSA Takeover Exit Button on Step "1"
#    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "1"
#    And Wait For Account Summary Screen to Load
#
#  #Format Field Validations Start
#
#  #Alternate Flow With Editing Data Start
#
#  @IITFSA1009
#  Scenario: Check Invest in TFSA Edit Flow
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Form Initial View
#    Then User Initiate Invest in TFSA and Has an Existing TFSA "False"
#    And Verify Invest in TFSA Form Components
#    And User Enters Valid Data to Invest in TFSA Form
#    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
#    And User is on Invest in TFSA Takeover on Step "2"
#    And Verify Invest in TFSA Takeover on Step "2"
#    And Verify Invest in TFSA Details Based on Data Provided by User
#    And User Click on Invest in TFSA Takeover Edit Button
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Form Data Still Persists
#    Then User Initiate Invest in TFSA and Has an Existing TFSA "False"
#    And Verify Invest in TFSA Form Components
#    And User Enters Valid Data to Invest in TFSA Form
#    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
#    And User is on Invest in TFSA Takeover on Step "2"
#    And Verify Invest in TFSA Takeover on Step "2"
#    And Verify Invest in TFSA Details Based on Data Provided by User
#    And User Click on Invest in TFSA Takeover Primary Button on Step "2"
#    And User is on Invest in TFSA Takeover on Step "3"
#    And Verify Invest in TFSA Takeover on Step "3"
#    And Verify Invest in TFSA Confirmation Details
#    And User Click on Invest in TFSA Takeover Primary Button on Step "3"
#    And Wait For Account Summary Screen to Load
#
#  #Alternate Flow With Editing Data End
#
#  #Alternate Flow With Exit Stay/Leave Start
#
#  @IITFSA1010
#  Scenario: Check User Exit Invest in TFSA Takeover Without Entering Data on Step 0
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    Then User Click on Invest in TFSA Takeover Exit Button on Step "0"
#    And Verify Invest in TFSA Confirm Cancellation Components on Step "0"
#    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "0"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1011
#  Scenario: Check User Exit Invest in TFSA Takeover Without Entering Data on Step 1
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    Then User Click on Invest in TFSA Takeover Exit Button on Step "1"
##    And Verify Invest in TFSA Confirm Cancellation Components on Step "1"
##    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "1"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1012
#  Scenario: Check User Exit Invest in TFSA Takeover After Entering Data on Step 1
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Form Initial View
#    Then User Initiate Invest in TFSA and Has an Existing TFSA "False"
#    And User Enters Valid Data to Invest in TFSA Form
#    And User Click on Invest in TFSA Takeover Exit Button on Step "1"
#    And Verify Invest in TFSA Confirm Cancellation Components on Step "1"
#    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "1"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1013
#  Scenario: Check User Exit Invest in TFSA Takeover After Entering Data on Step 2
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Form Initial View
#    Then User Initiate Invest in TFSA and Has an Existing TFSA "False"
#    And User Enters Valid Data to Invest in TFSA Form
#    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
#    And User is on Invest in TFSA Takeover on Step "2"
#    And Verify Invest in TFSA Takeover on Step "2"
#    And Verify Invest in TFSA Details Based on Data Provided by User
#    And User Click on Invest in TFSA Takeover Exit Button on Step "2"
#    And Verify Invest in TFSA Confirm Cancellation Components on Step "2"
#    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "2"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1014
#  Scenario: Check User Stay on Invest in TFSA Takeover
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    Then User Click on Invest in TFSA Takeover Exit Button on Step "0"
#    And Verify Invest in TFSA Confirm Cancellation Components on Step "0"
#    And User Click on Invest in TFSA Confirm Cancellation Stay Button on Step "0"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Form Initial View
#    Then User Initiate Invest in TFSA and Has an Existing TFSA "False"
#    And User Enters Valid Data to Invest in TFSA Form
#    And User Click on Invest in TFSA Takeover Exit Button on Step "1"
#    And Verify Invest in TFSA Confirm Cancellation Components on Step "1"
#    And User Click on Invest in TFSA Confirm Cancellation Stay Button on Step "1"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "1"
#    And User is on Invest in TFSA Takeover on Step "2"
#    And Verify Invest in TFSA Takeover on Step "2"
#    And Verify Invest in TFSA Details Based on Data Provided by User
#    And User Click on Invest in TFSA Takeover Exit Button on Step "2"
#    And Verify Invest in TFSA Confirm Cancellation Components on Step "2"
#    And User Click on Invest in TFSA Confirm Cancellation Stay Button on Step "2"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "2"
#    And User is on Invest in TFSA Takeover on Step "3"
#    And Verify Invest in TFSA Takeover on Step "3"
#    And Verify Invest in TFSA Confirmation Details
#    And User Click on Invest in TFSA Takeover Primary Button on Step "3"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1015
#  Scenario: Check Invest in TFSA Step 0 Navigation Links When User Confirms that He Will be the Only One Using this Account as "True"
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    Then Verify the Navigation Links on Invest in TFSA Takeover Initial Step
#    And User Click on Invest in TFSA Takeover Exit Button on Step "0"
#    And User Click on Invest in TFSA Confirm Cancellation Leave Button on Step "0"
#    And Wait For Account Summary Screen to Load
#
#  @IITFSA1016
#  Scenario: Check User Exit Invest in TFSA Takeover on Step 1 to Update Contact Details
#    Given Launch app and Verify Home Screen
#    And Login customer with card number
#    And Wait For Account Summary Screen to Load
#    When User Click on Invest in TFSA Link on Account Summary Page
#    And Verify Invest in TFSA Takeover Opened
#    And User Confirms that He Will be the Only One Using this Account as "True"
#    And User Click on Invest in TFSA Takeover Primary Button on Step "0"
#    And User is on Invest in TFSA Takeover on Step "1"
#    And Verify Invest in TFSA Takeover on Step "1"
#    Then Verify Update Contact Details Navigation from Invest in TFSA Takeover
#
#  #Alternate Flow With Exit Stay/Leave End