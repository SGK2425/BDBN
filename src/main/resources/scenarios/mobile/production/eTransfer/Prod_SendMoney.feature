@Prod-Mobile-EMT-SendMoney
Feature: Production - Verify Send Money and Cancel Money Sent via History

  Scenario: Verify INTERAC Menu - Send Money
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Navigate and select INTERAC e-Transfer via More menu
    Then  Select "Send money" from eTransfer landing screen

  Scenario: Verify Send Money Form - Contact, Amount, Message, Q&A
    Given Verify Contact Screen Content
    When Select a Contact by Index "0"
      And Enter amount "0.01" in Send Money form
      And Navigate to select an Account screen by Index "1"
      And Enter message "Sending you some money via Automated script... just because you are special" in Send Money form
      And Select and input Security question and navigate back to Send Money Form
    Then Select Continue Button on Send Money Form

  Scenario: Verify Send Money - Review and Confirmation
    Given Wait for Review and Confirm screen to load
      And Verify Send Money review screen displayed as expected
    When Send Money details displayed on review screen matches with user input on Send Money form
    Then Submit the Review and confirm details
      And Send Money Confirmation screen is displayed
      And Verify details displayed on Send Money confirmation screen are as expected
      And Select 'All Done' in Send Money Confirmation screen

  Scenario: Verify Send Money - History And Details - Cancel Money Sent
    Given Wait for Interac eTransfer landing page is displayed
    When Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History
