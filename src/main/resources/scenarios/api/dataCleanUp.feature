Feature: Data cleanup all cards

  @DataClean-ResetPassword
  Scenario: Unlock/Reset Password for bad cards
    Given Data cleanup all cards

  @DataClean-OSFIPromptSkipper
  Scenario: Automatic OSFI prompt removal
    Given Skip OSFI Prompts

    # When running this test case, we should set -Dresolution="1280x4096" in the system variable
    # so that the screenshot is easier to show all the cards information
    # screenshot will be saved under /BDBN-Automation/loginImage/ folder with subfolders badcard and goodcard,
    # an excel file card_status.xlxs will be generated as well to store the card status
    # it has card number, Login Success message and error message as well as ECIF and OCIFIDs

  @DataClean-CheckBadCard
  Scenario: Automatic Check Bad Card
    Given Check card and take screenshot