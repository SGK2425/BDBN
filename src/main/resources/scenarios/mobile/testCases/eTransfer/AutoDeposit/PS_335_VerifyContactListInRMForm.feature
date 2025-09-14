@RequestMoney @PS-335
Feature: PS-335 - [RM] Select Existing Contact (Responder)

  @PS-1887
  Scenario: PS-1887 ==> 335 - [MOB] - Verify that the Customer is navigated to contact list on selecting Request Money Option
    Given I launch application by name "BMO"
    When Login with a "DebitCard" card
      And Select Request Money from eTransfer Menu and wait for Contacts to load
    And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
    Then Select Back Button on Request Money Form

  @PS-1889
  Scenario: PS-1889 ==> 335 - [MOB] - Verify that the Customer can select the contact as a Responder from the existing contact list
    And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
      And Wait for Request Money form to load
      And Select Back Button on Request Money Form
    And Select contact by Name "p paysomebody.acc2@gmail.com" from Request Money Contacts list
    Then Navigate back from Request Money form but select Yes in Action Sheet of contacts list screen
