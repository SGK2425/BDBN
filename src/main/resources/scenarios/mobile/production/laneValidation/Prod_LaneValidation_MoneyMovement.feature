Feature: Production - Lane Validation - Money Movement

  @Prod-LaneValidation-MoneyMovement-BCC-Prod1
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - BCC:11
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated test .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-BCC-Prod2
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - BCC:12
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-BCC-Prod3
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - BCC:13
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated Test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-BCC-Prod4
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - BCC:21
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated Test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-BCC-Prod5
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - BCC:22
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated Test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-BCC-Prod6
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - BCC:23
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated Test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-SCC-Prod1
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - SCC:11
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated Test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-SCC-Prod2
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - SCC:12
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated Test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-SCC-Prod3
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - SCC:13
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated Test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-SCC-Prod4
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - SCC:21
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated Test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-SCC-Prod5
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - SCC:22
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated Test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History

  @Prod-LaneValidation-MoneyMovement-SCC-Prod6
  Scenario: Transfer, Bill Payment, Send and Request E-Transfer - SCC:23
    Given Launch app and Verify Home Screen
    And Switch jSessionID cookie
    And Login customer with card number
    And Verify jSessionID cookie has changed for JVM

    When Click on Pay and Transfer: "TRANSFER"
    And Select "0" index FROM Account on Account Transfers Page
    And Select "1" index TO Account on Account Transfers Page
    And Enter "0.01" amount on Account Transfers Page
    Then Click Continue on Account Transfers Page

    When Click on Pay and Transfer: "PAY A BILL"
    And Select "0" index Payee on Bill payment
    And Select "0" index FROM Account on Bill Payment
    And Enter Default Amount on Bill Payment
    Then Click On Bill Payment Primary Button
    When Navigate to Payment History table and wait/retry for it to load
    Then Search and click on 'Cancel' for one pending on Payment History

    When Navigate and select INTERAC e-Transfer via More menu
    And  Select "Send money" from eTransfer landing screen
    And Verify Contact Screen Content
    And Select a Contact by Index "0"
    And Enter amount "0.01" in Send Money form
    And Navigate to select an Account screen by Index "1"
    And Enter message "Sending you some money via Automated Test... just because you are special" in Send Money form
    And Select and input Security question and navigate back to Send Money Form
    And Select Continue Button on Send Money Form
    And Wait for Review and Confirm screen to load
    And Verify Send Money review screen displayed as expected
    And Send Money details displayed on review screen matches with user input on Send Money form
    And Submit the Review and confirm details
    And Send Money Confirmation screen is displayed
    And Verify details displayed on Send Money confirmation screen are as expected
    And Select 'All Done' in Send Money Confirmation screen
    And Wait for Interac eTransfer landing page is displayed
    And Select "Review History" from eTransfer landing screen
    Then Verify all Sent EMT details in History and Cancel all Sent EMTs pending in History

#    When Navigate and select INTERAC e-Transfer via More menu
#    And Select "Request Money" from eTransfer landing screen
#    And Verify Contact Screen Content
#    And Select a Contact by Index "0"
#    And Verify Request Money form with Empty Fields
#    And Enter amount "10.10" in Request Money form
#    And Navigate to select an Account screen by Index "1"
#    And Enter message "Request For Money via Automated Tests .... because you are special. Please do not fulfill" in Request Money form
#    And Select Continue Button on Request Money Form
#    And Verify Verification Screen Content
#    And Select Send Request Button
#    And Verify Confirmation Screen Content
#    And Select All Done Button
#    And Wait for Interac eTransfer landing page is displayed
#    And Select "Review History" from eTransfer landing screen
#    Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History