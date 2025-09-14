@SelfReg
Feature: Self Registration - Testing File

  Scenario: Self Debit Reg Example - Testing File
    Given DB Test Script: Remove card from database
    And   CHS - Update Parties - PhoneInfo
    And   CHS - Update Parties - AddressInfo
    And   CHS - Update Parties - EmailInfo
   Then  SelfServe - Register Debit Card from Data Sheet


  Scenario: Self Credit Card Example - Testing File
    Then  SelfServe - Register Credit Card from Data Table
      | cardNumber       | dob        | mobilePhone | homePhone  | businessPhone | postalCode | expiryDate | cvc |
      | 5524890000088005 | 1986-11-11 | 6472022760  | 4168436823 | 4164293665    | M2N5X3     | 04-2024    | 725 |



