@Web-Regression-AutoPayBill-NoLinkage @BDBN-1499

@APCC0003
Scenario: Login - Auto Pay Credit Card Bill (No account linked to this card)
    Given Launch app and Verify Home Screen
    When Login customer with card number
      And Wait For Account Summary Screen to Load
      And User Click on Credit Card Account with no linkage
      And Wait For Account Details Screen to Load
      And User Click on Account Options Tab
      And User click on Auto Pay card
      And Verify Auto Pay Credit Card Bill Header
    Then Click On which account used to pay dropDown and Only Other FI available