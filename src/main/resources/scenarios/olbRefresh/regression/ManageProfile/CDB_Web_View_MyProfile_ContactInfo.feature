@Web-Regression-Profile-ContactInfoOLD @BDBN-1946 @BDBN-1984 @BDBN-1945
Feature: BDBN - Web - Regression - Manage Profile - Contact Info

  @MPCI-0001 @MPLP-0001
  Scenario: Login MyProfile - View Contact Information (Happy path with all Information)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
    Then Verify Title of My Profile page
    And Verify Profile Sub-section on My Profile landing page
    And Navigate to Profile page
    And Verify Contact Info section of My Profile page

  @VPI-0001
  Scenario: Verify employment details on My Profile page
    Given Verify Employment Details on My Profile page

# Card 5510290013015085
#TODO: As of now not using, Will delete later on.