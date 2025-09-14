@Web-Regression-LostStolen @BDBN-268 @BDBN-675 @BDBN-418 @BDBN-1854
Feature: CDB - Web - Regression - Manage Cards - Lost Stolen

    Scenario: Pre-Condition - Login with Card - Lost Stolen
      Given Launch app and Verify Home Screen
        And Login customer with card number
      When Wait For Account Summary Screen to Load
      Then User Click on linked card to select on Account Summary Page
        And Wait For Account Details Screen to Load
        And Wait for Credit Card Overview screen to load

    Scenario: Verify Manage Card Tab for Lost / Stolen
      When Navigate to Manage Card Tab
        And Wait for Manage Card Tab to load
      Then Verify MissingCard banner and text on Manage Card Tab
        And Verify StolenCard banner and text on Manage Card Tab
        And Verify Lost/Stolen Tile on Manage Card Tab

    @LostStolen0002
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

    @LostStolen0012
    Scenario: Stolen Card from Manage Card - Check details and Exit
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Stolen Button on Lost/Stolen Page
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

    @LostStolen0001
    Scenario: Stolen Card from Manage Card - Today's and Past Date - Check times and Dates that are selectable
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Stolen Button on Lost/Stolen Page
        And Verify TakeOver txt content on Replace your lost or stolen card takeover
      When Verify and Click on the Calendar Button
        And Verify future Date on Calendar on Lost/Stolen takeover is disabled
        And Verify and Click on the Calendar Button
        And Verify last selectable Date on Calendar on Lost/Stolen takeover is with in range
        And Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Check times available till now on time drop down on Lost/Stolen takeover
        And Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Check times available for past date on time drop down on Lost/Stolen takeover
        And Verify PIN Compromised Info Txt on Lost/Stolen takeover
        And Verify Enabled Check Details button on Lost/Stolen takeover
      Then Click on Exit on Lost/Stolen takeover

    @LostStolen0004
    Scenario: Lost Card from Manage Card - PIN Compromised YES Flow
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Lost Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select Yes Compromised PIN Button on Lost/Stolen Page
      Then Verify Over the phone text on Lost/Stolen takeover
        And Verify Disabled Check Details button on Lost/Stolen takeover
        And Click on Exit on Lost/Stolen takeover

    @LostStolen0003
    Scenario: Lost Card from Manage Card - Different Address Flow
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Lost Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
        And Select Different address checkbox
      Then Verify Over the phone text for address on Lost/Stolen takeover
        And Verify Disabled Check Details button on Lost/Stolen takeover
        And Click on Exit on Lost/Stolen takeover

    @LostStolen0004
    Scenario: Stolen Card from Manage Card - PIN Compromised YES FLow
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Stolen Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select Yes Compromised PIN Button on Lost/Stolen Page
      Then Verify Over the phone text on Lost/Stolen takeover
        And Verify Disabled Check Details button on Lost/Stolen takeover
        And Click on Exit on Lost/Stolen takeover

    @LostStolen00013
    Scenario: Stolen Card from Manage Card - Different Address Flow
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Stolen Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
        And Select Different address checkbox
      Then Verify Over the phone text for address on Lost/Stolen takeover
        And Verify Disabled Check Details button on Lost/Stolen takeover
        And Click on Exit on Lost/Stolen takeover

    @LostStolen0005
    Scenario: Lost Card from Manage Card - Check details and Edit Date
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Lost Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
      Then Click on Check Details on Lost/Stolen takeover
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Click on Edit on Lost/Stolen takeover
        And Verify TakeOver txt content on Replace your lost or stolen card takeover
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Selected time on Replace your lost or stolen card takeover
        And Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Enabled Check Details button on Lost/Stolen takeover
        And Click on Check Details on Lost/Stolen takeover
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Click on Exit on Lost/Stolen takeover

    @LostStolen0006
    Scenario: Stolen Card from Manage Card - Check details and Edit Date
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Stolen Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
      Then Click on Check Details on Lost/Stolen takeover
        And Verify Replace your lost or stolen card Takeover on Step "2"
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Click on Edit on Lost/Stolen takeover
        And Verify Replace your lost or stolen card Takeover on Step "1"
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Selected time on Replace your lost or stolen card takeover
        And Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Enabled Check Details button on Lost/Stolen takeover
      Then Click on Check Details on Lost/Stolen takeover
        And Verify Replace your lost or stolen card Takeover on Step "2"
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Click on Exit on Lost/Stolen takeover

    @LostStolen0007
    Scenario: Lost Card from Manage Card - Check details and Edit Date and Lost/Stolen Status
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Lost Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
      Then Click on Check Details on Lost/Stolen takeover
        And Verify Replace your lost or stolen card Takeover on Step "2"
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Click on Edit on Lost/Stolen takeover
        And Verify TakeOver txt content on Replace your lost or stolen card takeover
        And Verify Replace your lost or stolen card Takeover on Step "1"
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Selected time on Replace your lost or stolen card takeover
        And Select a Stolen Button on Lost/Stolen Page
        And Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Enabled Check Details button on Lost/Stolen takeover
        And Click on Check Details on Lost/Stolen takeover
        And Verify Replace your lost or stolen card Takeover on Step "2"
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Click on Exit on Lost/Stolen takeover

    @LostStolen0008
    Scenario: Lost Card from Manage Card - Check details and Edit Date and Pin Compromised
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Lost Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
      Then Click on Check Details on Lost/Stolen takeover
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Click on Edit on Lost/Stolen takeover
        And Verify TakeOver txt content on Replace your lost or stolen card takeover
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Selected time on Replace your lost or stolen card takeover
        And Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select Yes Compromised PIN Button on Lost/Stolen Page
        And Verify Over the phone text on Lost/Stolen takeover
        And Verify Disabled Check Details button on Lost/Stolen takeover
        And Click on Exit on Lost/Stolen takeover

    @LostStolen0009
    Scenario: Stolen Card from Manage Card - Check details and Edit Date and different address CheckBox
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Stolen Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
        And Click on Check Details on Lost/Stolen takeover
        And Verify Details on Check Details Step on Lost/Stolen takeover
      Then Click on Edit on Lost/Stolen takeover
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Selected time on Replace your lost or stolen card takeover
        And Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Enabled Check Details button on Lost/Stolen takeover
        And Select Different address checkbox
        And Verify Over the phone text for address on Lost/Stolen takeover
        And Verify Disabled Check Details button on Lost/Stolen takeover
        And Click on Exit on Lost/Stolen takeover

    @LostStolen0010
    Scenario: Lost Card from Manage Card - Check details and Edit 2 Times
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Lost Button on Lost/Stolen Page
        And Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
      When Click on Check Details on Lost/Stolen takeover
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Click on Edit on Lost/Stolen takeover
        And Verify TakeOver txt content on Replace your lost or stolen card takeover
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Selected time on Replace your lost or stolen card takeover
        And Select a Stolen Button on Lost/Stolen Page
        And Verify and Click on the Calendar Button
        And Select a Today's Date on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Enabled Check Details button on Lost/Stolen takeover
      Then Click on Check Details on Lost/Stolen takeover
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Click on Edit on Lost/Stolen takeover
        And Verify TakeOver txt content on Replace your lost or stolen card takeover
        And Verify Global date format on Replace your lost or stolen card takeover
        And Verify Selected time on Replace your lost or stolen card takeover
        And Select a Lost Button on Lost/Stolen Page
        And Click on Check Details on Lost/Stolen takeover
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Click on Exit on Lost/Stolen takeover

    @NegativeLostStolen001
    Scenario: Lost Card from Manage Card - Check All Inline Error
      Given Verify and Click on Lost or Stolen on Manage Card Tab
      When Click on Check Details on Lost/Stolen takeover
      Then Verify reason mandatory Error on Lost/Stolen TakeOver
        And Verify pin mandatory Error on Lost/Stolen TakeOver
        And Verify date mandatory Error on Lost/Stolen TakeOver
        And Verify time mandatory Error on Lost/Stolen TakeOver
        And Click on Exit on Lost/Stolen takeover

    @NegativeLostStolen004
    Scenario: Lost Card from Manage Card - Time Error
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Lost Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Select No Compromised PIN Button on Lost/Stolen Page
        And Click on Check Details on Lost/Stolen takeover
      Then Verify time mandatory Error on Lost/Stolen TakeOver
        And Verify time field in focus on Lost/Stolen TakeOver
        And Click on Exit on Lost/Stolen takeover

    @NegativeLostStolen003
    Scenario: Lost Card from Manage Card - PIN Error
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Lost Button on Lost/Stolen Page
      When Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Select time on Lost/Stolen Page
      Then Click on Check Details on Lost/Stolen takeover
        And Verify pin mandatory Error on Lost/Stolen TakeOver
        And Click on Exit on Lost/Stolen takeover

    @NegativeLostStolen002
    Scenario: Lost Card from Manage Card - Lost/Stolen Error
      Given Verify and Click on Lost or Stolen on Manage Card Tab
      When Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Select time on Lost/Stolen Page
      Then Click on Check Details on Lost/Stolen takeover
        And Verify reason mandatory Error on Lost/Stolen TakeOver
        And Click on Exit on Lost/Stolen takeover

    @NegativeLostStolen001
    Scenario: Lost Card from Manage Card - Date Missing Error
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Lost Button on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
      Then Click on Check Details on Lost/Stolen takeover
        And Verify date mandatory Error on Lost/Stolen TakeOver
        And Verify date field in focus on Lost/Stolen TakeOver
        And Verify time mandatory Error on Lost/Stolen TakeOver
        And Click on Exit on Lost/Stolen takeover

    @NegativeLostStolen005
    Scenario: Lost Card from Manage Card - Invalid Date Error
      Given Verify and Click on Lost or Stolen on Manage Card Tab
      When Select a Lost Button on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
      Then Enter invalid date and Verify Error on Lost/Stolen TakeOver
        And Enter past date and Verify Error on Lost/Stolen TakeOver
        And Enter future date and Verify Error on Lost/Stolen TakeOver
        And Click on Exit on Lost/Stolen takeover

    @LostStolen0011
    Scenario: Lost Card from Manage Card - Check Address details and Exit
      Given Verify and Click on Lost or Stolen on Manage Card Tab
        And Select a Lost Button on Lost/Stolen Page
        And Verify TakeOver txt content on Replace your lost or stolen card takeover
        And Read address on Lost/Stolen TakeOver
      When Verify and Click on the Calendar Button
        And Select a date 2 days before today on Calendar
        And Verify Global date format on Replace your lost or stolen card takeover
        And Select time on Lost/Stolen Page
        And Select No Compromised PIN Button on Lost/Stolen Page
      Then Click on Check Details on Lost/Stolen takeover
        And Verify Details on Check Details Step on Lost/Stolen takeover
        And Verify address on Lost/Stolen TakeOver
        And Click on Exit on Lost/Stolen takeover