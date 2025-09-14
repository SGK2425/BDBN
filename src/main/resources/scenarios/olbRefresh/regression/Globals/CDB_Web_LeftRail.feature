@Web-LeftRail
Feature: Check Left Rail Components

  @LR0001 @LR0005  # @BDBN-350 @BDBN-200 @BDBN-199
  Scenario: Login and Verify Left Rail user Menu is In After login
    Given Launch app and Verify Home Screen
    When Login customer with card number
    Then Indicate which left navigation menu item the user is in

  @LR0003   # @BDBN-350
  Scenario: Check Left Rail user Menu items have same height
    Given User has signed on
    When  User load the page
    Then Verify that no white spaces between items

  #@BDBN-350
  Scenario: Check Left Rail user Menu items have same width
    Given User has signed on
    When  User load the page
    Then Verify that menu width doesn't extend outside of the left nav bar

  @LR0001   #@BDBN-350
  Scenario: Check OLB refresh Left Rail Components
    Given User has signed on
    When User load the page
    Then Display the left rail in the following order Accounts, Offers, Money Movement, Help and Support

  @LR0002  #@BDBN-350
  Scenario: Check Left Rail focus for Items
    Given User has signed on
    When  User select Show More Accounts
    Then Indicate to user that focus is on for the menu item

  @LR0004  #@BDBN-350
  Scenario: Check Left Rail user Menu is not Sticky
    Given User has signed on
    When  User load the page
    Then Scroll the menu with the in page content and menu is not sticky

  @LR0002   #  @BDBN-350
  Scenario: Check Left Rail focus is lost for page components clicked
    Given User has signed on
    When  User load the page
    Then User focus on item and selects page component item focus is lost

  @LR0002  #@BDBN-350
  Scenario: Check Left Rail focus for Items clicked
    Given User has signed on
    When  User load the page
    Then User focus and selects the menu item page focus is present

#  @BDBN-199
  Scenario: Check Left Rail user Menu Money Movement is loaded and order for banking group is correct
    Given User has signed on
    When  User load the page
    Then Display the left rail Money Movement in the following order Pay Bill, Transfer, EMT, WU/MS

#  @BDBN-199
  Scenario: Check Left Rail user Menu Money Movement is loaded and user can navigate to banking pages
    Given User has signed on
    When  User load the page
    Then Check Banking Links

#  @BDBN-200
  Scenario: Check Left Rail user Menu Offers is loaded
    Given User has signed on
    When  User load the page
    Then User click on Offers Item and validate Offers page