@CDB-Web-Regression-OSFI-Prompt  @BDBN-1952 @BDBN-4901

Feature: BDBN-Web-Regression-Profile-OSFI Prompt

# This script will check the initial contents of 1.4 OSFI Prompt
  @OP-0001
  Scenario: Initial View of 1.4 OSFI Prompt
    Given Launch app and Verify Home Screen
    When Login customer with card number
    And Check the Content of OSFI Prompt
    And Check for the Error Banners on the OSFI Prompt
    Then Check whether the OSFI Prompt is Standard or Access Restrict
