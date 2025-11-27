@RemoveProducts

  Feature: Removal_Products

    Scenario: I need to remove products from the cart

      Given I want to navigate to automation website
      Then I verify that home page is visible successully
      When I add products to cart
      And I click on view cart button
      Then I verify that cart page is displayed
      When I click on 'X' button corresponding to particular product
      Then I verify that product is removed from the cart
