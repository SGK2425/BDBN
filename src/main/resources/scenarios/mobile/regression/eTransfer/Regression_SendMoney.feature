@Regression-SendMoney
Feature: Regression - Send Money Forms / Review / Submit and Cancel Money Transfer via EMT History

  Scenario: Pre-Condition - Ensure EMT Contacts available
    Given CHS - EMT: Get and Save EMT Profile ID
    And CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts

  Scenario: Verify send money form by selecting contact
    Given Launch app and Login with card type "DebitCard" and Navigate to INTERAC eTransfer via More Menu
      And  Select "Send money" from eTransfer landing screen
    Then Verify Contact Screen Content
      And Select a Contact by Index "2"

  Scenario: Verify send money form with values and proceed to review
    Given Enter amount "1.57" in Send Money form
    When Navigate to select an Account screen by Index "1"
      And Enter message "Sending you some money via Automated script... just because you are special" in Send Money form
      And Select and input Security question and navigate back to Send Money Form
      And Select Continue Button on Send Money Form
    Then Wait for Review and Confirm screen to load

  Scenario: Verify send money verification / review screen and proceed to confirmation
    Given Verify Send Money review screen displayed as expected
    When Send Money details displayed on review screen matches with user input on Send Money form
    Then Submit the Review and confirm details

  Scenario: Verify send money confirmation screen with details
    Given Send Money Confirmation screen is displayed
    When Verify details displayed on Send Money confirmation screen are as expected
    Then Select 'All Done' in Send Money Confirmation screen

  Scenario: Verify money transfers sent in History and cancel transfers
    Given Wait for Interac eTransfer landing page is displayed
    When Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History
