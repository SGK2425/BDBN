@Regression-RequestMoney
Feature: Regression - Request Money Forms / Review / Submit and Confirm / Cancel Money Request from EMT History

  Scenario: Pre-Condition - Cancel all Pending Money Requests, to avoid the Max Money Request sent condition. Ensure EMT Contacts available
    Given CHS - EMT: Get and Save EMT Profile ID
    Then CHS - EMT: Setup: Cancel pending Money Requests that were initiated before "4" hours
      And CHS - EMT: Setup: Ensure there are EMT contacts available, else add contacts

  Scenario: Verify Request Money form for Inline Errors
    Given Launch app and Login with card type "DebitCard" and Navigate to INTERAC eTransfer via More Menu
      And Select "Request Money" from eTransfer landing screen
      And Select a Contact by Index "1"
    When Select Continue Button on Request Money Form
    Then Verify Amount and Account Empty In-Line error
      And Enter amount "30000.15" in Request Money form
      And Select Continue Button on Request Money Form
      And Verify Amount Max limit and Account Empty In-Line error
      And Navigate to select an Account screen
      And Select Back Button
      And Select Continue Button on Request Money Form
      And Verify Amount Max limit and Account Empty In-Line error

  Scenario: Verify Request Money Confirmation Screen details and Send Another
    Given Navigate to select an Account screen by Index "1"
      And Enter amount "51.89" in Request Money form
      And Enter message "Request For Money via Automated Scripts .... because you are special. Please do not fulfill" in Request Money form
    When Select Continue Button on Request Money Form
      And Verify Verification Screen Content
      And Select Send Request Button
    Then Verify Confirmation Screen Content
      And Select Send Another Request Button

  Scenario: Verify Request Money form values retained after navigating back and selecting different Contact
    Given Wait for Contacts Screen to Load within Request Money flow
      And Select a Contact by Index "1"
      And Verify Request Money form with Empty Fields
    When Enter amount "31.29" in Request Money form
      And Navigate to select an Account screen by Index "1"
      And Enter message "Request For Money via Automated Scripts .... because you are special. Please do not fulfill" in Request Money form
      And Select Back Button on Request Money Form
      And Select a Contact by Index "2"
    Then Verify Request Money form with All Field Values

  Scenario: Verify Request Money form values retained after navigating back from Verification Screen
    Given Select Continue Button on Request Money Form
    When Verify Verification Screen Content
      And Select Back Button
    Then Verify Request Money form with All Field Values

   Scenario: Verify Request Money form is editable and values edited are retailed after navigating back from Verification Screen
     Given Enter amount "43.56" in Request Money form
     And Enter message "Request For Money via Automated Scripts .... because you are special. Please do not fulfill" in Request Money form
     Then Select Continue Button on Request Money Form
       And Verify Verification Screen Content
       And Select Back Button
       And Verify Request Money form with All Field Values

    Scenario: Verify Navigating Back from Request Money form with NO and YES action sheet buttons
     Given Navigate back from Request Money form but select NO in Action Sheet of contacts list screen
     When Verify Contact Screen Content
     Then Select Close Button
        And Select Yes Button
        And Verify "Request Money" option is shown in eTransfer landing screen

    Scenario: Verify re-open Request Money form and enter new details
      Given Select "Request Money" from eTransfer landing screen
        And Verify Contact Screen Content
      When Select a Contact by Index "2"
      Then Verify Request Money form with Empty Fields
        And Enter amount "10.10" in Request Money form
        And Navigate to select an Account screen by Index "1"
        And Enter message "Request For Money via Automated Scripts .... because you are special. Please do not fulfill" in Request Money form

  Scenario: Verify Submit another Money Request with new details
      Given Select Continue Button on Request Money Form
      When Verify Verification Screen Content
        And Select Send Request Button
     Then Verify Confirmation Screen Content
       And Select All Done Button

    Scenario: Verify money requests sent in History and cancel transfers
      Given Wait for Interac eTransfer landing page is displayed
      When Select "Review History" from eTransfer landing screen
      Then Verify all Sent EMT details in History and Cancel all Money Requests pending in History