@Web-Regression-ViewEDocuments @BDBN-3267 @BDBN-8973

Feature: BDBN - Web Manage Profile - Account Documents - ViewEDocuments

  @MPED0001 @MPED0002
  Scenario: Manage Profile - Account Documents - ViewEDocuments
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Profile header link
      And Verify Profile Sub-section on My Profile landing page
      And User click on Account Documents
    Then Verify eDocuments Page Header
      And Verify eDocuments Page Table
      And Verify Agreements Plan Fee page url
