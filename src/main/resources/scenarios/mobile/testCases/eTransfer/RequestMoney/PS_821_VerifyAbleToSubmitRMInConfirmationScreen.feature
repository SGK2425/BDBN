@RequestMoney @PS-821
Feature: PS-821 - Confirmation Screen

  @PS-2580
  Scenario: PS-2580 verify user able to send Request Money by selecting All Done Button
    Given I launch application by name "BMO"
    When Login with a "DMC_RETAIL_NO" card
      And Select Request Money from eTransfer Menu and wait for Contacts to load
      And Select a Contact by Index "2"
      And Enter amount "22.12" in Request Money form
      And Navigate to select an Account screen
      And Select a Account by Index "1" from Request Money Account list
      And Enter message "Request For Money via Prod Lane Testing Automation Script .... because you are special. Please do not fulfill" in Request Money form
      And Select Continue Button on Request Money Form
      And Verify Request Money Details in Verification Page
    Then Verify Confirmation Screen Content and Select All done Button

  @PS-2581
  Scenario: PS-2581 Verify user able to send Request Money by selecting Send Another Button
    Given I launch application by name "BMO"
    When Login with a "Retail" card
      And Select Request Money from eTransfer Menu and wait for Contacts to load
      And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
      And Enter amount "22.12" in Request Money form
      And Navigate to select an Account screen
      And Select a Account by Index "1" from Request Money Account list
      And Enter message "Can You Send me a Money" in Request Money form
      And Select Continue Button on Request Money Form
      And Verify Request Money Details in Verification Page
    Then Verify Confirmation Screen Content and Select Send Another Request Button

  @PS-2582
  Scenario: PS-2582 Verify user able to see Max Request Message And Select May Be Later Button
    Given I launch application by name "BMO"
    When Login with a "Retail" card
      And Select Request Money from eTransfer Menu and wait for Contacts to load
    And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
      And Navigate to select an Account screen
      And Select a Account Randomly from Request Money Screen Account List
      And Enter message "Request For Money via Prod Lane Testing Automation Script" in Request Money form
    And Enter amount "22.12" in Request Money form
      And Select Continue Button on Request Money Form
      And Verify Request Money Details in Verification Page
    Then Verify Confirmation Screen Content and Select May Be Later Button

  @PS-2583
  Scenario: PS-2583 Verify user able to see Max Request Message And Select View Request Button
    Given I launch application by name "BMO"
    When Login with a "Retail" card
      And Select Request Money from eTransfer Menu and wait for Contacts to load
    And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
      And Navigate to select an Account screen
      And Select a Account Randomly from Request Money Screen Account List
      And Enter message "Request For Money via Prod Lane Testing Automation Script" in Request Money form
    And Enter amount "22.12" in Request Money form
      And Select Continue Button on Request Money Form
      And Verify Request Money Details in Verification Page
    Then Verify Confirmation Screen Content and Select view Request Button

  @PS-2584
  Scenario: PS-2584 Verify user able to see Blocked Request Message And Select Send New Request Button
    Given I launch application by name "BMO"
    When Login with a "Retail" card
      And Select Request Money from eTransfer Menu and wait for Contacts to load
      And Select contact by Name "block paysomebody.block@gmail.com" from Request Money Contacts list
      And Navigate to select an Account screen
      And Select a Account Randomly from Request Money Screen Account List
      And Enter message "Request For Money via Prod Lane Testing Automation Script" in Request Money form
    And Enter amount "22.12" in Request Money form
      And Select Continue Button on Request Money Form
      And Verify Request Money Details in Verification Page
    Then Verify Confirmation Screen Content and Select Send New Request Button

  @PS-2585
  Scenario: PS-2585 Verify user able to see Blocked Request Message And Not Now Button
    Given I launch application by name "BMO"
    When Login with a "Retail" card
      And Select Request Money from eTransfer Menu and wait for Contacts to load
      And Select contact by Name "block paysomebody.block@gmail.com" from Request Money Contacts list
      And Navigate to select an Account screen
      And Select a Account Randomly from Request Money Screen Account List
      And Enter message "Request For Money via Prod Lane Testing Automation Script" in Request Money form
    And Enter amount "22.12" in Request Money form
      And Select Continue Button on Request Money Form
      And Verify Request Money Details in Verification Page
    Then Verify Confirmation Screen Content and Select Not Now Request Button