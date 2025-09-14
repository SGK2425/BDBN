@Web-Regression-MessageCentreSend @BDBN-9717 @BDBN-8633 @BDBN-7666 @BDBN-9622 @BDBN-10070 @BDBN-11252

#MCSM stands for MessageCentreSendMessage
Feature: Check Send Message in Message Centre Post Sign In

  #Happy Flow Start

  @MCSM0001
  Scenario: Launch and Verify Message Centre Navigation to Send Message
    Given Launch app and Verify Home Screen
    And Login customer with card number
    And Wait For Account Summary Screen to Load
    When User Navigate to Message Centre from Header
    And Message Centre HUB is Opened
    Then User Click on Send Message Button on Message Centre HUB
    And Send Message Form has Opened in Message Centre

  @MCSM0002
  Scenario: User Send a Message from Send Message Form in Message Centre
    Given Send Message Form has Opened in Message Centre
    When User Enters Valid Data to Send Message Form
    Then User Click on Send Message Form Primary Button
    And Message Centre HUB is Opened
    And Verify Sent Message Reference Number on Message Centre HUB

  #Happy Flow End

  #Field Validations Start

  @MCSM0003
  Scenario: Check Field Validations For Send Message Form in Message Centre
    Given Message Centre HUB is Opened
    When User Click on Send Message Button on Message Centre HUB
    And Send Message Form has Opened in Message Centre
    And User Click on Send Message Form Primary Button
    Then Verify Send Message Form Required Field Validation in Message Centre
    And Verify Send Message Form Format Field Validation in Message Centre
    And User Click on Send Message Form Exit Button
    And Verify Send Message Form Confirm Cancellation Components
    And User Click on Send Message Form Confirm Cancellation Leave Button
    And Message Centre HUB is Opened

  #Field Validations End

  #Alternate Cancel Flow Start

  @MCSM0004
  Scenario: User Cancel Send a Message From Without Entering Data
    Given Message Centre HUB is Opened
    When User Click on Send Message Button on Message Centre HUB
    And Send Message Form has Opened in Message Centre
    Then User Click on Send Message Form Exit Button
    And Message Centre HUB is Opened

  #Alternate Cancel Flow Start

  #Alternate Send Message Error Screen Flow Start

  # No more required
#  @MCSM0005
#  Scenario: Check Send Message Error Screen on Send Message Form
#    Given Message Centre HUB is Opened
#    And User Click on Send Message Button on Message Centre HUB
#    And Send Message Form has Opened in Message Centre
#    When User Enters Malicious Data to Send Message Form
#    And User Click on Send Message Form Primary Button
#    Then Verify Send Message Error Screen on Send Message Form
#    And User Click on Back to Message Centre Link
#    And Send Message Form has Opened in Message Centre
#    And User Click on Send Message Form Exit Button
#    And Verify Send Message Form Confirm Cancellation Components
#    And User Click on Send Message Form Confirm Cancellation Leave Button
#    And Message Centre HUB is Opened

  #Alternate Send Message Error Screen Flow End