@Web-LeftRail
  Feature: Check Header Links post sign in

    Scenario: Login and Verify OLB refresh header
      Given Launch app and Verify Home Screen
      When Login customer with card number
      Then BMO header Elements should be present on header and also in proper order
      And User can navigate to header link pages