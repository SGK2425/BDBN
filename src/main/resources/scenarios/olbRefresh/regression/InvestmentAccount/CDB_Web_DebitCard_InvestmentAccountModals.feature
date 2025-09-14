@Web-Regression-InvestmentAccountModalPage @BDBN-1592 @BDBN-1596
Feature: Verify Investment Account Modal page


  Scenario: Pre Requisite - Verify Credential - Get Status code using API
    Given BOS - Sign In : Verify Credential and Authenticate

  @IALC-0001
  Scenario:  Login and verify BMO Smartfolio investment account (Labels, CopyText, Field validations, Password Mask/Unmask)
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Wait For Account Summary Screen to Load
    And User Click on BMO SmartFolio Account to Select on Account Summary Page
      And Verify Investment account modal is opened
      And Verify text and labels on Modal page for BMO Smartfolio account
      And User clicked Close button on Investment account modal page

  @IALC-0002
  Scenario:  Login and verify BMO Smartfolio investment account with Update password (Labels, CopyText, Field validations, Password Mask/Unmask)
    Given Check if Investment account Modal is opened
    When User Click on BMO SmartFolio Account with Update password on Account Summary Page
    Then Verify Update password Investment account modal is opened
    And Verify text and labels on Modal page for BMO Smartfolio account with update password
    And User clicked Close button on Update Password Investment account modal page

  @IALC-0001
  Scenario:  Login and verify BMO NesbittBurns investment account (Labels, CopyText, Field validations, Password Mask/Unmask)
    Given Check if Update Password Investment account Modal is opened
    When User Click on BMO NesbittBurns Account to Select on Account Summary Page
    Then Verify Investment account modal is opened
    And Verify text and labels on Modal page for BMO Nesbitt Burns account
    And User clicked Close button on Investment account modal page

  @IALC-0002
  Scenario:  Login and verify BMO NesbittBurns investment account with Update password (Labels, CopyText, Field validations, Password Mask/Unmask)
    Given Check if Investment account Modal is opened
    When User Click on BMO NesbittBurns Account with Update password to Select on Account Summary Page
    Then Verify Update password Investment account modal is opened
    And Verify text and labels on Modal page for BMO Nesbitt Burns account with update password
    And User clicked Close button on Update Password Investment account modal page

  @IALC-0001
  Scenario:  Login and verify BMO Investorline investment account (Labels, CopyText, Field validations, Password Mask/Unmask)
    Given Check if Update Password Investment account Modal is opened
    When User Click on BMO InvestorLine Account to Select on Account Summary Page
    Then Verify Investment account modal is opened
    And Verify text and labels on Modal page for BMO Investorline account
    And User clicked Close button on Investment account modal page

  @IALC-0002
  Scenario:  Login and verify BMO Investorline investment account with Update password (Labels, CopyText, Field validations, Password Mask/Unmask)
    Given Check if Investment account Modal is opened
    When User Click on BMO InvestorLine Account with Update password to Select on Account Summary Page
    Then Verify Update password Investment account modal is opened
    And Verify text and labels on Modal page for BMO Investorline account with update password
    And User clicked Close button on Update Password Investment account modal page

#=================Notes======================
# 5007660011004747 Debit card needs to use
