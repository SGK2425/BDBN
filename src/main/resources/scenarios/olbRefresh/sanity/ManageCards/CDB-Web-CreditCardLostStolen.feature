@Web-Sanity-LostStolen @BDBN-268 @BDBN-675 @BDBN-1854
Feature: CDB - Web - Sanity - Manage Cards - Lost Stolen

    @CDB_SAN_CC_LostStolen_0001
  Scenario: Pre-Condition - Login with Card - Lost/ Stolen
    Given Launch app and Verify Home Screen
      And Login customer with card number
    When Wait For Account Summary Screen to Load
    Then User Click on linked card to select on Account Summary Page
      And Wait For Account Details Screen to Load
      And Wait for Credit Card Overview screen to load

   @CDB_SAN_CC_LostStolen_0002
  Scenario: Verify Manage Card Tab for Lost / Stolen
    When Navigate to Manage Card Tab
      And Wait for Manage Card Tab to load
    Then Verify MissingCard banner and text on Manage Card Tab
      And Verify StolenCard banner and text on Manage Card Tab
      And Verify Lost/Stolen Tile on Manage Card Tab

    @CDB_SAN_CC_LostStolen_0003
  Scenario: Lost Card from Manage Card - Check details and Exit
    Given Verify and Click on Lost or Stolen on Manage Card Tab
      And Select a Lost Button on Lost/Stolen Page
      And Verify TakeOver txt content on Replace your lost or stolen card takeover
      And Verify Replace your lost or stolen card Takeover on Step "1"
    When Verify and Click on the Calendar Button
      And Select a date 2 days before today on Calendar
      And Verify Global date format on Replace your lost or stolen card takeover
      And Select time on Lost/Stolen Page
      And Select No Compromised PIN Button on Lost/Stolen Page
    Then Click on Check Details on Lost/Stolen takeover
      And Verify Replace your lost or stolen card Takeover on Step "2"
      And Verify Details on Check Details Step on Lost/Stolen takeover
      And Click on Exit on Lost/Stolen takeover

    @CDB_SAN_CC_LostStolen_0004
  Scenario: Stolen Card from Manage Card - Check details and Edit Date and different address CheckBox
    Given Verify and Click on Lost or Stolen on Manage Card Tab
      And Select a Stolen Button on Lost/Stolen Page
      And Verify TakeOver txt content on Replace your lost or stolen card takeover
      And Verify Replace your lost or stolen card Takeover on Step "1"
      And Verify and Click on the Calendar Button
      And Select a date 2 days before today on Calendar
      And Verify Global date format on Replace your lost or stolen card takeover
      And Select time on Lost/Stolen Page
      And Select No Compromised PIN Button on Lost/Stolen Page
    When Click on Check Details on Lost/Stolen takeover
      And Verify Replace your lost or stolen card Takeover on Step "2"
      And Verify Details on Check Details Step on Lost/Stolen takeover
    Then Click on Edit on Lost/Stolen takeover
      And Verify Replace your lost or stolen card Takeover on Step "1"
      And Verify Global date format on Replace your lost or stolen card takeover
      And Verify Selected time on Replace your lost or stolen card takeover
      And Verify and Click on the Calendar Button
      And Select a Today's Date on Calendar
      And Verify Global date format on Replace your lost or stolen card takeover
      And Verify Enabled Check Details button on Lost/Stolen takeover
      And Select Different address checkbox
      And Verify Over the phone text on Lost/Stolen takeover
      And Verify Disabled Check Details button on Lost/Stolen takeover
      And Click on Exit on Lost/Stolen takeover

    @CDB_SAN_CC_LostStolen_0005
  Scenario: Lost Card from Manage Card - Check details and Edit Date and Pin Compromised
    Given Verify and Click on Lost or Stolen on Manage Card Tab
      And Select a Lost Button on Lost/Stolen Page
      And Verify and Click on the Calendar Button
      And Select a date 2 days before today on Calendar
      And Verify Global date format on Replace your lost or stolen card takeover
      And Select time on Lost/Stolen Page
      And Select No Compromised PIN Button on Lost/Stolen Page
    When Click on Check Details on Lost/Stolen takeover
      And Verify Replace your lost or stolen card Takeover on Step "2"
      And Verify Details on Check Details Step on Lost/Stolen takeover
    Then Click on Edit on Lost/Stolen takeover
      And Verify TakeOver txt content on Replace your lost or stolen card takeover
      And Verify Replace your lost or stolen card Takeover on Step "1"
      And Verify Global date format on Replace your lost or stolen card takeover
      And Verify Selected time on Replace your lost or stolen card takeover
      And Verify and Click on the Calendar Button
      And Select a Today's Date on Calendar
      And Verify Global date format on Replace your lost or stolen card takeover
      And Select Yes Compromised PIN Button on Lost/Stolen Page
      And Verify Over the phone text on Lost/Stolen takeover
      And Verify Disabled Check Details button on Lost/Stolen takeover
      And Click on Exit on Lost/Stolen takeover

    @CDB_SAN_CC_LostStolen_0006
  Scenario: Lost Card from Manage Card - Check All Inline Error
    Given Verify and Click on Lost or Stolen on Manage Card Tab
    When Click on Check Details on Lost/Stolen takeover
    Then Verify reason mandatory Error on Lost/Stolen TakeOver
      And Verify pin mandatory Error on Lost/Stolen TakeOver
      And Verify date mandatory Error on Lost/Stolen TakeOver
      And Verify time mandatory Error on Lost/Stolen TakeOver
      And Click on Exit on Lost/Stolen takeover