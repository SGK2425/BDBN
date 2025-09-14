@Prod-Mobile-EMT-RequestMoney
Feature: Production - Verify Request Money and Cancel Money Request via History

  Scenario: Verify INTERAC Menu - Request Money
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Navigate and select INTERAC e-Transfer via More menu
    Then Select "Request Money" from eTransfer landing screen

  Scenario: Verify Request Money Form - Contact, Amount, Message
    Given Verify Contact Screen Content
    When Select a Contact by Index "0"
      And Verify Request Money form with Empty Fields
      And Enter amount "10.10" in Request Money form
      And Navigate to select an Account screen by Index "1"
      And Enter message "Request For Money via Automated Scripts .... because you are special. Please do not fulfill" in Request Money form
    Then Select Continue Button on Request Money Form

  Scenario: Verify Request Money - Review and Confirmation
    Given Verify Verification Screen Content
    When Select Send Request Button
    Then Verify Confirmation Screen Content
      And Select All Done Button

  Scenario: Verify Request Money - History And Details - Cancel Money Request
    Given Wait for Interac eTransfer landing page is displayed
    When Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History