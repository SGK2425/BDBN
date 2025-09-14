@Web-Regression-ContextHelpBeforeSignIn
Feature: Help Center Validation

  @CH001
  Scenario: Initial View
    Given Launch app and Verify Home Screen
    When Click on Help centre icon
    Then Verify Help centre content


  @CH001
  Scenario: Verify Frequently asked Questions Link
    When Select on Frequently asked Questions link
    And Verify Frequently Asked Questions Title
    When Enter Frequent Question on Online banking
    Then Verify Answer for the frequent question shows
    Then Navigate back to Help center modal


  @CH001
  Scenario: Verify Started Demo Link
    When Click on Started Demo link
    Then Verify Digitals demos



#  @CH001
#  Scenario: Toggle Off Contextual Help
#    When Toggle Off Contextual Help
#    Given Launch app and Verify Home Screen
#    Then Demo Link will not be displayed
# [2:06 p.m.] Bujokas, Michael
#this is normally only run if feature is going to prod but has bugs. it will be toggled off
#
#[2:06 p.m.] Bujokas, Michael
#in our case, we can ignore that step
# like 1
